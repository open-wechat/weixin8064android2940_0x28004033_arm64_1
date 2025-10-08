package gl0;

import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;

/* loaded from: classes11.dex */
public final class f2 extends j2 {
    public f2() {
        super(3);
    }

    @Override // gl0.j2
    public boolean a() {
        if (!j2.f254112b.a()) {
            return false;
        }
        if (AppDeepBackgroundOwner.INSTANCE.isBackground()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "abort: not-deepBg", null);
        return false;
    }

    @Override // gl0.j2
    public t2 b() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.Recycler", "#recyclingDeepBg", null);
        if (a()) {
            return a3.b(a3.f254075d.a(), this.f254121a);
        }
        return null;
    }
}
