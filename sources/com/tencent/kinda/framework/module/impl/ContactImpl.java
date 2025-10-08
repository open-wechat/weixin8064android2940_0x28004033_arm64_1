package com.tencent.kinda.framework.module.impl;

import com.tencent.kinda.gen.KContact;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.d3;
import r53.i3;
import rg0.j1;

/* loaded from: classes.dex */
public class ContactImpl implements KContact {
    private d3 contact;

    public ContactImpl(String str) {
        j1.i();
        this.contact = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
    }

    @Override // com.tencent.kinda.gen.KContact
    public String displayName() {
        return this.contact.l2();
    }

    @Override // com.tencent.kinda.gen.KContact
    public String userName() {
        return this.contact.h1();
    }
}
