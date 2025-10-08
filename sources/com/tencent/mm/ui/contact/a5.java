package com.tencent.mm.ui.contact;

import android.os.Looper;
import java.util.List;

/* loaded from: classes7.dex */
public class a5 extends e5 {

    /* renamed from: n, reason: collision with root package name */
    public m4 f193657n;

    public a5(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, String str) {
        super(mMBaseSelectContactUI, list, z16, 0);
        new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSearchContactAdapter", "Create!", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSearchContactAdapter", "initData!", null);
        h();
    }

    @Override // com.tencent.mm.ui.contact.e5, d90.z0
    public void f(String str, boolean z16) {
        m4 m4Var = this.f193657n;
        if (m4Var != null) {
            m4Var.d4(str, 0, z16);
        }
    }

    @Override // com.tencent.mm.ui.contact.e5, android.widget.Adapter
    public int getCount() {
        return 0;
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        if (i16 >= 0) {
            throw null;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMSearchContactAdapter", "create Data Item Error position=%d", Integer.valueOf(i16));
        return null;
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public void k() {
        super.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSearchContactAdapter", "finish!", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSearchContactAdapter", "initData!", null);
        h();
    }

    @Override // com.tencent.mm.ui.contact.e5, com.tencent.mm.ui.contact.o4
    public boolean o(com.tencent.mm.ui.contact.item.d dVar) {
        return true;
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void u(m4 m4Var) {
        this.f193657n = m4Var;
    }
}
