package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f194182d;

    public q(AddressUI.AddressUIFragment addressUIFragment) {
        this.f194182d = addressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        AddressUI.AddressUIFragment addressUIFragment = this.f194182d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AddressUI", "rcontact db init select count: %d", Integer.valueOf(addressUIFragment.f193379q.getCount()));
        addressUIFragment.f193377o.post(new p(this));
        addressUIFragment.f193380r.y(false);
    }
}
