package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f134533d;

    public t(w wVar) {
        this.f134533d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f134533d.notifyDataSetChanged();
    }
}
