package a95;

import android.graphics.SurfaceTexture;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes10.dex */
public final class y0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a1 f1973d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f1974e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f1975f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(a1 a1Var, String str, di5.p pVar) {
        super(2);
        this.f1973d = a1Var;
        this.f1974e = str;
        this.f1975f = pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        Object objM311constructorimpl;
        oh5.f0 f0Var = oh5.f0.f319900a;
        int iIntValue = ((Number) obj).intValue();
        SurfaceTexture surfaceTexture = (SurfaceTexture) obj2;
        kotlin.jvm.internal.o.g(surfaceTexture, "surfaceTexture");
        try {
            Result.Companion companion = Result.INSTANCE;
            surfaceTexture.updateTexImage();
            objM311constructorimpl = Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        String str = this.f1974e;
        if (thM314exceptionOrNullimpl != null) {
            m2.e("MicroMsg.MVR.VoIPMPRenderLogic", str + " updateTexImage error", surfaceTexture);
        }
        this.f1973d.f1819i.a(str, ((Boolean) this.f1975f.invoke(Integer.valueOf(iIntValue), Long.valueOf(surfaceTexture.getTimestamp()))).booleanValue());
        return f0Var;
    }
}
