package com.tencent.mm.ui.contact;

import android.content.Context;
import android.database.Cursor;
import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public class o6 extends z4 implements ht4.x0 {
    public int A;
    public int B;
    public n6 C;
    public com.tencent.mm.ui.contact.item.e1 D;
    public com.tencent.mm.ui.contact.item.q1 E;
    public com.tencent.mm.ui.contact.item.u0 F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J */
    public boolean f194118J;
    public final Context K;

    /* renamed from: n */
    public Cursor f194119n;

    /* renamed from: o */
    public Cursor f194120o;

    /* renamed from: p */
    public Cursor f194121p;

    /* renamed from: q */
    public int f194122q;

    /* renamed from: r */
    public final boolean f194123r;

    /* renamed from: s */
    public final int f194124s;

    /* renamed from: t */
    public final int f194125t;

    /* renamed from: u */
    public boolean f194126u;

    /* renamed from: v */
    public final Map f194127v;

    /* renamed from: w */
    public final Map f194128w;

    /* renamed from: x */
    public int f194129x;

    /* renamed from: y */
    public int f194130y;

    /* renamed from: z */
    public String f194131z;

    public o6(MMBaseSelectContactUI mMBaseSelectContactUI, List list, boolean z16, boolean z17, boolean z18, int i16) {
        super(mMBaseSelectContactUI, list, z16, z17);
        this.f194122q = -1;
        this.f194124s = 0;
        this.f194125t = 1;
        this.f194126u = false;
        this.f194127v = new HashMap();
        this.f194128w = new HashMap();
        this.f194129x = 0;
        this.f194130y = 0;
        this.f194131z = "";
        this.A = 0;
        this.B = 0;
        new ArrayList();
        this.G = false;
        this.H = false;
        this.I = false;
        this.f194118J = false;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "create!", null);
        this.f194123r = z18;
        this.f194124s = i16;
        this.K = mMBaseSelectContactUI;
        s();
    }

    public void A(List list) {
        com.tencent.mm.ui.contact.item.q1 q1Var = this.E;
        if (q1Var != null) {
            ArrayList<u8> arrayList = q1Var.B;
            if (arrayList != null) {
                for (u8 u8Var : arrayList) {
                    u8Var.f194260d.f194272c = false;
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            String str = (String) it.next();
                            v8 v8Var = u8Var.f194260d;
                            if (kotlin.jvm.internal.o.b(v8Var.f194270a, str)) {
                                v8Var.f194272c = true;
                            }
                        }
                    }
                }
            }
            WxRecyclerAdapter wxRecyclerAdapter = q1Var.F;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.notifyDataSetChanged();
            }
        }
    }

    @Override // ht4.x0
    public void g(int i16, ht4.y0 y0Var, Object obj) {
        s();
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        if (this.f194121p != null) {
            return (this.B != 0 ? this.A + 1 : this.A) + 1;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewRecentConversationAdapter", "getCount: dataCursor == null ", null);
        return 0;
    }

    @Override // com.tencent.mm.ui.contact.o4, android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        if (this.B == 0 || i16 >= this.f194122q) {
            return super.getItemViewType(i16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "getItemViewType:  return HORIZONTAL_RECENT_FORWARD_LIST Type", null);
        return 9;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public com.tencent.mm.ui.contact.item.d j(int i16) {
        int i17;
        com.tencent.mm.ui.contact.item.u0 u0Var;
        int i18 = this.f194122q;
        int i19 = this.B;
        if (i19 != 0 && i16 == 0) {
            return v(i16);
        }
        if (i16 == i18) {
            return u(i16);
        }
        if (i16 < 0) {
            return null;
        }
        if (this.f194125t == 1) {
            i17 = i19 != 0 ? i16 - 2 : i16 - 1;
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewRecentConversationAdapter", "Actually dead branch. position=%d", Integer.valueOf(i16));
            i17 = i16;
        }
        if (!this.f194121p.moveToPosition(i17)) {
            com.tencent.mm.ui.contact.item.k0 k0Var = new com.tencent.mm.ui.contact.item.k0(4, i16);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NewRecentConversationAdapter", "wrong case: %s, %s", Boolean.valueOf(this.f194121p.isClosed()), Integer.valueOf(i17));
            return k0Var;
        }
        com.tencent.mm.ui.contact.item.c0 c0Var = new com.tencent.mm.ui.contact.item.c0(i16);
        com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
        p3Var.convertFrom(this.f194121p);
        rg0.j1.i();
        c0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(p3Var.l1()));
        if (c0Var.A == null) {
            rg0.j1.i();
            c0Var.f(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(p3Var.l1()));
        }
        c0Var.f193914e = this.f194114f;
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(p3Var.l1())) {
            c0Var.f193922m = true;
            if (i16 == this.f194122q + 1 && (u0Var = this.F) != null) {
                this.G = true;
                u0Var.h(R.drawable.agd);
            }
        }
        if (i16 == this.f194122q - 1) {
            c0Var.f193921l = true;
        }
        String str = c0Var.f193927r;
        if (((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().M(str)) {
            this.f194129x++;
        }
        ((HashMap) this.f194127v).put(str, Integer.valueOf(i16 - this.f194122q));
        return c0Var;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void k() {
        h();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "finish!", null);
        t();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().e(this);
    }

    @Override // com.tencent.mm.ui.contact.o4
    public boolean n(AdapterView adapterView, View view, int i16, long j16) {
        com.tencent.mm.ui.contact.item.q1 q1Var = this.E;
        if (q1Var != null && i16 != q1Var.f193911b && q1Var != null) {
            q1Var.i(false);
        }
        return false;
    }

    @Override // com.tencent.mm.ui.contact.o4
    public void q(boolean z16) {
        super.q(z16);
    }

    @Override // com.tencent.mm.ui.contact.z4
    public void s() {
        List listD;
        Cursor cursor;
        List list = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "resetData", null);
        t();
        new ArrayList();
        this.B = 0;
        int i16 = this.f194124s;
        if (h5.d(i16, 4)) {
            if (!this.I) {
                List listC = j3.c();
                if (!com.tencent.mm.sdk.platformtools.x8.L0(listC)) {
                    com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                    List list2 = this.f194328m;
                    ht4.e0 e0Var = no.a.K1;
                    this.f194120o = q3VarGa.t(listC, 3, list2, null, this.f194327i, "");
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "resetData: recent forward control switch on", null);
                list = listC;
            }
            com.tencent.mm.storage.q3 q3VarGa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list3 = this.f194328m;
            ht4.e0 e0Var2 = no.a.K1;
            this.f194119n = q3VarGa2.D(3, list3, null, this.f194327i, "");
        } else if (h5.d(i16, 16)) {
            if (!this.I) {
                List listB = j3.b();
                if (!com.tencent.mm.sdk.platformtools.x8.L0(listB)) {
                    com.tencent.mm.storage.q3 q3VarGa3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                    List list4 = this.f194328m;
                    ht4.e0 e0Var3 = no.a.K1;
                    this.f194120o = q3VarGa3.t(listB, 5, list4, null, this.f194327i, "");
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "resetData: recent forward control switch on", null);
                list = listB;
            }
            com.tencent.mm.storage.q3 q3VarGa4 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list5 = this.f194328m;
            ht4.e0 e0Var4 = no.a.K1;
            this.f194119n = q3VarGa4.D(5, list5, null, this.f194327i, "");
        } else {
            if (this.I) {
                listD = null;
            } else {
                listD = j3.d();
                if (!com.tencent.mm.sdk.platformtools.x8.L0(listD)) {
                    com.tencent.mm.storage.q3 q3VarGa5 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                    List list6 = this.f194328m;
                    ht4.e0 e0Var5 = no.a.K1;
                    this.f194120o = q3VarGa5.t(listD, 1, list6, null, this.f194327i, "");
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "resetData: recent forward control switch on", null);
            com.tencent.mm.storage.q3 q3VarGa6 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            List list7 = this.f194328m;
            ht4.e0 e0Var6 = no.a.K1;
            this.f194119n = q3VarGa6.D(1, list7, null, this.f194327i, "");
            list = listD;
        }
        int i17 = this.f194123r ? 2 : 0;
        if (!com.tencent.mm.sdk.platformtools.x8.L0(list) && (cursor = this.f194120o) != null) {
            this.B = cursor.getCount();
        }
        int count = this.f194119n.getCount();
        this.A = count;
        if (count <= 0) {
            this.f194122q = this.f194112d.M3().getHeaderViewsCount();
        } else if (this.B == 0) {
            this.f194122q = 0 + i17;
        } else {
            this.f194122q = 0 + i17 + 1;
        }
        this.f194121p = this.f194119n;
        h();
    }

    public void t() {
        Cursor cursor = this.f194119n;
        if (cursor != null) {
            cursor.close();
            this.f194119n = null;
        }
        Cursor cursor2 = this.f194120o;
        if (cursor2 != null) {
            cursor2.close();
            this.f194120o = null;
        }
        Cursor cursor3 = this.f194121p;
        if (cursor3 != null) {
            cursor3.close();
            this.f194121p = null;
        }
    }

    public com.tencent.mm.ui.contact.item.u0 u(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "createHeaderViewDataItem: isSupportForwardToWeWork:%s", Boolean.valueOf(this.H));
        com.tencent.mm.ui.contact.item.u0 u0Var = new com.tencent.mm.ui.contact.item.u0(i16);
        u0Var.H = this.H;
        u0Var.G = this.f194118J;
        u0Var.B = new j6(this);
        this.F = u0Var;
        return u0Var;
    }

    public com.tencent.mm.ui.contact.item.q1 v(int i16) {
        com.tencent.mm.ui.contact.item.q1 q1Var = new com.tencent.mm.ui.contact.item.q1(i16);
        this.E = q1Var;
        ArrayList arrayList = new ArrayList();
        Cursor cursor = this.f194120o;
        if (cursor != null && cursor.getCount() > 0) {
            int i17 = 1;
            while (this.f194120o.moveToNext()) {
                Cursor cursor2 = this.f194120o;
                String contactUserName = cursor2.getString(cursor2.getColumnIndex(gl.d4.COL_USERNAME));
                rg0.j1.i();
                com.tencent.mm.storage.d3 d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().L(contactUserName);
                if (d3VarL == null) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewRecentConversationAdapter", "parse: contact == null", null);
                    rg0.j1.i();
                    d3VarL = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().f0(contactUserName);
                }
                String displayNickName = ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).aa(d3VarL);
                kotlin.jvm.internal.o.g(contactUserName, "contactUserName");
                kotlin.jvm.internal.o.g(displayNickName, "displayNickName");
                u8 u8Var = new u8(new v8(contactUserName, displayNickName, false, false, false, 28, null));
                arrayList.add(u8Var);
                this.f194128w.put(u8Var.f194260d.f194270a, Integer.valueOf(i17));
                i17++;
            }
        }
        q1Var.B = arrayList;
        u8 u8Var2 = new u8(new v8("", "", false, false, false, 28, null));
        u8Var2.f194261e = 1;
        arrayList.add(u8Var2);
        com.tencent.mm.ui.contact.item.q1 q1Var2 = this.E;
        q1Var2.f193914e = this.f194114f;
        l6 l6Var = new l6(this);
        q1Var2.getClass();
        q1Var2.C = l6Var;
        com.tencent.mm.ui.contact.item.q1 q1Var3 = this.E;
        m6 m6Var = new m6(this);
        q1Var3.getClass();
        q1Var3.D = m6Var;
        this.E.getClass();
        this.f194126u = true;
        return this.E;
    }

    public int w(String str) {
        if (z(str)) {
            return ((Integer) this.f194128w.get(str)).intValue();
        }
        return 0;
    }

    public int x(String str) {
        if (y(str)) {
            return ((Integer) this.f194127v.get(str)).intValue();
        }
        return 0;
    }

    public boolean y(String str) {
        Map map;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (map = this.f194127v) == null || map.isEmpty()) {
            return false;
        }
        return map.containsKey(str);
    }

    public boolean z(String str) {
        Map map;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || (map = this.f194128w) == null || map.isEmpty()) {
            return false;
        }
        return map.containsKey(str);
    }
}
