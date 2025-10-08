package aw0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class n1 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u0 f9828d;

    public n1(u0 u0Var) {
        this.f9828d = u0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        u0 u0Var = this.f9828d;
        if (u0Var.doScene(u0Var.dispatcher(), u0Var.f9990d) == -1) {
            u0Var.f9995i = 0 - (eo.k.a() + 10000);
            u0Var.f9990d.onSceneEnd(3, -1, "doScene failed", u0Var);
        }
        return false;
    }
}
