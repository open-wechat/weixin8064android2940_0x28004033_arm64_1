package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class s extends l0 {
    public s(ProcessExplicitBackgroundOwner processExplicitBackgroundOwner, String str, long j16) {
        super(str, j16, -1);
    }

    @Override // com.tencent.matrix.lifecycle.owners.l0
    public boolean a() {
        oh5.g gVarA = oh5.h.a(q.f34179d);
        oh5.g gVarA2 = oh5.h.a(p.f34178d);
        oh5.g gVarA3 = oh5.h.a(r.f34180d);
        if (((Boolean) ((oh5.n) gVarA).getValue()).booleanValue()) {
            vi.j.c("Matrix.background.Explicit", "turn OFF for UI foreground", new Object[0]);
            ProcessExplicitBackgroundOwner.INSTANCE.turnOff();
            return false;
        }
        oh5.n nVar = (oh5.n) gVarA2;
        if (!((Boolean) nVar.getValue()).booleanValue() && !((Boolean) ((oh5.n) gVarA3).getValue()).booleanValue()) {
            vi.j.c("Matrix.background.Explicit", "turn ON", new Object[0]);
            ProcessExplicitBackgroundOwner.INSTANCE.turnOn();
            return false;
        }
        vi.j.c("Matrix.background.Explicit", "turn OFF: fgService=" + ((Boolean) nVar.getValue()).booleanValue() + ", visibleView=" + ((Boolean) ((oh5.n) gVarA3).getValue()).booleanValue() + ", overlay=" + OverlayWindowLifecycleOwner.INSTANCE.hasOverlayWindow(), new Object[0]);
        ProcessExplicitBackgroundOwner.INSTANCE.turnOff();
        return true;
    }
}
