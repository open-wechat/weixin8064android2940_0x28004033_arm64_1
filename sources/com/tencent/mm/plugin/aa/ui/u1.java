package com.tencent.mm.plugin.aa.ui;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class u1 extends com.tencent.mm.ui.contact.z4 {

    /* renamed from: n, reason: collision with root package name */
    public final List f68601n;

    /* renamed from: o, reason: collision with root package name */
    public final String f68602o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f68603p;

    public u1(com.tencent.mm.ui.contact.k4 k4Var, String str, List list, List list2, boolean z16) {
        super(k4Var, null, true, true);
        this.f68602o = str;
        this.f68601n = list;
        this.f68603p = z16;
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f68601n.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        String str = (String) this.f68601n.get(i16);
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        j1 j1Var = new j1(i16);
        String str2 = this.f68602o;
        j1Var.f193926q = str2;
        j1Var.f(d3VarN);
        j1Var.f193914e = true;
        j1Var.f193923n = Boolean.valueOf(this.f68603p).booleanValue();
        j1Var.f193924o = Boolean.valueOf(iz0.o.o(str2, str)).booleanValue();
        return j1Var;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AASelectInitAdapter", "resetData", null);
        if (nt0.b2.P(this.f68602o)) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            List<String> list = this.f68601n;
            if (list == null || list.size() <= 0) {
                return;
            }
            for (String str : list) {
                if (com.tencent.mm.storage.d3.d4(str)) {
                    arrayList.add(str);
                } else {
                    arrayList2.add(str);
                }
            }
            if (arrayList.size() > 0) {
                list.clear();
                list.addAll(arrayList2);
                list.addAll(arrayList);
            }
        }
    }
}
