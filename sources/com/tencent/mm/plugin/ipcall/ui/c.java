package com.tencent.mm.plugin.ipcall.ui;

/* loaded from: classes10.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ bz2.c f134289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f134290e;

    public c(e eVar, bz2.c cVar) {
        this.f134290e = eVar;
        this.f134289d = cVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f134290e;
        bz2.c cVar = this.f134289d;
        if (cVar == null || cVar.systemRowid == -1) {
            eVar.f134312d.f134478e.setText("");
        } else {
            eVar.f134312d.f134478e.setText(cVar.field_systemAddressBookUsername);
        }
    }
}
