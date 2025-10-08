package u75;

import android.graphics.SurfaceTexture;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes10.dex */
public final class a4 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f370847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f370848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f370849f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(c4 c4Var, String str, di5.p pVar) {
        super(2);
        this.f370847d = c4Var;
        this.f370848e = str;
        this.f370849f = pVar;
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
        String str = this.f370848e;
        if (thM314exceptionOrNullimpl != null) {
            n85.c.f309425a.e("MicroMsg.MVR.ILinkVoIPRenderLogic", str + " updateTexImage error", new Object[]{surfaceTexture});
        }
        this.f370847d.f370888j.a(str, ((Boolean) this.f370849f.invoke(Integer.valueOf(iIntValue), Long.valueOf(surfaceTexture.getTimestamp()))).booleanValue());
        return f0Var;
    }
}
