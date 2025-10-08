package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class t implements com.tencent.matrix.lifecycle.j {
    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        ProcessStagedBackgroundOwner processStagedBackgroundOwner = ProcessStagedBackgroundOwner.INSTANCE;
        ProcessStagedBackgroundOwner.checkTask.g();
        processStagedBackgroundOwner.turnOff();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        ProcessStagedBackgroundOwner processStagedBackgroundOwner = ProcessStagedBackgroundOwner.INSTANCE;
        ProcessStagedBackgroundOwner.checkTask.f();
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}
