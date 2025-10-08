package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194221d;

    public s(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194221d = addressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f194221d.f193379q;
        com.tencent.mm.sdk.platformtools.m2.j(eVar.f195893d, "newcursor resume ", null);
        eVar.f195894e = true;
        eVar.a("resume", true);
    }
}
