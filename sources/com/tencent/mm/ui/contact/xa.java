package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class xa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ya f194302d;

    public xa(ya yaVar) {
        this.f194302d = yaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ya yaVar = this.f194302d;
        if (yaVar.f194313d.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            return;
        }
        yaVar.f194313d.moveTaskToBack(true);
    }
}
