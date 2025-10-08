package eo0;

import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.speech.MJAsyncSpeechQueryResponseInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tinker.loader.shareutil.ShareConstants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.o34;

/* loaded from: classes12.dex */
public final class t implements com.tencent.maas.speech.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f222430a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a0 f222431b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f222432c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f222433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f222434e;

    public t(di5.l lVar, a0 a0Var, String str, long j16, float f16) {
        this.f222430a = lVar;
        this.f222431b = a0Var;
        this.f222432c = str;
        this.f222433d = j16;
        this.f222434e = f16;
    }

    @Override // com.tencent.maas.speech.b
    public void a(MJAsyncSpeechQueryResponseInfo mJAsyncSpeechQueryResponseInfo, MJError mJError) {
        Object objM311constructorimpl;
        di5.l lVar = this.f222430a;
        if (mJError != null || mJAsyncSpeechQueryResponseInfo == null) {
            StringBuilder sb6 = new StringBuilder("queryAsyncSpeechRequest onComplete: message ");
            sb6.append(mJError != null ? mJError.message : null);
            m2.e("VideoSubtitleTaskExecutor", sb6.toString(), null);
            lVar.invoke(null);
            return;
        }
        boolean z16 = mJAsyncSpeechQueryResponseInfo.f29980b;
        a0 a0Var = this.f222431b;
        if (!z16) {
            String str = this.f222432c;
            long j16 = this.f222433d;
            float f16 = this.f222434e;
            ByteBuffer byteBuffer = mJAsyncSpeechQueryResponseInfo.f29982d;
            kotlin.jvm.internal.o.f(byteBuffer, "getContextBuff(...)");
            a0Var.f222359d.postDelayed(new x(a0Var, str, j16, f16, byteBuffer, this.f222430a), mJAsyncSpeechQueryResponseInfo.f29981c);
            return;
        }
        StringBuilder sb7 = new StringBuilder("queryAsyncSpeechRequest onComplete: responseInfo timeOffsetMs ");
        long j17 = this.f222433d;
        sb7.append(j17);
        sb7.append(" speed ");
        float f17 = this.f222434e;
        sb7.append(f17);
        m2.j("VideoSubtitleTaskExecutor", sb7.toString(), null);
        a0Var.getClass();
        bm5.o oVar = bm5.o.f17067g;
        ByteBuffer byteBuffer2 = mJAsyncSpeechQueryResponseInfo.f29979a;
        kotlin.jvm.internal.o.f(byteBuffer2, "getData(...)");
        byte[] bArr = new byte[byteBuffer2.remaining()];
        byteBuffer2.get(bArr);
        bm5.o oVar2 = new bm5.o(bArr);
        Charset charset = wk5.c.f393260a;
        kotlin.jvm.internal.o.g(charset, "charset");
        String str2 = new String(oVar2.f17071f, charset);
        if (str2.length() == 0) {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException("data.isEmpty() ")));
        } else {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.optInt("ret", -1) != 0) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException(" ret != 0 ")));
                } else {
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(ShareConstants.RES_PATH);
                    if (jSONObjectOptJSONObject == null) {
                        Result.Companion companion3 = Result.INSTANCE;
                        objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException(" res == null ")));
                    } else {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("sentences");
                        if (jSONArrayOptJSONArray == null) {
                            Result.Companion companion4 = Result.INSTANCE;
                            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(new IllegalStateException(" sentences == null ")));
                        } else {
                            o34 o34Var = new o34();
                            LinkedList linkedList = o34Var.f406225e;
                            oh5.g gVar = do0.m.f215149a;
                            ArrayList arrayList = new ArrayList();
                            ys4.c.d(jSONArrayOptJSONArray, new do0.l(j17, f17, arrayList));
                            linkedList.addAll(arrayList);
                            o34Var.f406224d = jSONObjectOptJSONObject.optLong("voice_len_ms", 0L);
                            objM311constructorimpl = Result.m311constructorimpl(o34Var);
                        }
                    }
                }
            } catch (Exception e16) {
                Result.Companion companion5 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(e16));
            }
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.e("VideoSubtitleTaskExecutor", "onComplete: " + thM314exceptionOrNullimpl.getMessage(), thM314exceptionOrNullimpl);
            lVar.invoke(null);
        }
        if (Result.m318isSuccessimpl(objM311constructorimpl)) {
            lVar.invoke((o34) objM311constructorimpl);
        }
    }
}
