package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes10.dex */
public class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j3 f134376d;

    public h3(j3 j3Var) {
        this.f134376d = j3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f134376d.notifyDataSetChanged();
    }
}
