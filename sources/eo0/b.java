package eo0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.speech.MJAsyncSpeechQueryResponseInfo;
import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;

/* loaded from: classes12.dex */
public final class b implements com.tencent.maas.speech.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f222360a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ j f222361b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MJAsyncSpeechSubmitResponseInfo f222362c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f222363d;

    public b(di5.l lVar, j jVar, MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo, Object obj) {
        this.f222360a = lVar;
        this.f222361b = jVar;
        this.f222362c = mJAsyncSpeechSubmitResponseInfo;
        this.f222363d = obj;
    }

    @Override // com.tencent.maas.speech.b
    public void a(MJAsyncSpeechQueryResponseInfo mJAsyncSpeechQueryResponseInfo, MJError mJError) {
        ByteBuffer byteBuffer;
        if (mJAsyncSpeechQueryResponseInfo != null && (byteBuffer = mJAsyncSpeechQueryResponseInfo.f29979a) != null) {
            byteBuffer.capacity();
        }
        di5.l lVar = this.f222360a;
        if (mJError != null || mJAsyncSpeechQueryResponseInfo == null) {
            StringBuilder sb6 = new StringBuilder("queryAsyncSpeechRequest onComplete: message ");
            sb6.append(mJError != null ? mJError.message : null);
            m2.e("MJTTSTaskExecutor", sb6.toString(), null);
            lVar.invoke(null);
            return;
        }
        if (mJAsyncSpeechQueryResponseInfo.f29980b) {
            lVar.invoke(mJAsyncSpeechQueryResponseInfo);
        } else {
            this.f222361b.d(this.f222362c, this.f222363d, 1000L, this.f222360a);
        }
    }
}
