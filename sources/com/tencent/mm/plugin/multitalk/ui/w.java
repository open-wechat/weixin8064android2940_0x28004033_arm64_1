package com.tencent.mm.plugin.multitalk.ui;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.contact.k4;
import com.tencent.mm.ui.contact.z4;
import java.util.ArrayList;
import java.util.List;
import k83.h1;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class w extends z4 {

    /* renamed from: n, reason: collision with root package name */
    public List f141497n;

    /* renamed from: o, reason: collision with root package name */
    public final String f141498o;

    public w(k4 k4Var, String str) {
        super(k4Var, null, true, true);
        this.f141498o = str;
        s();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f141497n.size();
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n((String) this.f141497n.get(i16), true);
        h1 h1Var = new h1(i16);
        h1Var.f(d3VarN);
        h1Var.f193914e = this.f194114f;
        return h1Var;
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        m2.j("MicroMsg.multitalk.MultiTalkSelectInitAdapter", "resetData", null);
        List listD1 = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().d1(this.f141498o);
        this.f141497n = listD1;
        if (listD1 == null) {
            this.f141497n = new ArrayList();
        }
    }
}
