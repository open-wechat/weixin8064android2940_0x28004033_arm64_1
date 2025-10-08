package eo0;

import com.tencent.maas.speech.MJAsyncSpeechQueryResponseInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.nio.ByteBuffer;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import oh5.f0;
import wk5.n0;

/* loaded from: classes12.dex */
public final class d extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ j f222371d;

    /* renamed from: e */
    public final /* synthetic */ ko0.q f222372e;

    /* renamed from: f */
    public final /* synthetic */ Continuation f222373f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(j jVar, ko0.q qVar, Continuation continuation) {
        super(1);
        this.f222371d = jVar;
        this.f222372e = qVar;
        this.f222373f = continuation;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJAsyncSpeechQueryResponseInfo mJAsyncSpeechQueryResponseInfo = (MJAsyncSpeechQueryResponseInfo) obj;
        ko0.q qVar = this.f222372e;
        j jVar = this.f222371d;
        if (mJAsyncSpeechQueryResponseInfo != null) {
            String str = qVar.f291806a;
            ByteBuffer byteBuffer = mJAsyncSpeechQueryResponseInfo.f29979a;
            kotlin.jvm.internal.o.f(byteBuffer, "getData(...)");
            jVar.getClass();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            String roleID = qVar.f291807b;
            sb6.append(roleID);
            String string = sb6.toString();
            jVar.f222395e.put(string, byteBuffer);
            kotlin.jvm.internal.o.g(roleID, "roleID");
            n0.y(roleID, "vits", false);
            String strA = go0.l.a("silk", string);
            try {
                kotlin.jvm.internal.o.d(strA);
                do0.a.e(byteBuffer, strA);
                byteBuffer.rewind();
            } catch (Exception unused) {
                m2.e("MJTTSTaskExecutor", "saveSilkBufferToFile: IO failed", null);
            }
            ((ho0.r) jVar.f222392b).a(qVar.f291810e, qVar.f291806a, qVar.f291807b, qVar.f291808c, byteBuffer);
        } else {
            ((ho0.r) jVar.f222392b).b(qVar.f291810e, qVar.f291807b);
        }
        Result.Companion companion = Result.INSTANCE;
        this.f222373f.resumeWith(Result.m311constructorimpl(Boolean.valueOf(mJAsyncSpeechQueryResponseInfo != null)));
        return f0.f319900a;
    }
}
