package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194027d;

    public j(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194027d = addressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f194027d.f193377o.setSelection(0);
    }
}
