package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class r6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainUI f195183d;

    public r6(MainUI mainUI) {
        this.f195183d = mainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        MainUI mainUI = this.f195183d;
        if (mainUI.thisActivity() != null) {
            mainUI.thisActivity().supportInvalidateOptionsMenu();
        }
    }
}
