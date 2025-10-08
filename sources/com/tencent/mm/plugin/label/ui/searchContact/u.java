package com.tencent.mm.plugin.label.ui.searchContact;

/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134894d;

    public u(ContactManagerUI contactManagerUI) {
        this.f134894d = contactManagerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f134894d.finish();
    }
}
