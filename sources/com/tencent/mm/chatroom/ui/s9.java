package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class s9 extends BaseAdapter {

    /* renamed from: d */
    public final String f61521d;

    /* renamed from: e */
    public final com.tencent.mm.storage.e2 f61522e;

    /* renamed from: f */
    public final Context f61523f;

    /* renamed from: g */
    public List f61524g;

    /* renamed from: h */
    public List f61525h = new ArrayList();

    /* renamed from: i */
    public final r53.i3 f61526i = (r53.i3) rg0.j1.s(r53.i3.class);

    /* renamed from: m */
    public final /* synthetic */ SeeRoomMemberUI f61527m;

    public s9(SeeRoomMemberUI seeRoomMemberUI, Context context, com.tencent.mm.storage.e2 e2Var, String str, List list, String str2) {
        this.f61527m = seeRoomMemberUI;
        this.f61522e = e2Var;
        this.f61521d = str;
        this.f61523f = context;
        ((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).getClass();
        d(nt0.s1.m(str));
    }

    @Override // android.widget.Adapter
    /* renamed from: a */
    public o9 getItem(int i16) {
        return (o9) this.f61525h.get(i16);
    }

    public void c(String str) {
        com.tencent.mm.storage.d3 d3Var;
        String str2;
        ArrayList arrayList = new ArrayList();
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f61525h = this.f61524g;
        } else {
            for (o9 o9Var : this.f61524g) {
                if (o9Var != null && (d3Var = o9Var.f61438b) != null && o9Var.f61437a == 1) {
                    if (d3Var.F0() == null || !d3Var.F0().toUpperCase().contains(str.toUpperCase())) {
                        String strH1 = d3Var.h1();
                        com.tencent.mm.storage.e2 e2Var = this.f61522e;
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(SeeRoomMemberUI.L6(e2Var, strH1)) && SeeRoomMemberUI.L6(e2Var, d3Var.h1()).contains(str)) {
                            arrayList.add(o9Var);
                        } else if (d3Var.k2() != null && d3Var.k2().toUpperCase().contains(str.toUpperCase())) {
                            arrayList.add(o9Var);
                        } else if (d3Var.Y0() != null && d3Var.Y0().toUpperCase().contains(str.toUpperCase())) {
                            arrayList.add(o9Var);
                        } else if (d3Var.y0() != null && d3Var.y0().contains(str)) {
                            arrayList.add(o9Var);
                        } else if (d3Var.h1() != null && d3Var.h1().contains(str)) {
                            arrayList.add(o9Var);
                        } else if (!d3Var.u2()) {
                            com.tencent.mm.storage.v9 v9VarG0 = ((com.tencent.mm.storage.x9) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ra()).G0(d3Var.h1());
                            if (v9VarG0 != null && (str2 = v9VarG0.field_conRemark) != null && str2.toUpperCase().contains(str.toUpperCase())) {
                                arrayList.add(o9Var);
                            }
                        }
                    } else {
                        arrayList.add(o9Var);
                    }
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SeeRoomMemberUI", "[setMemberListBySearch]", null);
            this.f61525h = arrayList;
        }
        notifyDataSetChanged();
    }

    public void d(List list) {
        com.tencent.mm.storage.e2 e2Var;
        if (list == null) {
            return;
        }
        this.f61525h.clear();
        int i16 = 0;
        while (true) {
            int size = list.size();
            e2Var = this.f61522e;
            if (i16 >= size) {
                break;
            }
            com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) this.f61526i).fa().n((String) list.get(i16), true);
            if (e2Var.R0(d3VarN.h1())) {
                this.f61525h.add(new o9(1, d3VarN, 3));
            } else if (e2Var.O0(d3VarN.h1())) {
                this.f61525h.add(new o9(1, d3VarN, 2));
            } else {
                this.f61525h.add(new o9(1, d3VarN, 1));
            }
            i16++;
        }
        Collections.sort(this.f61525h, new p9(this));
        this.f61525h.add(new o9(2, null));
        if (e2Var.S0()) {
            this.f61525h.add(new o9(3, null));
        }
        this.f61524g = this.f61525h;
        notifyDataSetChanged();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f61525h.size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00ae  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r10, android.view.View r11, android.view.ViewGroup r12) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.chatroom.ui.s9.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }
}
