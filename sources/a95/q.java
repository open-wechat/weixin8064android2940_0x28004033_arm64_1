package a95;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r f1916d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(r rVar) {
        super(0);
        this.f1916d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f1916d;
        boolean zE = false;
        if (!rVar.c() && rVar.f1928g) {
            m2.j("MicroMsg.VoIPMPRenderController", "onCameraFailedListener cameraHelper?.startCamera()", null);
            b95.g0 g0Var = rVar.f1927f;
            if (g0Var != null) {
                zE = g0Var.e(false);
            }
        }
        return Boolean.valueOf(zE);
    }
}
