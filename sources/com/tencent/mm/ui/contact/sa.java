package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class sa extends n4 {

    /* renamed from: m, reason: collision with root package name */
    public final ra f194234m;

    public sa(SelectContactsFromRangeUI selectContactsFromRangeUI, k4 k4Var, ra raVar) {
        super(k4Var, false, 0);
        this.f194234m = raVar;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f194234m.getCount();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        return this.f194234m.j(i16);
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void r() {
        ra raVar = this.f194234m;
        if (!raVar.f194217q.equalsIgnoreCase("")) {
            raVar.f194217q = "";
        }
        raVar.s();
    }

    @Override // com.tencent.mm.ui.contact.n4
    public void s(String str, int[] iArr, boolean z16) {
        ra raVar = this.f194234m;
        if (!raVar.f194217q.equalsIgnoreCase(str)) {
            raVar.f194217q = str;
        }
        raVar.s();
        m4 m4Var = this.f194091i;
        if (m4Var != null) {
            m4Var.d4(str, getCount(), true);
        }
    }
}
