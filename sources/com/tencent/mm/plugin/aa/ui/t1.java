package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public class t1 extends com.tencent.mm.ui.contact.z4 {

    /* renamed from: n, reason: collision with root package name */
    public List f68590n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f68591o;

    public t1(com.tencent.mm.ui.contact.k4 k4Var, ArrayList arrayList) {
        super(k4Var, null, true, true);
        this.f68591o = arrayList;
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return ((ArrayList) this.f68590n).size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        String str = (String) ((ArrayList) this.f68590n).get(i16);
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true);
        if (d3VarN != null && x8.K0(d3VarN.h1())) {
            d3VarN.c2(str);
        }
        j1 j1Var = new j1(i16);
        j1Var.f(d3VarN);
        j1Var.f193914e = true;
        return j1Var;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AASelectInitAdapter", "resetData", null);
        if (this.f68590n == null) {
            this.f68590n = new ArrayList();
        }
        this.f68590n.clear();
        Iterator it = this.f68591o.iterator();
        while (it.hasNext()) {
            this.f68590n.add((String) it.next());
        }
    }
}
