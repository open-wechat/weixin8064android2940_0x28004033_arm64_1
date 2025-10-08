package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194085d;

    public n(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194085d = addressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        AddressUI.AddressUIFragment addressUIFragment = this.f194085d;
        e eVar = addressUIFragment.f193379q;
        eVar.getClass();
        eVar.s(null, 1);
        p3 p3Var = addressUIFragment.G;
        if (p3Var != null) {
            p3Var.b();
        }
    }
}
