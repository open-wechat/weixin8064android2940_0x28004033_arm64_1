package com.tencent.mm.ui.contact;

import java.util.LinkedList;

/* loaded from: classes.dex */
public class i2 implements pv0.m {

    /* renamed from: a */
    public final /* synthetic */ ContactRemarkInfoModUI f193875a;

    public i2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f193875a = contactRemarkInfoModUI;
    }

    @Override // pv0.m
    public void a(boolean z16, LinkedList linkedList) {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "upload cdn finish, succeed:%s", Boolean.valueOf(z16));
        this.f193875a.G = false;
        com.tencent.mm.sdk.platformtools.x3.h(new h2(this, linkedList));
    }
}
