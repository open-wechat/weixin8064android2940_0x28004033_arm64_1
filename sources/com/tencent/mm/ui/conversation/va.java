package com.tencent.mm.ui.conversation;

/* loaded from: classes9.dex */
public class va implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gb f195260d;

    public va(gb gbVar) {
        this.f195260d = gbVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        gb gbVar = this.f195260d;
        if (gbVar.f194819d.isFinishing()) {
            return;
        }
        gbVar.f194821f.setSelection(0);
    }
}
