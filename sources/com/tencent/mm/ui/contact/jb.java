package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class jb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kb f194046d;

    public jb(kb kbVar) {
        this.f194046d = kbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        kb kbVar = this.f194046d;
        if (kbVar.f194063d.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            return;
        }
        kbVar.f194063d.moveTaskToBack(true);
    }
}
