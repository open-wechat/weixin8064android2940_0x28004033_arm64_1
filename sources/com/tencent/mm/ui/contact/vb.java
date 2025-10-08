package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class vb implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wb f194278d;

    public vb(wb wbVar) {
        this.f194278d = wbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        wb wbVar = this.f194278d;
        if (wbVar.f194289d.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            return;
        }
        wbVar.f194289d.moveTaskToBack(true);
    }
}
