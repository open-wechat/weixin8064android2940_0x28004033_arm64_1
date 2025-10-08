package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class ob implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f194136d;

    public ob(pb pbVar) {
        this.f194136d = pbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        pb pbVar = this.f194136d;
        if (pbVar.f194158d.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            return;
        }
        pbVar.f194158d.moveTaskToBack(true);
    }
}
