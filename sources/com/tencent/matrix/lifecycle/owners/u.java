package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class u extends l0 {
    public u(ProcessStagedBackgroundOwner processStagedBackgroundOwner, String str, long j16, int i16) {
        super(str, j16, i16);
    }

    @Override // com.tencent.matrix.lifecycle.owners.l0
    public boolean a() {
        if (ProcessExplicitBackgroundOwner.INSTANCE.active()) {
            boolean zD = f0.d();
            vi.j.c("Matrix.background.Staged", "hasRunningAppTask? " + zD, new Object[0]);
            if (zD || ProcessUICreatedStateOwner.INSTANCE.active()) {
                vi.j.c("Matrix.background.Staged", "turn ON", new Object[0]);
                ProcessStagedBackgroundOwner.INSTANCE.turnOn();
                return true;
            }
        }
        vi.j.c("Matrix.background.Staged", "turn off", new Object[0]);
        ProcessStagedBackgroundOwner.INSTANCE.turnOff();
        return false;
    }
}
