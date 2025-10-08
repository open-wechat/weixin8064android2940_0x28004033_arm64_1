package com.tencent.mm.plugin.label.ui.searchContact;

/* loaded from: classes.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactManagerUI f134895d;

    public v(ContactManagerUI contactManagerUI) {
        this.f134895d = contactManagerUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContactManagerUI contactManagerUI = this.f134895d;
        f fVarK6 = contactManagerUI.K6();
        if (fVarK6 != null) {
            String str = contactManagerUI.f134835o;
            kotlin.jvm.internal.o.d(str);
            fVarK6.d(str);
        }
    }
}
