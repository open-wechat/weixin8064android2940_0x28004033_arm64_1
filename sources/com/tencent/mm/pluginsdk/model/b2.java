package com.tencent.mm.pluginsdk.model;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import com.tencent.tav.coremedia.TimeUtil;
import dl.d4;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import nt0.g9;
import nt0.n8;
import nt0.s9;
import vz1.g4;
import wq4.al0;
import wq4.bl0;
import wq4.bm0;
import wq4.cl0;
import wq4.km0;
import wq4.tl0;
import wq4.u26;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class b2 {

    /* renamed from: a */
    public static final SimpleDateFormat f178956a = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);

    public static void a(zk0 zk0Var) {
        bl0 bl0Var;
        al0 al0Var = zk0Var.A1;
        if (al0Var == null || (bl0Var = al0Var.f394860d) == null) {
            return;
        }
        String str = bl0Var.f395664f;
        if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(str)) {
            String strBa = ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).Ba(str);
            String strNa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(strBa, ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ya(str));
            if (x8.K0(strNa)) {
                return;
            }
            if ("3552365301".equals(strBa)) {
                strNa = "@" + strNa;
            }
            zk0Var.J0(strNa);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:462:0x04df  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0b24  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0b3e  */
    /* JADX WARN: Removed duplicated region for block: B:606:0x0b66  */
    /* JADX WARN: Removed duplicated region for block: B:608:0x0b7b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(android.content.Context r16, com.tencent.mm.autogen.events.DoFavoriteEvent r17, com.tencent.mm.storage.i8 r18, boolean r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 3032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.b2.b(android.content.Context, com.tencent.mm.autogen.events.DoFavoriteEvent, com.tencent.mm.storage.i8, boolean):boolean");
    }

    public static boolean c(Context context, DoFavoriteEvent doFavoriteEvent, i8 i8Var) {
        String str;
        zk0 zk0VarK;
        b8 b8VarP3 = ((k8) n8.b().v()).P3(i8Var.j());
        al0 al0Var = new al0();
        al0Var.f394860d = i(i8Var);
        int i16 = b8VarP3.f183275q;
        Set set = nt0.b2.f314095a;
        if (com.tencent.mm.storage.d3.C3(i16)) {
            zk0VarK = new zk0();
            zk0VarK.j0(j(i8Var));
            zk0VarK.k0(16);
            zk0VarK.p0(i8Var.j());
            zk0VarK.B0(true);
            zk0VarK.A0(true);
            zk0VarK.A1 = al0Var;
            zk0VarK.n0(l(al0Var.f394860d));
            zk0VarK.o0(m(al0Var.f394860d));
            zk0VarK.x0(i8Var.P0());
            if (com.tencent.mm.storage.d3.d4(al0Var.f394860d.f395670o)) {
                String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(al0Var.f394860d.f395670o, true));
                if (!x8.K0(strA)) {
                    zk0VarK.J0(strA);
                }
            }
        } else if (com.tencent.mm.storage.d3.d4(b8VarP3.f183259a) || ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).fa(b8VarP3)) {
            String strMa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma(b8VarP3.f183284z, "openim_card_type_name", mx0.a0.TYPE_WORDING);
            if (TextUtils.isEmpty(strMa)) {
                str = context.getResources().getString(R.string.vb) + " " + b8VarP3.c();
            } else {
                str = String.format("[%s]", strMa);
            }
            zk0VarK = k(i8Var, str, al0Var);
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(context.getString(R.string.vb));
            sb6.append(" " + b8VarP3.c());
            zk0VarK = k(i8Var, sb6.toString(), al0Var);
        }
        a(zk0VarK);
        doFavoriteEvent.f51437g.f212557a.f410838f.add(zk0VarK);
        doFavoriteEvent.f51437g.f212558b.f403254u++;
        return true;
    }

    public static boolean d(Context context, DoFavoriteEvent doFavoriteEvent, i8 i8Var) {
        al0 al0Var = new al0();
        al0Var.f394860d = i(i8Var);
        mx0.y yVar = (mx0.y) bv4.n0.c(mx0.y.class);
        String strJ = i8Var.j();
        ((ox0.t1) yVar).getClass();
        nx0.j0 j0VarA = nx0.n0.a(strJ);
        zk0 zk0Var = new zk0();
        if (j0VarA != null) {
            String strA = j0VarA.a();
            String str = j0VarA.f315050a;
            boolean z16 = x8.f182599a;
            if (strA == null) {
                strA = str;
            }
            zk0Var.R0(strA);
        }
        zk0Var.j0(j(i8Var));
        zk0Var.k0(31);
        zk0Var.p0(i8Var.j());
        zk0Var.B0(true);
        zk0Var.A0(true);
        zk0Var.A1 = al0Var;
        zk0Var.n0(l(al0Var.f394860d));
        zk0Var.o0(m(al0Var.f394860d));
        zk0Var.x0(i8Var.P0());
        a(zk0Var);
        doFavoriteEvent.f51437g.f212557a.f410838f.add(zk0Var);
        doFavoriteEvent.f51437g.f212558b.f403254u++;
        return true;
    }

    public static boolean e(DoFavoriteEvent doFavoriteEvent, i8 i8Var, boolean z16) {
        boolean z17;
        al0 al0Var = new al0();
        al0Var.f394860d = i(i8Var);
        zk0 zk0Var = new zk0();
        zk0Var.j0(j(i8Var));
        zk0Var.V = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).cb(i8Var, v55.w.f378991s, i8Var.I0(), false);
        zk0Var.W = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).lb(i8Var, i8Var.I0(), false);
        zk0Var.l0(w6.o(zk0Var.V));
        zk0Var.x0(i8Var.P0());
        if (i8Var.X2()) {
            zk0Var.k0(15);
        } else {
            zk0Var.k0(4);
        }
        hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI0 = i8Var.I0();
        ((gb0.i1) v0Var).getClass();
        aw0.t2 t2VarG = aw0.b3.g(strI0);
        if (t2VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetFavRecordDataSource", "video info null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cab;
            return false;
        }
        ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ma(zk0Var.V, i8Var.getMsgId(), 3);
        hb0.v0 v0Var2 = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String str = t2VarG.S;
        ((gb0.i1) v0Var2).getClass();
        aw0.t2 t2VarG2 = aw0.b3.g(str);
        if (t2VarG2 == null || t2VarG2.f9972i != 199) {
            z17 = false;
        } else {
            zk0Var.V = ((gb0.c) ((dp4.m) bv4.n0.c(dp4.m.class))).da(i8Var, false);
            t2VarG = t2VarG2;
            z17 = true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetFavRecordDataSource", "video length is %d", Integer.valueOf(t2VarG.f9969f));
        if (t2VarG.f9969f > ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Qb()) {
            doFavoriteEvent.f51437g.f212568l = R.string.cds;
            return false;
        }
        if (i8Var.X2() && aw0.b3.a(t2VarG.d())) {
            doFavoriteEvent.f51437g.f212568l = R.string.cab;
            return false;
        }
        zk0Var.r0(t2VarG.f9976m);
        zk0Var.A1 = al0Var;
        zk0Var.n0(l(al0Var.f394860d));
        zk0Var.o0(m(al0Var.f394860d));
        if (com.tencent.mm.storage.d3.d4(al0Var.f394860d.f395670o)) {
            String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(al0Var.f394860d.f395670o, true));
            if (!x8.K0(strA)) {
                zk0Var.J0(strA);
            }
        }
        a(zk0Var);
        zk0Var.I0(i8Var.getMsgId());
        zk0Var.y0(s9.u(i8Var.G));
        zk0Var.u0(t2VarG.f9969f);
        if (z16) {
            Map mapC = da.c(t2VarG.g(), "msg", null);
            if (mapC != null) {
                zk0Var.e0((String) mapC.get(".msg.videomsg.$".concat(z17 ? "cdnrawvideourl" : "cdnvideourl")));
                zk0Var.d0((String) mapC.get(".msg.videomsg.$".concat(z17 ? "cdnrawvideoaeskey" : "aeskey")));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetFavRecordDataSource", "cdntra parse video recv xml failed", null);
            }
        }
        doFavoriteEvent.f51437g.f212557a.f410838f.add(zk0Var);
        doFavoriteEvent.f51437g.f212558b.f403243g++;
        hb0.v0 v0Var3 = (hb0.v0) bv4.n0.c(hb0.v0.class);
        String strI02 = i8Var.I0();
        ((gb0.i1) v0Var3).getClass();
        aw0.t2 t2VarG3 = aw0.b3.g(strI02);
        zk0Var.K0(t2VarG3.F);
        u26 u26Var = t2VarG3.E;
        if (u26Var != null && !x8.K0(u26Var.f411255m)) {
            cl0 cl0Var = new cl0();
            cl0Var.f396531d = u26Var.f411249d;
            cl0Var.f396532e = u26Var.f411250e;
            cl0Var.f396533f = u26Var.f411251f;
            cl0Var.f396534g = u26Var.f411252g;
            cl0Var.f396535h = u26Var.f411253h;
            cl0Var.f396536i = u26Var.f411254i;
            cl0Var.f396537m = u26Var.f411255m;
            cl0Var.f396538n = u26Var.f411256n;
            zk0Var.F1 = cl0Var;
        }
        return true;
    }

    public static boolean f(Context context, DoFavoriteEvent doFavoriteEvent, i8 i8Var, int i16) {
        al0 al0Var = new al0();
        al0Var.f394860d = i(i8Var);
        doFavoriteEvent.f51437g.f212557a.f410838f.add(k(i8Var, i16 == 1 ? context.getString(R.string.tf) : i16 == 2 ? context.getString(R.string.x6) : i16 == 3 ? context.getString(R.string.ym) : null, al0Var));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:382:0x057a  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0865 A[Catch: Exception -> 0x088e, TryCatch #0 {Exception -> 0x088e, blocks: (B:408:0x0612, B:410:0x062c, B:411:0x0631, B:413:0x0637, B:416:0x0646, B:465:0x0852, B:467:0x0865, B:472:0x087f), top: B:517:0x0612 }] */
    /* JADX WARN: Removed duplicated region for block: B:510:0x0910  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean g(android.content.Context r25, com.tencent.mm.autogen.events.DoFavoriteEvent r26, com.tencent.mm.storage.i8 r27, boolean r28) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.b2.g(android.content.Context, com.tencent.mm.autogen.events.DoFavoriteEvent, com.tencent.mm.storage.i8, boolean):boolean");
    }

    public static boolean h(Context context, DoFavoriteEvent doFavoriteEvent, String str, List list, boolean z16, boolean z17) {
        if (doFavoriteEvent == null || list == null || list.isEmpty() || context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavRecordDataSource", "fill favorite event fail, event or msgs is null", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            if (s9.z(i8Var)) {
                int type = i8Var.getType() & 65535;
                if (type == 1) {
                    i8Var.g1(context.getString(R.string.ys));
                } else if (type == 3) {
                    i8Var.g1(context.getString(R.string.xd));
                    i8Var.setType(1);
                } else if (type == 43) {
                    i8Var.g1(context.getString(R.string.zi));
                    i8Var.setType(1);
                } else if (type == 49) {
                    i8Var.g1(context.getString(R.string.z5));
                    i8Var.setType(1);
                }
            }
        }
        ((xt.o) ((yt.u2) bv4.n0.c(yt.u2.class))).getClass();
        boolean zF = bu0.z.f(str);
        int size = list.size();
        d4 d4Var = doFavoriteEvent.f51437g;
        if (size == 1 && !z17) {
            i8 i8Var2 = (i8) list.get(0);
            if (!i8Var2.w2()) {
                return x1.k(doFavoriteEvent, i8Var2);
            }
            LinkedList linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var2.getMsgId(), i8Var2.j()).f347349i;
            if (linkedList != null && linkedList.size() == 1) {
                return x1.k(doFavoriteEvent, i8Var2);
            }
            d4Var.f212557a = new tl0();
            d4Var.f212558b = new km0();
            tl0 tl0Var = d4Var.f212557a;
            bm0 bm0Var = new bm0();
            bm0Var.e(str);
            bm0Var.g(1);
            boolean z18 = x8.f182599a;
            bm0Var.c(System.currentTimeMillis());
            bm0Var.i("");
            tl0Var.o(bm0Var);
            d4Var.f212559c = 14;
            return g(context, doFavoriteEvent, i8Var2, z16);
        }
        d4Var.f212557a = new tl0();
        d4Var.f212558b = new km0();
        if (zF) {
            long jY0 = ((i8) list.get(0)).y0();
            String str2 = cu0.r.f206087a;
            String str3 = bu0.x2.ya().G0(jY0).field_bizChatServId;
            if (cu0.r.o(str3)) {
                d4Var.f212557a.p(context.getString(R.string.hsy));
            } else {
                cu0.a0 a0VarD = cu0.r.d(str);
                if (a0VarD != null) {
                    d4Var.f212557a.p(context.getString(R.string.cc5, a0VarD.field_userName, cu0.r.l(str3)));
                }
            }
        } else if (com.tencent.mm.storage.d3.E4(str)) {
            d4Var.f212557a.p(context.getString(R.string.hsy));
        } else {
            String strM = nt0.w1.m();
            boolean z19 = x8.f182599a;
            ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
            String strF = nt0.x1.f(str);
            if (strF == null) {
                strF = "";
            }
            if (strM.equals(strF)) {
                d4Var.f212557a.p(context.getString(R.string.cc6, strM));
            } else {
                tl0 tl0Var2 = d4Var.f212557a;
                String strM2 = nt0.w1.m();
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                tl0Var2.p(context.getString(R.string.cc5, strM2, nt0.x1.f(str)));
            }
        }
        tl0 tl0Var3 = d4Var.f212557a;
        String str4 = tl0Var3.f410846q;
        bm0 bm0Var2 = new bm0();
        bm0Var2.e(str);
        bm0Var2.g(1);
        boolean z26 = x8.f182599a;
        bm0Var2.c(System.currentTimeMillis());
        bm0Var2.i("");
        tl0Var3.o(bm0Var2);
        d4Var.f212559c = 14;
        Iterator it5 = list.iterator();
        boolean z27 = false;
        boolean z28 = true;
        while (it5.hasNext()) {
            if (g(context, doFavoriteEvent, (i8) it5.next(), z16)) {
                z27 = true;
            } else {
                z28 = false;
            }
        }
        if (z27 && d4Var.f212568l > 0) {
            d4Var.f212568l = 0;
        }
        return z28;
    }

    public static bl0 i(i8 i8Var) {
        bl0 bl0Var = new bl0();
        if (i8Var != null) {
            if (i8Var.J0() == 0) {
                bl0Var.i(i8Var.V0());
                bl0Var.o(nt0.w1.s());
                if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                    bl0Var.k(i8Var.j() != null ? i8Var.j().substring(0, Math.max(0, i8Var.j().indexOf(58))) : "");
                    if (!x8.K0(bl0Var.f395670o) && !i8Var.e3()) {
                        i8Var.g1(i8Var.j().substring(bl0Var.f395670o.length() + 1));
                        if (i8Var.j().length() > 0 && '\n' == i8Var.j().charAt(0)) {
                            i8Var.g1(i8Var.j().substring(1));
                        }
                        if (i8Var.l2()) {
                            if (!x8.K0(i8Var.c1()) && i8Var.c1().startsWith(bl0Var.f395670o)) {
                                i8Var.K1(i8Var.c1().substring(bl0Var.f395670o.length() + 1));
                            }
                            if (i8Var.c1().length() > 0 && '\n' == i8Var.c1().charAt(0)) {
                                i8Var.K1(i8Var.c1().substring(1));
                            }
                        }
                    }
                }
            } else {
                bl0Var.i(nt0.w1.s());
                bl0Var.o(i8Var.V0());
                if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                    bl0Var.k(bl0Var.f395664f);
                }
            }
            yt.u2 u2Var = (yt.u2) bv4.n0.c(yt.u2.class);
            String strV0 = i8Var.V0();
            ((xt.o) u2Var).getClass();
            if (bu0.z.f(strV0)) {
                String strD0 = i8Var.D0();
                if (strD0 == null) {
                    strD0 = g9.w(i8Var.G).f314378o;
                }
                bl0Var.k(strD0);
            }
            bl0Var.m(1);
            bl0Var.f395672q = i8Var.getCreateTime();
            bl0Var.f395673r = true;
            bl0Var.f395674s = i8Var.P0() + "";
            bl0Var.f395675t = true;
            if (i8Var.P0() > 0) {
                bl0Var.f395668m = i8Var.P0() + "";
                bl0Var.f395669n = true;
            }
        }
        return bl0Var;
    }

    public static String j(i8 i8Var) {
        return i8Var.J0() == 1 ? (com.tencent.mm.storage.d3.E4(i8Var.V0()) || i8Var.V0().equals("filehelper")) ? String.format("%d", Long.valueOf(i8Var.P0())) : String.format("%s#%d", i8Var.V0(), Long.valueOf(i8Var.P0())) : String.valueOf(i8Var.P0());
    }

    public static zk0 k(i8 i8Var, String str, al0 al0Var) {
        zk0 zk0Var = new zk0();
        zk0Var.j0(j(i8Var));
        zk0Var.k0(1);
        zk0Var.p0(str);
        zk0Var.B0(true);
        zk0Var.A0(true);
        zk0Var.A1 = al0Var;
        zk0Var.n0(l(al0Var.f394860d));
        zk0Var.o0(m(al0Var.f394860d));
        if (com.tencent.mm.storage.d3.d4(al0Var.f394860d.f395670o)) {
            String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(al0Var.f394860d.f395670o, true));
            if (!x8.K0(strA)) {
                zk0Var.J0(strA);
            }
        }
        return zk0Var;
    }

    public static String l(bl0 bl0Var) {
        String str = bl0Var.f395670o;
        if (x8.K0(str)) {
            str = bl0Var.f395664f;
        }
        if (cu0.r.n(str)) {
            return cu0.r.l(str);
        }
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        return nt0.x1.f(str);
    }

    public static String m(bl0 bl0Var) {
        return f178956a.format(new Date(bl0Var.f395672q));
    }

    public static zk0 n(i8 i8Var, rn0.q qVar, int i16) {
        zk0 zk0Var = new zk0();
        zk0Var.j0(j(i8Var));
        zk0Var.L0(qVar.U);
        zk0Var.M0(qVar.V);
        zk0Var.N0(qVar.f347439j);
        if (x8.K0(qVar.A)) {
            zk0Var.g0(qVar.L);
            zk0Var.f0(qVar.T);
            zk0Var.Q0(qVar.N);
            zk0Var.O0(qVar.M);
            if (x8.K0(qVar.L)) {
                zk0Var.B0(true);
            } else {
                zk0Var.B0(false);
            }
        } else {
            zk0Var.U1 = qVar.A;
            zk0Var.V1 = qVar.E;
            zk0Var.Q0(qVar.C);
            zk0Var.O0(qVar.B);
            zk0Var.W1 = qVar.D;
            zk0Var.B0(false);
        }
        r6 r6Var = new r6(z7.a(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true)));
        if (r6Var.m()) {
            zk0Var.W = r6Var.o();
            zk0Var.B0(false);
        }
        zk0Var.A0(true);
        zk0Var.R0(qVar.f347423f);
        zk0Var.p0(qVar.f347427g);
        zk0Var.k0(i16);
        zk0Var.c0(qVar.f347506z2);
        zk0Var.x0(i8Var.P0());
        return zk0Var;
    }
}
