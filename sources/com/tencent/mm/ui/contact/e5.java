package com.tencent.mm.ui.contact;

import android.view.View;
import android.widget.AdapterView;
import java.util.List;

/* loaded from: classes7.dex */
public class e5 extends n4 implements d90.z0 {

    /* renamed from: m */
    public final d90.a1 f193755m;

    public e5(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, int i16) {
        super(mMBaseSelectContactUI, z16, i16);
        ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
        this.f193755m = new c90.o0(this, list);
    }

    @Override // d90.z0
    public com.tencent.mm.ui.contact.item.d a(int i16, int i17) {
        return ((c90.o0) this.f193755m).f(i16, i17);
    }

    @Override // d90.z0
    public com.tencent.mm.ui.contact.item.d c(int i16) {
        return ((c90.o0) this.f193755m).d(i16);
    }

    @Override // d90.z0
    public com.tencent.mm.ui.contact.item.d d(int i16) {
        return ((c90.o0) this.f193755m).c(i16);
    }

    public void f(String str, boolean z16) {
        m4 m4Var = this.f194091i;
        if (m4Var != null) {
            m4Var.d4(str, getCount(), z16);
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((c90.o0) this.f193755m).f20978z;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        return ((c90.o0) this.f193755m).e(i16);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSearchContactAdapter", "finish!", null);
        r();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean n(AdapterView adapterView, View view, int i16, long j16) {
        int i17;
        c90.o0 o0Var = (c90.o0) this.f193755m;
        n4 n4Var = o0Var.f20973u;
        int headerViewsCount = i16 - n4Var.f194112d.M3().getHeaderViewsCount();
        int i18 = o0Var.f20957e;
        k4 k4Var = n4Var.f194112d;
        if (headerViewsCount == i18) {
            if (o0Var.f20956d) {
                int selectedItemPosition = k4Var.M3().getSelectedItemPosition();
                o0Var.f20956d = false;
                o0Var.j(o0Var.f20966n, true, false);
                k4Var.M3().setSelection(selectedItemPosition);
            } else {
                o0Var.f20956d = true;
                o0Var.j(o0Var.f20966n, true, false);
                k4Var.M3().setSelection(o0Var.f20957e);
            }
        } else {
            if (headerViewsCount != o0Var.f20960h) {
                com.tencent.mm.ui.contact.item.d item = n4Var.getItem(headerViewsCount);
                if (item == null || !item.f193932w || (i17 = o0Var.f20953a) == Integer.MAX_VALUE) {
                    return false;
                }
                if (item.f193911b == i17) {
                    b9.b(1);
                    return false;
                }
                b9.b(0);
                return false;
            }
            if (o0Var.f20959g) {
                int selectedItemPosition2 = k4Var.M3().getSelectedItemPosition();
                o0Var.f20959g = false;
                o0Var.j(o0Var.f20966n, true, false);
                k4Var.M3().setSelection(selectedItemPosition2);
            } else {
                o0Var.f20959g = true;
                o0Var.j(o0Var.f20966n, true, false);
                k4Var.M3().setSelection(o0Var.f20960h);
            }
        }
        return true;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean o(com.tencent.mm.ui.contact.item.d dVar) {
        c90.o0 o0Var = (c90.o0) this.f193755m;
        o0Var.getClass();
        int i16 = dVar.f193911b + 1;
        int[] iArr = {o0Var.f20954b, o0Var.f20955c, o0Var.f20958f, o0Var.f20961i};
        for (int i17 = 0; i17 < 4; i17++) {
            if (i16 == iArr[i17]) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
        ((c90.o0) this.f193755m).i();
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        ((c90.o0) this.f193755m).g(str, iArr, z16);
    }

    public e5(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, int i16, boolean z17, int i17) {
        super(mMBaseSelectContactUI, z16, i16);
        ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
        this.f193755m = new c90.o0(this, list, z17, i17);
    }

    public e5(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, int i16, boolean z17, boolean z18) {
        super(mMBaseSelectContactUI, z16, i16);
        ((d90.j1) bv4.n0.c(d90.j1.class)).getClass();
        this.f193755m = new c90.o0(this, list, z17, z18);
    }
}
