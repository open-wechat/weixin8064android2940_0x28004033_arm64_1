package aw0;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class o0 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f9849d;

    public o0(p0 p0Var) {
        this.f9849d = p0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        p0 p0Var = this.f9849d;
        if (p0Var.doScene(p0Var.dispatcher(), p0Var.f9864d) != -1) {
            return false;
        }
        p0Var.f9864d.onSceneEnd(3, -1, "doScene failed", p0Var);
        return false;
    }
}
