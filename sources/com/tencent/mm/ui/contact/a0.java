package com.tencent.mm.ui.contact;

import com.tencent.mm.ui.contact.AddressUI;

/* loaded from: classes7.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AddressUI.AddressUIFragment f193648d;

    public a0(AddressUI.AddressUIFragment addressUIFragment) {
        this.f193648d = addressUIFragment;
    }

    @Override // java.lang.Runnable
    public void run() {
        rg0.j1.i();
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().w("@social.black.android", null, null) > 0) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_CHATONLY_ENTRANCE_BOOLEAN, Boolean.TRUE);
            this.f193648d.D.post(new z(this));
        }
    }
}
