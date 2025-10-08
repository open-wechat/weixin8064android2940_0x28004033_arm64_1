package nd2;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import qb2.h4;
import qb2.nc;
import tw4.t4;
import wq4.fv1;
import wq4.o76;
import y62.cw;
import zd2.d4;

/* loaded from: classes3.dex */
public final class b0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f310115d;

    public b0(s0 s0Var) {
        this.f310115d = s0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17;
        cw cwVar;
        int i18;
        fv1 fv1Var;
        int i19;
        int itemId = menuItem.getItemId();
        s0 s0Var = this.f310115d;
        if (itemId == 1005) {
            ((d4) s0Var.f310226b.a(d4.class)).Y = new h4(null, 0L, 0, 1, 2, null, 0, 0, null, null, null, null, 0, 0, 0, 32743, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new y(s0Var));
            return;
        }
        if (menuItem.getItemId() == 1006) {
            ((d4) s0Var.f310226b.a(d4.class)).Y = new h4(null, 0L, 0, 2, 2, null, 0, 0, null, null, null, null, 0, 0, 0, 32743, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new x(s0Var));
            return;
        }
        if (menuItem.getItemId() == 1007) {
            ((d4) s0Var.f310226b.a(d4.class)).Y = new h4(null, 0L, 0, 3, 2, null, 0, 0, null, null, null, null, 0, 0, 0, 32743, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new w(s0Var));
            return;
        }
        Class<zd2.p2> cls = zd2.p2.class;
        int i26 = 0;
        int i27 = 1;
        if (menuItem.getItemId() == 1023) {
            s0Var.getClass();
            s0.f310224e = true;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            fv1 fv1Var2 = new fv1();
            fv1Var2.set(1, 666666666L);
            fv1Var2.set(3, Long.valueOf(fv1Var2.getLong(1)));
            fv1Var2.set(2, 1);
            arrayList2.add(fv1Var2);
            fv1 fv1Var3 = new fv1();
            fv1Var3.set(1, 7777777L);
            fv1Var3.set(3, Long.valueOf(fv1Var3.getLong(1)));
            arrayList2.add(fv1Var3);
            tb2.e eVar = s0Var.f310226b;
            List list = ((d4) eVar.a(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list, "<get-audienceLinkMicUserList>(...)");
            int i28 = 0;
            for (Object obj : list) {
                int i29 = i28 + 1;
                if (i28 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xd2.p pVar = (xd2.p) obj;
                if (((zd2.p2) eVar.a(cls)).Q3(pVar.f422741w)) {
                    LinkedList list2 = fv1Var2.getList(i26);
                    o76 o76Var = new o76();
                    o76Var.set(i27, pVar.f422719a);
                    o76Var.set(0, pVar.f422721c);
                    list2.add(o76Var);
                } else {
                    LinkedList list3 = fv1Var3.getList(i26);
                    o76 o76Var2 = new o76();
                    o76Var2.set(1, pVar.f422719a);
                    o76Var2.set(0, pVar.f422721c);
                    list3.add(o76Var2);
                }
                String str = pVar.f422721c;
                String str2 = pVar.f422719a;
                String str3 = str2 == null ? "" : str2;
                fv1 fv1Var4 = fv1Var3;
                ji5.n nVar = new ji5.n(0L, 10000000L);
                hi5.d dVar = hi5.e.f262034d;
                arrayList.add(new xd2.k(str, str3, ji5.p.j(nVar, dVar), ji5.p.i(new ji5.k(0, 10), dVar), false, null, 0L, false, ji5.p.j(new ji5.n(0L, 10000000L), dVar), null, 0, 1776, null));
                fv1Var3 = fv1Var4;
                cls = cls;
                i28 = i29;
                i26 = 0;
                i27 = 1;
            }
            ((d4) eVar.a(d4.class)).Y = new h4(null, 0L, 0, 1, 2, arrayList, 2, 0, null, arrayList2, null, null, 2, 0, 0, 28039, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new q0(s0Var));
            ah0.v.T(6000L, r0.f310220d);
            return;
        }
        Class<zd2.p2> cls2 = cls;
        if (menuItem.getItemId() == 1024) {
            s0Var.getClass();
            s0.f310224e = true;
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            long j16 = ji5.p.j(new ji5.n(0L, 100000L), hi5.e.f262034d);
            fv1 fv1Var5 = new fv1();
            fv1Var5.set(1, Long.valueOf(j16));
            fv1Var5.set(3, Long.valueOf(fv1Var5.getLong(1)));
            fv1Var5.set(2, 3);
            arrayList4.add(fv1Var5);
            fv1 fv1Var6 = new fv1();
            fv1Var6.set(1, Long.valueOf(j16));
            fv1Var6.set(3, Long.valueOf(fv1Var6.getLong(1)));
            fv1Var6.set(2, 3);
            arrayList4.add(fv1Var6);
            tb2.e eVar2 = s0Var.f310226b;
            List list4 = ((d4) eVar2.a(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list4, "<get-audienceLinkMicUserList>(...)");
            int i36 = 0;
            for (Object obj2 : list4) {
                int i37 = i36 + 1;
                if (i36 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xd2.p pVar2 = (xd2.p) obj2;
                Class<zd2.p2> cls3 = cls2;
                if (((zd2.p2) eVar2.a(cls3)).Q3(pVar2.f422741w)) {
                    LinkedList list5 = fv1Var5.getList(0);
                    o76 o76Var3 = new o76();
                    fv1Var = fv1Var5;
                    o76Var3.set(1, pVar2.f422719a);
                    o76Var3.set(0, pVar2.f422721c);
                    list5.add(o76Var3);
                    i19 = 0;
                } else {
                    fv1Var = fv1Var5;
                    LinkedList list6 = fv1Var6.getList(0);
                    o76 o76Var4 = new o76();
                    o76Var4.set(1, pVar2.f422719a);
                    i19 = 0;
                    o76Var4.set(0, pVar2.f422721c);
                    list6.add(o76Var4);
                }
                String str4 = pVar2.f422721c;
                String str5 = pVar2.f422719a;
                arrayList3.add(new xd2.k(str4, str5 == null ? "" : str5, j16, ji5.p.i(new ji5.k(i19, 10), hi5.e.f262034d), false, null, 0L, false, j16, null, 0, 1776, null));
                fv1Var5 = fv1Var;
                cls2 = cls3;
                i36 = i37;
            }
            ((d4) eVar2.a(d4.class)).Y = new h4(null, 0L, 0, 3, 2, arrayList3, 2, 0, null, arrayList4, null, null, 2, 0, 0, 28039, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new o0(s0Var));
            ah0.v.T(6000L, p0.f310212d);
            return;
        }
        if (menuItem.getItemId() == 1025) {
            s0Var.getClass();
            s0.f310224e = true;
            ArrayList arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            fv1 fv1Var7 = new fv1();
            fv1Var7.set(1, 666666666L);
            fv1Var7.set(3, Long.valueOf(fv1Var7.getLong(1)));
            LinkedList list7 = fv1Var7.getList(0);
            o76 o76Var5 = new o76();
            tb2.e eVar3 = s0Var.f310226b;
            o76Var5.set(1, ((zd2.x0) eVar3.a(zd2.x0.class)).f444316p.f411178n);
            o76Var5.set(0, ((zd2.v0) eVar3.a(zd2.v0.class)).f444185n);
            list7.add(o76Var5);
            fv1Var7.set(2, 1);
            arrayList6.add(fv1Var7);
            arrayList5.add(new xd2.k(((zd2.v0) eVar3.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar3.a(zd2.x0.class)).f444316p.f411178n, 9900000000L, ji5.p.i(new ji5.k(0, 10), hi5.e.f262034d), false, null, 0L, false, 9900000000L, null, 0, 1776, null));
            List list8 = ((d4) eVar3.a(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list8, "<get-audienceLinkMicUserList>(...)");
            int i38 = 0;
            for (Object obj3 : list8) {
                int i39 = i38 + 1;
                if (i38 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xd2.p pVar3 = (xd2.p) obj3;
                fv1 fv1Var8 = new fv1();
                fv1Var8.set(1, 7777777L);
                fv1Var8.set(3, Long.valueOf(fv1Var8.getLong(1)));
                LinkedList list9 = fv1Var8.getList(0);
                o76 o76Var6 = new o76();
                o76Var6.set(1, pVar3.f422719a);
                o76Var6.set(0, pVar3.f422721c);
                list9.add(o76Var6);
                arrayList6.add(fv1Var8);
                String str6 = pVar3.f422721c;
                String str7 = pVar3.f422719a;
                String str8 = str7 == null ? "" : str7;
                ji5.n nVar2 = new ji5.n(0L, 10000000L);
                hi5.d dVar2 = hi5.e.f262034d;
                arrayList5.add(new xd2.k(str6, str8, ji5.p.j(nVar2, dVar2), ji5.p.i(new ji5.k(0, 10), dVar2), false, null, 0L, false, ji5.p.j(new ji5.n(0L, 10000000L), dVar2), null, 0, 1776, null));
                i38 = i39;
            }
            ((d4) eVar3.a(d4.class)).Y = new h4(null, 0L, 0, 1, 2, arrayList5, 1, 0, null, arrayList6, null, null, 1, 0, 0, 28039, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new i0(s0Var));
            ah0.v.T(6000L, j0.f310183d);
            return;
        }
        if (menuItem.getItemId() == 1026) {
            s0Var.getClass();
            s0.f310224e = true;
            ArrayList arrayList7 = new ArrayList();
            ArrayList arrayList8 = new ArrayList();
            ji5.n nVar3 = new ji5.n(0L, 100000L);
            hi5.d dVar3 = hi5.e.f262034d;
            long j17 = ji5.p.j(nVar3, dVar3);
            fv1 fv1Var9 = new fv1();
            fv1Var9.set(1, Long.valueOf(j17));
            fv1Var9.set(3, Long.valueOf(fv1Var9.getLong(1)));
            LinkedList list10 = fv1Var9.getList(0);
            o76 o76Var7 = new o76();
            tb2.e eVar4 = s0Var.f310226b;
            o76Var7.set(1, ((zd2.x0) eVar4.a(zd2.x0.class)).f444316p.f411178n);
            o76Var7.set(0, ((zd2.v0) eVar4.a(zd2.v0.class)).f444185n);
            list10.add(o76Var7);
            fv1Var9.set(2, 3);
            arrayList8.add(fv1Var9);
            arrayList7.add(new xd2.k(((zd2.v0) eVar4.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar4.a(zd2.x0.class)).f444316p.f411178n, j17, ji5.p.i(new ji5.k(0, 10), dVar3), false, null, 0L, false, j17, null, 0, 1776, null));
            List list11 = ((d4) eVar4.a(d4.class)).f443714w;
            kotlin.jvm.internal.o.f(list11, "<get-audienceLinkMicUserList>(...)");
            int i46 = 0;
            for (Object obj4 : list11) {
                int i47 = i46 + 1;
                if (i46 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xd2.p pVar4 = (xd2.p) obj4;
                fv1 fv1Var10 = new fv1();
                fv1Var10.set(1, Long.valueOf(j17));
                fv1Var10.set(3, Long.valueOf(fv1Var10.getLong(1)));
                LinkedList list12 = fv1Var10.getList(0);
                o76 o76Var8 = new o76();
                o76Var8.set(1, pVar4.f422719a);
                o76Var8.set(0, pVar4.f422721c);
                list12.add(o76Var8);
                arrayList8.add(fv1Var10);
                arrayList7.add(new xd2.k(pVar4.f422721c, ((zd2.x0) eVar4.a(zd2.x0.class)).f444316p.f411178n, j17, ji5.p.i(new ji5.k(0, 10), hi5.e.f262034d), false, null, 0L, false, j17, null, 0, 1776, null));
                i46 = i47;
            }
            ((d4) eVar4.a(d4.class)).Y = new h4(null, 0L, 0, 3, 2, arrayList7, 1, 0, null, arrayList8, null, null, 2, 0, 0, 28039, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new g0(s0Var));
            ah0.v.T(6000L, h0.f310162d);
            return;
        }
        if (menuItem.getItemId() == 1016) {
            s0Var.getClass();
            s0.f310224e = true;
            ArrayList arrayList9 = new ArrayList();
            ArrayList arrayList10 = new ArrayList();
            fv1 fv1Var11 = new fv1();
            fv1Var11.set(1, 666666666L);
            fv1Var11.set(3, Long.valueOf(fv1Var11.getLong(1)));
            LinkedList list13 = fv1Var11.getList(0);
            o76 o76Var9 = new o76();
            tb2.e eVar5 = s0Var.f310226b;
            o76Var9.set(1, ((zd2.x0) eVar5.a(zd2.x0.class)).f444316p.f411178n);
            o76Var9.set(0, ((zd2.v0) eVar5.a(zd2.v0.class)).f444185n);
            list13.add(o76Var9);
            fv1Var11.set(2, 1);
            arrayList10.add(fv1Var11);
            fv1 fv1Var12 = new fv1();
            fv1Var12.set(1, 7777777L);
            fv1Var12.set(3, Long.valueOf(fv1Var12.getLong(1)));
            arrayList10.add(fv1Var12);
            arrayList9.add(new xd2.k(((zd2.v0) eVar5.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar5.a(zd2.x0.class)).f444316p.f411178n, 99000000L, ji5.p.i(new ji5.k(0, 10), hi5.e.f262034d), false, null, 0L, false, 99000000L, null, 0, 1776, null));
            List list14 = ((d4) eVar5.a(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list14, "<get-anchorPkMicUserList>(...)");
            int i48 = 0;
            for (Object obj5 : list14) {
                int i49 = i48 + 1;
                if (i48 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xd2.p pVar5 = (xd2.p) obj5;
                if (i48 == 0) {
                    LinkedList list15 = fv1Var11.getList(0);
                    o76 o76Var10 = new o76();
                    o76Var10.set(1, pVar5.f422719a);
                    o76Var10.set(0, pVar5.f422721c);
                    list15.add(o76Var10);
                } else {
                    LinkedList list16 = fv1Var12.getList(0);
                    o76 o76Var11 = new o76();
                    o76Var11.set(1, pVar5.f422719a);
                    o76Var11.set(0, pVar5.f422721c);
                    list16.add(o76Var11);
                }
                String str9 = pVar5.f422721c;
                String str10 = pVar5.f422719a;
                String str11 = str10 == null ? "" : str10;
                ji5.n nVar4 = new ji5.n(0L, 10000000L);
                hi5.d dVar4 = hi5.e.f262034d;
                arrayList9.add(new xd2.k(str9, str11, ji5.p.j(nVar4, dVar4), ji5.p.i(new ji5.k(0, 10), dVar4), false, null, 0L, false, ji5.p.j(new ji5.n(0L, 10000000L), dVar4), null, 0, 1776, null));
                fv1Var11 = fv1Var11;
                i48 = i49;
                fv1Var12 = fv1Var12;
            }
            ((d4) eVar5.a(d4.class)).Y = new h4(null, 0L, 0, 1, 2, arrayList9, 2, 0, null, arrayList10, null, null, 0, 0, 0, 32135, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new m0(s0Var));
            ah0.v.T(6000L, n0.f310202d);
            return;
        }
        if (menuItem.getItemId() == 1017) {
            s0Var.getClass();
            s0.f310224e = true;
            ArrayList arrayList11 = new ArrayList();
            ArrayList arrayList12 = new ArrayList();
            ji5.n nVar5 = new ji5.n(0L, 100000L);
            hi5.d dVar5 = hi5.e.f262034d;
            long j18 = ji5.p.j(nVar5, dVar5);
            fv1 fv1Var13 = new fv1();
            fv1Var13.set(1, Long.valueOf(j18));
            fv1Var13.set(3, Long.valueOf(fv1Var13.getLong(1)));
            LinkedList list17 = fv1Var13.getList(0);
            o76 o76Var12 = new o76();
            tb2.e eVar6 = s0Var.f310226b;
            o76Var12.set(1, ((zd2.x0) eVar6.a(zd2.x0.class)).f444316p.f411178n);
            o76Var12.set(0, ((zd2.v0) eVar6.a(zd2.v0.class)).f444185n);
            list17.add(o76Var12);
            fv1Var13.set(2, 3);
            arrayList12.add(fv1Var13);
            fv1 fv1Var14 = new fv1();
            fv1Var14.set(1, Long.valueOf(j18));
            fv1Var14.set(3, Long.valueOf(fv1Var14.getLong(1)));
            arrayList12.add(fv1Var14);
            arrayList11.add(new xd2.k(((zd2.v0) eVar6.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar6.a(zd2.x0.class)).f444316p.f411178n, j18, ji5.p.i(new ji5.k(0, 10), dVar5), false, null, 0L, false, j18, null, 0, 1776, null));
            List list18 = ((d4) eVar6.a(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list18, "<get-anchorPkMicUserList>(...)");
            int i56 = 0;
            for (Object obj6 : list18) {
                int i57 = i56 + 1;
                if (i56 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xd2.p pVar6 = (xd2.p) obj6;
                if (i56 == 0) {
                    LinkedList list19 = fv1Var13.getList(0);
                    o76 o76Var13 = new o76();
                    o76Var13.set(1, pVar6.f422719a);
                    o76Var13.set(0, pVar6.f422721c);
                    list19.add(o76Var13);
                    i18 = 0;
                } else {
                    LinkedList list20 = fv1Var14.getList(0);
                    o76 o76Var14 = new o76();
                    o76Var14.set(1, pVar6.f422719a);
                    i18 = 0;
                    o76Var14.set(0, pVar6.f422721c);
                    list20.add(o76Var14);
                }
                String str12 = pVar6.f422721c;
                String str13 = pVar6.f422719a;
                arrayList11.add(new xd2.k(str12, str13 == null ? "" : str13, j18, ji5.p.i(new ji5.k(i18, 10), hi5.e.f262034d), false, null, 0L, false, j18, null, 0, 1776, null));
                i56 = i57;
            }
            ((d4) eVar6.a(d4.class)).Y = new h4(null, 0L, 0, 3, 2, arrayList11, 2, 0, null, arrayList12, null, null, 0, 0, 0, 32135, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new k0(s0Var));
            ah0.v.T(6000L, l0.f310194d);
            return;
        }
        if (menuItem.getItemId() == 1018) {
            s0Var.getClass();
            s0.f310224e = true;
            ArrayList arrayList13 = new ArrayList();
            ArrayList arrayList14 = new ArrayList();
            fv1 fv1Var15 = new fv1();
            fv1Var15.set(1, 666666666L);
            fv1Var15.set(3, Long.valueOf(fv1Var15.getLong(1)));
            LinkedList list21 = fv1Var15.getList(0);
            o76 o76Var15 = new o76();
            tb2.e eVar7 = s0Var.f310226b;
            o76Var15.set(1, ((zd2.x0) eVar7.a(zd2.x0.class)).f444316p.f411178n);
            o76Var15.set(0, ((zd2.v0) eVar7.a(zd2.v0.class)).f444185n);
            list21.add(o76Var15);
            fv1Var15.set(2, 1);
            arrayList14.add(fv1Var15);
            arrayList13.add(new xd2.k(((zd2.v0) eVar7.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar7.a(zd2.x0.class)).f444316p.f411178n, 9900000000L, ji5.p.i(new ji5.k(0, 10), hi5.e.f262034d), false, null, 0L, false, 9900000000L, null, 0, 1776, null));
            List list22 = ((d4) eVar7.a(d4.class)).f443706s;
            kotlin.jvm.internal.o.f(list22, "<get-anchorPkMicUserList>(...)");
            int i58 = 0;
            for (Object obj7 : list22) {
                int i59 = i58 + 1;
                if (i58 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                xd2.p pVar7 = (xd2.p) obj7;
                fv1 fv1Var16 = new fv1();
                fv1Var16.set(1, 7777777L);
                fv1Var16.set(3, Long.valueOf(fv1Var16.getLong(1)));
                LinkedList list23 = fv1Var16.getList(0);
                o76 o76Var16 = new o76();
                o76Var16.set(1, pVar7.f422719a);
                o76Var16.set(0, pVar7.f422721c);
                list23.add(o76Var16);
                arrayList14.add(fv1Var16);
                String str14 = pVar7.f422721c;
                String str15 = ((zd2.x0) eVar7.a(zd2.x0.class)).f444316p.f411178n;
                ji5.n nVar6 = new ji5.n(0L, 10000000L);
                hi5.d dVar6 = hi5.e.f262034d;
                arrayList13.add(new xd2.k(str14, str15, ji5.p.j(nVar6, dVar6), ji5.p.i(new ji5.k(0, 10), dVar6), false, null, 0L, false, ji5.p.j(new ji5.n(0L, 10000000L), dVar6), null, 0, 1776, null));
                i58 = i59;
            }
            ((d4) eVar7.a(d4.class)).Y = new h4(null, 0L, 0, 1, 2, arrayList13, 1, 0, null, arrayList14, null, null, 0, 0, 0, 32135, null);
            s0Var.f310227c.j(aj0.b.f3757f4, null);
            ah0.v.T(5000L, new e0(s0Var));
            ah0.v.T(6000L, f0.f310150d);
            return;
        }
        if (menuItem.getItemId() != 1019) {
            if (menuItem.getItemId() == 1020 || menuItem.getItemId() == 1021 || menuItem.getItemId() == 1022) {
                switch (menuItem.getItemId()) {
                    case TXLiveConstants.PUSH_EVT_ROOM_USERLIST /* 1020 */:
                    default:
                        i17 = 1;
                        break;
                    case TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER /* 1021 */:
                        i17 = 2;
                        break;
                    case TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED /* 1022 */:
                        i17 = 3;
                        break;
                }
                s0Var.b(i17);
                nc ncVar = nc.f334681a;
                LiveRoomControllerStore liveRoomControllerStore = nc.F;
                if (liveRoomControllerStore == null || (cwVar = (cw) liveRoomControllerStore.controller(cw.class)) == null) {
                    return;
                }
                cwVar.f430419u = true;
                kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new a0(s0Var, cwVar.f430416r, cwVar, null), 2, null);
                return;
            }
            return;
        }
        s0Var.getClass();
        s0.f310224e = true;
        ArrayList arrayList15 = new ArrayList();
        ArrayList arrayList16 = new ArrayList();
        ji5.n nVar7 = new ji5.n(0L, 100000L);
        hi5.d dVar7 = hi5.e.f262034d;
        long j19 = ji5.p.j(nVar7, dVar7);
        fv1 fv1Var17 = new fv1();
        fv1Var17.set(1, Long.valueOf(j19));
        fv1Var17.set(3, Long.valueOf(fv1Var17.getLong(1)));
        LinkedList list24 = fv1Var17.getList(0);
        o76 o76Var17 = new o76();
        tb2.e eVar8 = s0Var.f310226b;
        o76Var17.set(1, ((zd2.x0) eVar8.a(zd2.x0.class)).f444316p.f411178n);
        o76Var17.set(0, ((zd2.v0) eVar8.a(zd2.v0.class)).f444185n);
        list24.add(o76Var17);
        fv1Var17.set(2, 3);
        arrayList16.add(fv1Var17);
        arrayList15.add(new xd2.k(((zd2.v0) eVar8.a(zd2.v0.class)).f444185n, ((zd2.x0) eVar8.a(zd2.x0.class)).f444316p.f411178n, j19, ji5.p.i(new ji5.k(0, 10), dVar7), false, null, 0L, false, j19, null, 0, 1776, null));
        List list25 = ((d4) eVar8.a(d4.class)).f443706s;
        kotlin.jvm.internal.o.f(list25, "<get-anchorPkMicUserList>(...)");
        int i66 = 0;
        for (Object obj8 : list25) {
            int i67 = i66 + 1;
            if (i66 < 0) {
                ph5.c0.p();
                throw null;
            }
            xd2.p pVar8 = (xd2.p) obj8;
            fv1 fv1Var18 = new fv1();
            fv1Var18.set(1, Long.valueOf(j19));
            fv1Var18.set(3, Long.valueOf(fv1Var18.getLong(1)));
            LinkedList list26 = fv1Var18.getList(0);
            o76 o76Var18 = new o76();
            o76Var18.set(1, pVar8.f422719a);
            o76Var18.set(0, pVar8.f422721c);
            list26.add(o76Var18);
            arrayList16.add(fv1Var18);
            String str16 = pVar8.f422721c;
            String str17 = pVar8.f422719a;
            arrayList15.add(new xd2.k(str16, str17 == null ? "" : str17, j19, ji5.p.i(new ji5.k(0, 10), hi5.e.f262034d), false, null, 0L, false, j19, null, 0, 1776, null));
            i66 = i67;
        }
        ((d4) eVar8.a(d4.class)).Y = new h4(null, 0L, 0, 3, 2, arrayList15, 1, 0, null, arrayList16, null, null, 0, 0, 0, 32135, null);
        s0Var.f310227c.j(aj0.b.f3757f4, null);
        ah0.v.T(5000L, new c0(s0Var));
        ah0.v.T(6000L, d0.f310134d);
    }
}
