package oh3;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.feature.emoji.api.z5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import com.tencent.tav.coremedia.TimeUtil;
import dl.d4;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import nt0.g9;
import nt0.s9;
import r53.i3;
import wq4.al0;
import wq4.bl0;
import wq4.bm0;
import wq4.jl0;
import wq4.km0;
import wq4.lm0;
import wq4.po0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class c0 {

    /* renamed from: a */
    public static final SimpleDateFormat f319637a = new SimpleDateFormat(TimeUtil.YYYY2MM2DD_HH1MM1SS);

    public static String a(po0 po0Var) {
        return (TextUtils.isEmpty(po0Var.getString(2)) || (po0Var.getLong(4) & 1) == 1) ? po0Var.getString(1) : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hso, po0Var.getString(2), po0Var.getString(1));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x068a, code lost:
    
        if (r5.f181212i != false) goto L586;
     */
    /* JADX WARN: Removed duplicated region for block: B:617:0x07f6  */
    /* JADX WARN: Removed duplicated region for block: B:680:0x0b13  */
    /* JADX WARN: Removed duplicated region for block: B:695:0x0c1b  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x10a4  */
    /* JADX WARN: Removed duplicated region for block: B:790:0x10c6  */
    /* JADX WARN: Removed duplicated region for block: B:795:0x10ce  */
    /* JADX WARN: Removed duplicated region for block: B:804:0x1155  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(android.content.Context r18, com.tencent.mm.autogen.events.DoFavoriteEvent r19, com.tencent.mm.storage.i8 r20, boolean r21) throws android.content.res.Resources.NotFoundException, org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 4680
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.c0.b(android.content.Context, com.tencent.mm.autogen.events.DoFavoriteEvent, com.tencent.mm.storage.i8, boolean):boolean");
    }

    public static boolean c(DoFavoriteEvent doFavoriteEvent, i8 i8Var) {
        try {
            rn0.k0 k0VarGa = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var.getMsgId(), i8Var.j());
            LinkedList<rn0.q0> linkedList = k0VarGa.f347349i;
            if (linkedList != null) {
                int i16 = 0;
                for (rn0.q0 q0Var : linkedList) {
                    yt.h2 h2Var = (yt.h2) bv4.n0.c(yt.h2.class);
                    String str = q0Var.f347520r;
                    ((xt.a) h2Var).getClass();
                    rj.j jVar = rn0.f0.f347272a;
                    if (!vt0.m.a(str)) {
                        al0 al0Var = new al0();
                        bl0 bl0VarJ = j(i8Var);
                        al0Var.f394860d = bl0VarJ;
                        bl0VarJ.g(k0VarGa.f347346f);
                        al0Var.f394860d.j(q0Var.f347509e);
                        zk0 zk0Var = new zk0();
                        zk0Var.R0(q0Var.f347508d);
                        zk0Var.p0(q0Var.f347515n);
                        zk0Var.j0(l(i8Var));
                        zk0Var.x0(i8Var.P0());
                        if (x8.K0(q0Var.f347513i)) {
                            zk0Var.B0(true);
                        } else {
                            zk0Var.W = au.a.b(q0Var.f347513i);
                        }
                        zk0Var.A0(true);
                        lm0 lm0Var = new lm0();
                        if (!x8.K0(q0Var.f347508d)) {
                            lm0Var.r(q0Var.f347508d);
                        }
                        if (!x8.K0(q0Var.f347515n)) {
                            lm0Var.j(q0Var.f347515n);
                        }
                        if (!x8.K0(q0Var.f347513i)) {
                            ((xt.a) ((yt.h2) bv4.n0.c(yt.h2.class))).getClass();
                            lm0Var.p(rn0.f0.j(q0Var));
                        }
                        if (lm0Var.computeSize() > 0) {
                            lm0Var.o(1);
                            al0Var.f394862f = lm0Var;
                        }
                        zk0Var.k0(5);
                        zk0Var.A1 = al0Var;
                        zk0Var.n0(n(al0Var.f394860d));
                        zk0Var.o0(o(al0Var.f394860d));
                        if (com.tencent.mm.storage.d3.d4(al0Var.f394860d.f395670o)) {
                            String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(al0Var.f394860d.f395670o, true));
                            if (!x8.K0(strA)) {
                                zk0Var.J0(strA);
                            }
                        }
                        doFavoriteEvent.f51437g.f212557a.f410838f.add(zk0Var);
                        doFavoriteEvent.f51437g.f212558b.f403244h++;
                        i16++;
                        String str2 = k0VarGa.f347346f;
                        String str3 = k0VarGa.f347347g;
                        ((xt.a) ((yt.h2) bv4.n0.c(yt.h2.class))).getClass();
                        al0Var.f394876w = rn0.f0.f(q0Var, lm0Var, str2, str3);
                    }
                }
                if (i16 != 0) {
                    return true;
                }
                doFavoriteEvent.f51437g.f212568l = R.string.cak;
                return false;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GetFavRecordDataSourceForRecordMsg", e16, "", new Object[0]);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavRecordDataSourceForRecordMsg", "retransmit app msg error : %s", e16.getLocalizedMessage());
        }
        doFavoriteEvent.f51437g.f212568l = R.string.cam;
        return false;
    }

    public static void d(i8 i8Var, al0 al0Var, lm0 lm0Var) {
        ((xt.a) ((yt.h2) bv4.n0.c(yt.h2.class))).getClass();
        al0Var.f394876w = rn0.f0.e(i8Var, lm0Var);
    }

    public static boolean e(Context context, DoFavoriteEvent doFavoriteEvent, i8 i8Var) {
        String string;
        zk0 zk0VarM;
        b8 b8VarP3 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).Ka().P3(i8Var.j());
        al0 al0Var = new al0();
        al0Var.f394860d = j(i8Var);
        int i16 = b8VarP3.f183275q;
        Set set = nt0.b2.f314095a;
        if (com.tencent.mm.storage.d3.C3(i16)) {
            zk0VarM = new zk0();
            zk0VarM.h0(x8.h1());
            zk0VarM.j0(l(i8Var));
            zk0VarM.x0(i8Var.P0());
            zk0VarM.k0(16);
            zk0VarM.p0(i8Var.j());
            zk0VarM.B0(true);
            zk0VarM.A0(true);
            zk0VarM.A1 = al0Var;
            zk0VarM.n0(n(al0Var.f394860d));
            zk0VarM.o0(o(al0Var.f394860d));
            if (com.tencent.mm.storage.d3.d4(al0Var.f394860d.f395670o)) {
                String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(al0Var.f394860d.f395670o, true));
                if (!x8.K0(strA)) {
                    zk0VarM.J0(strA);
                }
            }
        } else {
            String str = "";
            if (com.tencent.mm.storage.d3.d4(b8VarP3.f183259a) || ((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).fa(b8VarP3)) {
                String strMa = ((ox0.i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).ma(b8VarP3.f183284z, "openim_card_type_name", mx0.a0.TYPE_WORDING);
                if (TextUtils.isEmpty(strMa)) {
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(context.getResources().getString(R.string.vb));
                    if (!x8.K0(b8VarP3.c())) {
                        str = " " + b8VarP3.c();
                    }
                    sb6.append(str);
                    string = sb6.toString();
                } else {
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(String.format("[%s]", strMa));
                    if (!x8.K0(b8VarP3.c())) {
                        str = " " + b8VarP3.c();
                    }
                    sb7.append(str);
                    string = sb7.toString();
                }
                zk0VarM = m(i8Var, string, al0Var);
            } else {
                StringBuilder sb8 = new StringBuilder();
                sb8.append(context.getString(R.string.vb));
                if (!x8.K0(b8VarP3.c())) {
                    str = " " + b8VarP3.c();
                }
                sb8.append(str);
                zk0VarM = m(i8Var, sb8.toString(), al0Var);
            }
        }
        doFavoriteEvent.f51437g.f212557a.f410838f.add(zk0VarM);
        doFavoriteEvent.f51437g.f212558b.f403254u++;
        return true;
    }

    public static boolean f(DoFavoriteEvent doFavoriteEvent, i8 i8Var, boolean z16) {
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavRecordDataSourceForRecordMsg", "doFillMpVideoEventInfo content is null", null);
            return false;
        }
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(4);
        bm0Var.c(System.currentTimeMillis());
        bm0Var.f(qVarU.f347439j);
        tl0Var.o(bm0Var);
        zk0 zk0Var = new zk0();
        zk0Var.h0(x8.h1());
        zk0Var.V = "";
        zk0Var.s0(qVarU.f347499y);
        ((xt.a) ((yt.h2) bv4.n0.c(yt.h2.class))).getClass();
        jl0 jl0VarG = rn0.f0.g(i8Var);
        if (jl0VarG == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavRecordDataSourceForRecordMsg", "doFillMpVideoEventInfo favMpMsgItem is null", null);
            return false;
        }
        zk0Var.r0(jl0VarG.f402508i);
        zk0Var.R0(qVarU.f347423f);
        zk0Var.N0(qVarU.f347439j);
        zk0Var.A0(true);
        zk0Var.B0(true);
        al0 al0Var = new al0();
        al0Var.f394860d = j(i8Var);
        if (i8Var.P2()) {
            al0Var.f394877x = jl0VarG;
        }
        zk0Var.A1 = al0Var;
        zk0Var.I0(i8Var.getMsgId());
        zk0Var.n0(n(al0Var.f394860d));
        zk0Var.o0(o(al0Var.f394860d));
        if (com.tencent.mm.storage.d3.d4(al0Var.f394860d.f395670o)) {
            String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(al0Var.f394860d.f395670o, true));
            if (!x8.K0(strA)) {
                zk0Var.J0(strA);
            }
        }
        doFavoriteEvent.f51437g.f212557a.f410838f.add(zk0Var);
        doFavoriteEvent.f51437g.f212558b.f403243g++;
        zk0Var.k0(4);
        return true;
    }

    public static boolean g(Context context, DoFavoriteEvent doFavoriteEvent, i8 i8Var, int i16) {
        String string;
        String str;
        al0 al0Var = new al0();
        al0Var.f394860d = j(i8Var);
        if (i16 == 1) {
            String strFa = ((com.tencent.mm.feature.emoji.q0) ((z5) bv4.n0.c(z5.class))).fa(i8Var.I0());
            StringBuilder sb6 = new StringBuilder();
            sb6.append(context.getString(R.string.tf));
            if (x8.K0(strFa)) {
                str = "";
            } else {
                str = " " + strFa;
            }
            sb6.append(str);
            string = sb6.toString();
        } else {
            string = i16 == 2 ? context.getString(R.string.x6) : i16 == 3 ? context.getString(R.string.ym) : null;
        }
        doFavoriteEvent.f51437g.f212557a.f410838f.add(m(i8Var, string, al0Var));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:377:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x0601  */
    /* JADX WARN: Removed duplicated region for block: B:526:0x0b27  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean h(android.content.Context r24, com.tencent.mm.autogen.events.DoFavoriteEvent r25, com.tencent.mm.storage.i8 r26, boolean r27, int r28) throws android.content.res.Resources.NotFoundException, org.xml.sax.SAXException, java.io.IOException {
        /*
            Method dump skipped, instructions count: 2879
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: oh3.c0.h(android.content.Context, com.tencent.mm.autogen.events.DoFavoriteEvent, com.tencent.mm.storage.i8, boolean, int):boolean");
    }

    public static boolean i(Context context, DoFavoriteEvent doFavoriteEvent, String str, List list, boolean z16, boolean z17, int i16) {
        if (doFavoriteEvent == null || list == null || list.isEmpty() || context == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavRecordDataSourceForRecordMsg", "fill favorite event fail, event or msgs is null", null);
            if (doFavoriteEvent == null) {
                return false;
            }
            doFavoriteEvent.f51437g.f212568l = R.string.cac;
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
                ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
                return com.tencent.mm.pluginsdk.model.x1.k(doFavoriteEvent, i8Var2);
            }
            LinkedList linkedList = ((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).ga(i8Var2.getMsgId(), i8Var2.j()).f347349i;
            if (linkedList != null && linkedList.size() == 1) {
                ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
                return com.tencent.mm.pluginsdk.model.x1.k(doFavoriteEvent, i8Var2);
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
            return h(context, doFavoriteEvent, i8Var2, z16, i16);
        }
        d4Var.f212557a = new tl0();
        d4Var.f212558b = new km0();
        if (zF) {
            i8 i8Var3 = (i8) list.get(0);
            yt.l2 l2Var = (yt.l2) bv4.n0.c(yt.l2.class);
            long jY0 = i8Var3.y0();
            ((xt.c) l2Var).getClass();
            String str2 = cu0.r.f206087a;
            String str3 = bu0.x2.ya().G0(jY0).field_bizChatServId;
            ((xt.c) ((yt.l2) bv4.n0.c(yt.l2.class))).getClass();
            if (cu0.r.o(str3)) {
                d4Var.f212557a.p(context.getString(R.string.hsy));
            } else {
                ((xt.c) ((yt.l2) bv4.n0.c(yt.l2.class))).getClass();
                cu0.a0 a0VarD = cu0.r.d(str);
                if (a0VarD != null) {
                    tl0 tl0Var2 = d4Var.f212557a;
                    String str4 = a0VarD.field_userName;
                    ((xt.c) ((yt.l2) bv4.n0.c(yt.l2.class))).getClass();
                    tl0Var2.p(context.getString(R.string.cc5, str4, cu0.r.l(str3)));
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
                tl0 tl0Var3 = d4Var.f212557a;
                String strM2 = nt0.w1.m();
                ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                tl0Var3.p(context.getString(R.string.cc5, strM2, nt0.x1.f(str)));
            }
        }
        tl0 tl0Var4 = d4Var.f212557a;
        String str5 = tl0Var4.f410846q;
        bm0 bm0Var2 = new bm0();
        bm0Var2.e(str);
        bm0Var2.g(1);
        boolean z26 = x8.f182599a;
        bm0Var2.c(System.currentTimeMillis());
        bm0Var2.i("");
        tl0Var4.o(bm0Var2);
        d4Var.f212559c = 14;
        Iterator it5 = list.iterator();
        boolean z27 = true;
        boolean z28 = false;
        while (it5.hasNext()) {
            if (h(context, doFavoriteEvent, (i8) it5.next(), z16, i16)) {
                z28 = true;
            } else {
                z27 = false;
            }
        }
        if (z28 && d4Var.f212568l > 0) {
            d4Var.f212568l = 0;
        }
        return z27;
    }

    public static bl0 j(i8 i8Var) {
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
                } else {
                    if (((bw.j) ((bw.g1) bv4.n0.c(bw.g1.class))).ga(i8Var.V0())) {
                        bl0Var.i(i8Var.V0());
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

    public static String k(bl0 bl0Var) {
        return bl0Var.f395670o;
    }

    public static String l(i8 i8Var) {
        return i8Var.J0() == 1 ? (com.tencent.mm.storage.d3.E4(i8Var.V0()) || i8Var.V0().equals("filehelper")) ? String.format("%d", Long.valueOf(i8Var.P0())) : String.format("%s#%d", i8Var.V0(), Long.valueOf(i8Var.P0())) : String.valueOf(i8Var.P0());
    }

    public static zk0 m(i8 i8Var, String str, al0 al0Var) {
        String str2;
        zk0 zk0Var = new zk0();
        zk0Var.h0(x8.h1());
        zk0Var.j0(l(i8Var));
        zk0Var.x0(i8Var.P0());
        zk0Var.k0(1);
        zk0Var.p0(str);
        zk0Var.B0(true);
        zk0Var.A0(true);
        zk0Var.A1 = al0Var;
        zk0Var.n0(n(al0Var.f394860d));
        zk0Var.o0(o(al0Var.f394860d));
        if (com.tencent.mm.storage.d3.d4(al0Var.f394860d.f395670o)) {
            String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(al0Var.f394860d.f395670o, true));
            if (!x8.K0(strA)) {
                zk0Var.J0(strA);
            }
        }
        rn0.q qVarU = rn0.q.u(i8Var.j());
        if (qVarU != null && (str2 = qVarU.f347428g0) != null) {
            if (qVarU.f347435i == 24) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetFavRecordDataSourceForRecordMsg", "getSpecDataItem, convert appContent to favDataItem as FAV_DATA_TYPE_NOTE, original appContent.type: " + qVarU.f347435i + ", recordInfo: " + str2, null);
                zk0Var.k0(21);
                zk0Var.E0(str2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavRecordDataSourceForRecordMsg", "getSpecDataItem, convert appContent to favDataItem as FAV_DATA_TYPE_RECORD, original appContent.type: " + qVarU.f347435i + ", recordInfo: " + str2, null);
            }
        }
        return zk0Var;
    }

    public static String n(bl0 bl0Var) {
        String str = bl0Var.f395670o;
        if (x8.K0(str)) {
            str = bl0Var.f395664f;
        }
        ((xt.c) ((yt.l2) bv4.n0.c(yt.l2.class))).getClass();
        if (cu0.r.n(str)) {
            ((xt.c) ((yt.l2) bv4.n0.c(yt.l2.class))).getClass();
            return cu0.r.l(str);
        }
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        return nt0.x1.f(str);
    }

    public static String o(bl0 bl0Var) {
        return f319637a.format(new Date(bl0Var.f395672q));
    }

    public static zk0 p(i8 i8Var, rn0.q qVar, int i16) {
        zk0 zk0Var = new zk0();
        zk0Var.h0(x8.h1());
        zk0Var.j0(l(i8Var));
        zk0Var.L0(qVar.U);
        zk0Var.M0(qVar.V);
        zk0Var.N0(qVar.f347439j);
        zk0Var.A0(true);
        zk0Var.x0(i8Var.P0());
        r6 r6Var = new r6(z7.a(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true)));
        if (r6Var.m()) {
            zk0Var.W = r6Var.o();
        } else {
            zk0Var.B0(true);
        }
        zk0Var.R0(qVar.f347423f);
        zk0Var.p0(qVar.f347427g);
        zk0Var.k0(i16);
        zk0Var.c0(qVar.f347506z2);
        return zk0Var;
    }
}
