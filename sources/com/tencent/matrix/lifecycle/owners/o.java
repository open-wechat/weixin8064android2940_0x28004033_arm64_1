package com.tencent.matrix.lifecycle.owners;

/* loaded from: classes11.dex */
public final class o implements com.tencent.matrix.lifecycle.j {
    @Override // com.tencent.matrix.lifecycle.k
    public void off() {
        ProcessExplicitBackgroundOwner processExplicitBackgroundOwner = ProcessExplicitBackgroundOwner.INSTANCE;
        ProcessExplicitBackgroundOwner.checkTask.f();
    }

    @Override // com.tencent.matrix.lifecycle.k
    public void on() {
        ProcessExplicitBackgroundOwner processExplicitBackgroundOwner = ProcessExplicitBackgroundOwner.INSTANCE;
        ProcessExplicitBackgroundOwner.checkTask.g();
        processExplicitBackgroundOwner.turnOff();
    }

    @Override // com.tencent.matrix.lifecycle.j
    public boolean serial() {
        return true;
    }
}
