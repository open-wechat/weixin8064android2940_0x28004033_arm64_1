package com.tencent.mm.ui.contact;

/* loaded from: classes.dex */
public class f2 implements pv0.g {

    /* renamed from: a */
    public final /* synthetic */ ContactRemarkInfoModUI f193769a;

    public f2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f193769a = contactRemarkInfoModUI;
    }

    @Override // pv0.g
    public void a(boolean z16, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MiroMsg.ContactRemarkInfoModUI", "cdn download finish!! succeed:%s remarkImageDownloadCount:%s", Boolean.valueOf(z16), Integer.valueOf(this.f193769a.L1));
        r1.L1--;
        if (z16) {
            com.tencent.mm.sdk.platformtools.x3.h(new e2(this, i16));
        }
    }
}
