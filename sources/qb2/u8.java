package qb2;

import android.content.Context;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.id1;
import wq4.jo1;
import wq4.ku1;
import wq4.mc1;
import wq4.na4;
import wq4.o44;
import wq4.or0;
import wq4.tf1;
import wq4.th1;
import wq4.ud1;
import wq4.wc1;
import wq4.xa1;
import wq4.y61;
import x52.nl;

/* loaded from: classes3.dex */
public final class u8 {

    /* renamed from: a */
    public static final u8 f334992a = new u8();

    /* renamed from: b */
    public static final String f334993b;

    /* renamed from: c */
    public static final String f334994c;

    /* renamed from: d */
    public static final String f334995d;

    /* renamed from: e */
    public static final String f334996e;

    /* renamed from: f */
    public static final String f334997f;

    /* renamed from: g */
    public static final String f334998g;

    /* renamed from: h */
    public static final String f334999h;

    /* renamed from: i */
    public static final String[] f335000i;

    /* renamed from: j */
    public static final int[] f335001j;

    static {
        nl nlVar = nl.f420402a;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMsgManager", "saveMyselfCommentValue:" + ((Number) ((o32.g) ((oh5.n) nl.A1).getValue()).p()).intValue(), null);
        f334993b = "LAW_MSG_CLIENT_ID";
        f334994c = "WELCOME_MSG_CLIENT_ID";
        f334995d = "BIZ_MSG_CLIENT_ID";
        f334996e = "LOC_MSG_CLIENT_ID";
        f334997f = "GAME_JUMP_MSG_CLIENT_ID";
        f334998g = "MIC_SYS_MSG_ID";
        f334999h = "BEAUTY_SYS_MSG_ID";
        f335000i = new String[]{"WELCOME_MSG_CLIENT_ID", "BIZ_MSG_CLIENT_ID", "LOC_MSG_CLIENT_ID", "GAME_JUMP_MSG_CLIENT_ID", "MIC_SYS_MSG_ID", "BEAUTY_SYS_MSG_ID"};
        f335001j = new int[]{1, CdnLogic.kMediaTypeFavoriteBigFile, 10008, 100000, 10006, 20001, 20002, 20013, 20014, 100001, 20019, 20020, 20031, 20035, 20031, 20032, 20034, 1000066, 20090, 20091, 20098, 20125, 20078, 20122};
    }

    public final void a(tb2.e eVar, int i16, String str) {
        if (eVar != null) {
            String string = i16 == 1 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d47, str) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d5b, str);
            kotlin.jvm.internal.o.d(string);
            ku1 ku1Var = new ku1();
            ku1Var.set(3, 100001);
            ku1Var.set(2, string);
            t tVar = new t(ku1Var);
            tVar.f334925b = i16;
            tVar.f334926c = str;
            ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(tVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00b8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(tb2.e r12, wq4.ux2 r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 359
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.u8.b(tb2.e, wq4.ux2):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(tb2.e r15) {
        /*
            r14 = this;
            if (r15 == 0) goto Le3
            java.lang.Class<zd2.v0> r0 = zd2.v0.class
            androidx.lifecycle.c1 r0 = r15.a(r0)
            zd2.v0 r0 = (zd2.v0) r0
            wq4.a72 r0 = r0.R3
            if (r0 == 0) goto Le3
            r1 = 3
            java.lang.String r2 = r0.getString(r1)
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L20
            int r2 = r2.length()
            if (r2 != 0) goto L1e
            goto L20
        L1e:
            r2 = r3
            goto L21
        L20:
            r2 = r4
        L21:
            r2 = r2 ^ r4
            r5 = 0
            if (r2 == 0) goto L26
            goto L27
        L26:
            r0 = r5
        L27:
            if (r0 == 0) goto Le3
            wq4.ku1 r2 = new wq4.ku1
            r2.<init>()
            r6 = 10018(0x2722, float:1.4038E-41)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r6)
            r2.set(r1, r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            r8 = 2
            java.lang.String r9 = r0.getString(r8)
            r7.append(r9)
            java.lang.String r9 = " \u2022 "
            r7.append(r9)
            java.lang.String r9 = r0.getString(r1)
            r7.append(r9)
            java.lang.String r7 = r7.toString()
            r2.set(r8, r7)
            java.lang.String r7 = qb2.u8.f334996e
            r9 = 6
            r2.set(r9, r7)
            qb2.i8 r7 = new qb2.i8
            r7.<init>(r2, r0)
            java.lang.Class<zd2.t4> r2 = zd2.t4.class
            androidx.lifecycle.c1 r2 = r15.a(r2)
            zd2.t4 r2 = (zd2.t4) r2
            java.util.List r2 = r2.f444085f
            java.lang.String r9 = "<get-msgList>(...)"
            kotlin.jvm.internal.o.f(r2, r9)
            monitor-enter(r2)
            java.util.Iterator r9 = r2.iterator()     // Catch: java.lang.Throwable -> Le0
        L76:
            boolean r10 = r9.hasNext()     // Catch: java.lang.Throwable -> Le0
            if (r10 == 0) goto Lb5
            java.lang.Object r10 = r9.next()     // Catch: java.lang.Throwable -> Le0
            r11 = r10
            qb2.fd r11 = (qb2.fd) r11     // Catch: java.lang.Throwable -> Le0
            int r12 = r11.getType()     // Catch: java.lang.Throwable -> Le0
            if (r12 != r6) goto Lb1
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Le0
            r12.<init>()     // Catch: java.lang.Throwable -> Le0
            java.lang.String r13 = r0.getString(r8)     // Catch: java.lang.Throwable -> Le0
            r12.append(r13)     // Catch: java.lang.Throwable -> Le0
            java.lang.String r13 = " \u2022 "
            r12.append(r13)     // Catch: java.lang.Throwable -> Le0
            java.lang.String r13 = r0.getString(r1)     // Catch: java.lang.Throwable -> Le0
            r12.append(r13)     // Catch: java.lang.Throwable -> Le0
            java.lang.String r12 = r12.toString()     // Catch: java.lang.Throwable -> Le0
            java.lang.String r11 = r11.j()     // Catch: java.lang.Throwable -> Le0
            boolean r11 = kotlin.jvm.internal.o.b(r12, r11)     // Catch: java.lang.Throwable -> Le0
            if (r11 == 0) goto Lb1
            r11 = r4
            goto Lb2
        Lb1:
            r11 = r3
        Lb2:
            if (r11 == 0) goto L76
            goto Lb6
        Lb5:
            r10 = r5
        Lb6:
            monitor-exit(r2)
            if (r10 != 0) goto Lc6
            java.lang.Class<zd2.t4> r0 = zd2.t4.class
            androidx.lifecycle.c1 r15 = r15.a(r0)
            zd2.t4 r15 = (zd2.t4) r15
            java.util.List r15 = r15.f444085f
            r15.add(r7)
        Lc6:
            java.lang.String r15 = "Finder.FinderLiveMsgManager"
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "appendLocationTip:"
            r0.<init>(r1)
            wq4.ku1 r1 = r7.f335030a
            java.lang.String r1 = r1.getString(r8)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r15, r0, r5)
            goto Le3
        Le0:
            r15 = move-exception
            monitor-exit(r2)
            throw r15
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.u8.c(tb2.e):void");
    }

    public final void d(tb2.e eVar, int i16, boolean z16) {
        if (eVar != null) {
            String string = i16 == 1 ? z16 ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d2v) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d2w) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.ead);
            kotlin.jvm.internal.o.d(string);
            ku1 ku1Var = new ku1();
            ku1Var.set(3, 10001);
            ku1Var.set(2, string);
            ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(new vc(ku1Var));
        }
    }

    public final void e(tb2.e eVar) {
        String string;
        if (eVar != null && ((zd2.x0) eVar.a(zd2.x0.class)).R3()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMsgManager", "#appendMicSettingTip isScreenCastGameMode, ignore", null);
            return;
        }
        if (eVar != null) {
            md2.k4 k4Var = md2.k4.f304092a;
            na4 na4Var = ((zd2.d4) eVar.a(zd2.d4.class)).T;
            if (k4Var.x2(na4Var != null ? na4Var.f405535d : 0L)) {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dvz);
            } else {
                na4 na4Var2 = ((zd2.d4) eVar.a(zd2.d4.class)).T;
                if (k4Var.y2(na4Var2 != null ? na4Var2.f405535d : 0L)) {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dw0);
                } else {
                    na4 na4Var3 = ((zd2.d4) eVar.a(zd2.d4.class)).T;
                    if (k4Var.w2(na4Var3 != null ? na4Var3.f405535d : 0L)) {
                        string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dvy);
                    } else {
                        na4 na4Var4 = ((zd2.d4) eVar.a(zd2.d4.class)).T;
                        string = k4Var.z2(na4Var4 != null ? na4Var4.f405535d : 0L) ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.lzh) : com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dvx);
                    }
                }
            }
            kotlin.jvm.internal.o.d(string);
            if (!(string.length() == 0)) {
                ku1 ku1Var = new ku1();
                ku1Var.set(3, 10001);
                ku1Var.set(2, string);
                ku1Var.set(6, f334998g);
                ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(new vc(ku1Var));
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMsgManager", "appendMicSettingTip:".concat(string), null);
        }
    }

    public final void f(tb2.e eVar) {
        int i16;
        if (eVar != null) {
            LinkedList linkedList = ((zd2.v0) eVar.a(zd2.v0.class)).N;
            List list = ((zd2.t4) eVar.a(zd2.t4.class)).f444085f;
            kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
            synchronized (list) {
                Iterator it = list.iterator();
                i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    }
                    fd fdVar = (fd) it.next();
                    if (fdVar.getType() == 10001 && fdVar.g() != 0) {
                        break;
                    } else {
                        i16++;
                    }
                }
            }
            if ((linkedList == null || linkedList.isEmpty()) || i16 != -1) {
                return;
            }
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                id1 id1Var = (id1) it5.next();
                String string = id1Var.getString(1);
                if (!(string == null || string.length() == 0)) {
                    vc vcVarA = vc.f335029j.a(id1Var, null);
                    if (vcVarA.s()) {
                        b32.s1 s1VarB = b32.h.f11556a.b(((zd2.v0) eVar.a(zd2.v0.class)).f444185n);
                        vcVarA.D(s1VarB != null ? b32.d.i(s1VarB) : null, 3);
                    }
                    ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(vcVarA);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMsgManager", "appendNotificationInfo:" + id1Var.getString(1), null);
                }
            }
        }
    }

    public final void g(tb2.e eVar, or0 or0Var) throws JSONException {
        StringBuilder sb6 = new StringBuilder("#appendOfficialAccountTips nick=");
        sb6.append(or0Var != null ? or0Var.getString(0) : null);
        sb6.append(" user=");
        sb6.append(or0Var != null ? or0Var.getString(1) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMsgManager", sb6.toString(), null);
        if (eVar == null || or0Var == null) {
            return;
        }
        ku1 ku1Var = new ku1();
        ku1Var.set(3, 10019);
        ku1Var.set(2, or0Var.getString(0));
        ku1Var.set(6, f334995d);
        ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(new v8(ku1Var, or0Var));
        ((yc2.p0) bv4.n0.c(yc2.p0.class)).Ld(false, or0Var.getString(1), or0Var.getString(0));
    }

    public final void h(tb2.e eVar) {
        y61 y61Var;
        String string;
        Object next;
        if (eVar == null || (y61Var = ((zd2.v0) eVar.a(zd2.v0.class)).f444161i) == null || (string = y61Var.getString(0)) == null) {
            return;
        }
        ku1 ku1Var = new ku1();
        ku1Var.set(3, 10001);
        ku1Var.set(2, string);
        ku1Var.set(6, f334993b);
        vc vcVar = new vc(ku1Var);
        List list = ((zd2.t4) eVar.a(zd2.t4.class)).f444085f;
        kotlin.jvm.internal.o.f(list, "<get-msgList>(...)");
        synchronized (list) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                fd fdVar = (fd) next;
                if (fdVar.getType() == 10001 && kotlin.jvm.internal.o.b(string, fdVar.j())) {
                    break;
                }
            }
        }
        if (next == null) {
            ((zd2.t4) eVar.a(zd2.t4.class)).f444100x.add(f334993b);
            ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(0, vcVar);
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveMsgManager", "appendSysLawTip:" + vcVar.f335030a.getString(2), null);
        nl nlVar = nl.f420402a;
        if (((Boolean) ((q32.a) ((oh5.n) nl.f420583w4).getValue()).p()).booleanValue()) {
            xa1 xa1Var = new xa1();
            xa1Var.set(1, 20031);
            mc1 mc1Var = new mc1();
            mc1Var.set(0, 1);
            mc1Var.set(1, 65);
            mc1Var.set(2, 75);
            xa1Var.set(4, new com.tencent.mm.protobuf.g(mc1Var.toByteArray()));
            xa1Var.set(12, Long.valueOf(System.currentTimeMillis()));
            ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(new y6(xa1Var));
            xa1 xa1Var2 = new xa1();
            xa1Var2.set(1, 20031);
            mc1 mc1Var2 = new mc1();
            mc1Var2.set(0, 1);
            mc1Var2.set(1, 45);
            mc1Var2.set(2, 55);
            xa1Var2.set(4, new com.tencent.mm.protobuf.g(mc1Var2.toByteArray()));
            xa1Var2.set(12, Long.valueOf(xa1Var.getLong(12) + 3));
            ((zd2.t4) eVar.a(zd2.t4.class)).f444085f.add(new y6(xa1Var2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(tb2.e r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 420
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.u8.i(tb2.e, java.lang.String, java.lang.String):void");
    }

    public final ArrayList j(LinkedList remoteLiveMsg, LinkedList remoteLiveAppMsg) {
        int i16;
        int i17;
        int i18;
        String nickname;
        String nickname2;
        String headUrl;
        int i19;
        tf1 tf1Var;
        FinderContact finderContact;
        FinderContact finderContact2;
        FinderContact finderContact3;
        String nickname3;
        String headUrl2;
        FinderContact finderContact4;
        FinderContact finderContact5;
        ud1 ud1Var;
        String headUrl3;
        String nickname4;
        FinderContact finderContact6;
        FinderContact finderContact7;
        String nickname5;
        tf1 tf1Var2;
        FinderContact finderContact8;
        String headUrl4;
        FinderContact finderContact9;
        String nickname6;
        FinderContact finderContact10;
        String headUrl5;
        FinderContact finderContact11;
        kotlin.jvm.internal.o.g(remoteLiveMsg, "remoteLiveMsg");
        kotlin.jvm.internal.o.g(remoteLiveAppMsg, "remoteLiveAppMsg");
        ArrayList arrayList = new ArrayList();
        Iterator it = remoteLiveMsg.iterator();
        while (true) {
            i16 = 4;
            i17 = 6;
            i18 = 5;
            String str = "";
            int integer = 0;
            if (!it.hasNext()) {
                break;
            }
            ku1 ku1Var = (ku1) it.next();
            if (ph5.z.D(f335001j, ku1Var.getInteger(3))) {
                o44 o44Var = new o44();
                o44Var.set(0, Integer.valueOf(com.tencent.mm.plugin.finder.assist.b3.f96532a.p(ku1Var.getInteger(3))));
                th1 th1Var = (th1) ku1Var.getCustom(8);
                if (th1Var == null || (finderContact9 = (FinderContact) th1Var.getCustom(0)) == null || (nickname5 = finderContact9.getNickname()) == null) {
                    nickname5 = "";
                }
                o44Var.set(1, nickname5);
                th1 th1Var2 = (th1) ku1Var.getCustom(8);
                if (th1Var2 != null && (finderContact8 = (FinderContact) th1Var2.getCustom(0)) != null && (headUrl4 = finderContact8.getHeadUrl()) != null) {
                    str = headUrl4;
                }
                o44Var.set(9, str);
                o44Var.set(2, ku1Var.getString(2));
                o44Var.set(4, Long.valueOf(ku1Var.getLong(5)));
                o44Var.set(5, ku1Var.getString(6));
                o44Var.set(6, ku1Var.getString(9));
                th1 th1Var3 = (th1) ku1Var.getCustom(8);
                if (th1Var3 != null && (tf1Var2 = (tf1) th1Var3.getCustom(5)) != null) {
                    integer = tf1Var2.getInteger(2);
                }
                o44Var.set(8, Integer.valueOf(integer));
                arrayList.add(o44Var);
            } else if (ku1Var.getInteger(3) == 10005) {
                o44 o44Var2 = new o44();
                o44Var2.set(0, Integer.valueOf(com.tencent.mm.plugin.finder.assist.b3.f96532a.p(ku1Var.getInteger(3))));
                th1 th1Var4 = (th1) ku1Var.getCustom(8);
                if (th1Var4 == null || (finderContact11 = (FinderContact) th1Var4.getCustom(0)) == null || (nickname6 = finderContact11.getNickname()) == null) {
                    nickname6 = "";
                }
                o44Var2.set(1, nickname6);
                th1 th1Var5 = (th1) ku1Var.getCustom(8);
                if (th1Var5 != null && (finderContact10 = (FinderContact) th1Var5.getCustom(0)) != null && (headUrl5 = finderContact10.getHeadUrl()) != null) {
                    str = headUrl5;
                }
                o44Var2.set(9, str);
                o44Var2.set(2, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dzq));
                o44Var2.set(4, Long.valueOf(ku1Var.getLong(5)));
                o44Var2.set(5, ku1Var.getString(6));
                o44Var2.set(6, ku1Var.getString(9));
                arrayList.add(o44Var2);
            }
        }
        Iterator it5 = remoteLiveAppMsg.iterator();
        while (it5.hasNext()) {
            xa1 xa1Var = (xa1) it5.next();
            int integer2 = xa1Var.getInteger(1);
            if (integer2 != 20002) {
                if (integer2 != 20009) {
                    if (integer2 == 20014) {
                        if (xa1Var.getInteger(1) == 20014) {
                            ud1Var = new ud1();
                            com.tencent.mm.protobuf.g byteString = xa1Var.getByteString(i16);
                            ud1Var.parseFrom(byteString != null ? byteString.g() : null);
                        } else {
                            ud1Var = null;
                        }
                        boolean z16 = ud1Var instanceof ud1;
                        if (z16) {
                            o44 o44Var3 = new o44();
                            o44Var3.set(0, Integer.valueOf(com.tencent.mm.plugin.finder.assist.b3.f96532a.p(xa1Var.getInteger(1))));
                            o44Var3.set(1, "");
                            th1 th1Var6 = (th1) xa1Var.getCustom(13);
                            if (th1Var6 == null || (finderContact7 = (FinderContact) th1Var6.getCustom(0)) == null || (headUrl3 = finderContact7.getHeadUrl()) == null) {
                                headUrl3 = "";
                            }
                            o44Var3.set(9, headUrl3);
                            if (!z16) {
                                ud1Var = null;
                            }
                            o44Var3.set(8, Integer.valueOf(ud1Var != null ? ud1Var.getInteger(0) : 0));
                            StringBuilder sb6 = new StringBuilder();
                            th1 th1Var7 = (th1) xa1Var.getCustom(13);
                            if (th1Var7 == null || (finderContact6 = (FinderContact) th1Var7.getCustom(0)) == null || (nickname4 = finderContact6.getNickname()) == null) {
                                nickname4 = "";
                            }
                            sb6.append(nickname4);
                            sb6.append(' ');
                            sb6.append(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dyu, Integer.valueOf(o44Var3.getInteger(8))));
                            o44Var3.set(2, sb6.toString());
                            o44Var3.set(i16, Long.valueOf(xa1Var.getLong(12)));
                            o44Var3.set(5, xa1Var.getString(2));
                            o44Var3.set(6, xa1Var.getString(14));
                            arrayList.add(o44Var3);
                        }
                    } else if (integer2 == 20036) {
                        o44 o44Var4 = new o44();
                        o44Var4.set(0, Integer.valueOf(com.tencent.mm.plugin.finder.assist.b3.f96532a.p(xa1Var.getInteger(1))));
                        o44Var4.set(2, new b7(xa1Var).j());
                        o44Var4.set(i16, Long.valueOf(xa1Var.getLong(12)));
                        o44Var4.set(i18, xa1Var.getString(2));
                        o44Var4.set(i17, xa1Var.getString(14));
                        arrayList.add(o44Var4);
                    }
                    i19 = i18;
                } else {
                    wc1 wc1Var = new wc1();
                    com.tencent.mm.protobuf.g byteString2 = xa1Var.getByteString(i16);
                    byte[] bArrG = byteString2 != null ? byteString2.g() : null;
                    if (bArrG != null) {
                        try {
                            wc1Var.parseFrom(bArrG);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                        }
                    }
                    o44 o44Var5 = new o44();
                    o44Var5.set(0, Integer.valueOf(com.tencent.mm.plugin.finder.assist.b3.f96532a.p(xa1Var.getInteger(1))));
                    th1 th1Var8 = (th1) xa1Var.getCustom(13);
                    if (th1Var8 == null || (finderContact5 = (FinderContact) th1Var8.getCustom(0)) == null || (nickname3 = finderContact5.getNickname()) == null) {
                        nickname3 = "";
                    }
                    o44Var5.set(1, nickname3);
                    th1 th1Var9 = (th1) xa1Var.getCustom(13);
                    if (th1Var9 == null || (finderContact4 = (FinderContact) th1Var9.getCustom(0)) == null || (headUrl2 = finderContact4.getHeadUrl()) == null) {
                        headUrl2 = "";
                    }
                    o44Var5.set(9, headUrl2);
                    jo1 jo1Var = (jo1) wc1Var.getCustom(3);
                    o44Var5.set(13, jo1Var != null ? jo1Var.getString(8) : null);
                    o44Var5.set(2, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.dys, o44Var5.getString(13)));
                    o44Var5.set(i16, Long.valueOf(xa1Var.getLong(12)));
                    o44Var5.set(5, xa1Var.getString(2));
                    o44Var5.set(6, xa1Var.getString(14));
                    o44Var5.set(7, Integer.valueOf(wc1Var.getInteger(5)));
                    o44Var5.set(10, wc1Var.getString(0));
                    o44Var5.set(11, Integer.valueOf(wc1Var.getInteger(2)));
                    jo1 jo1Var2 = (jo1) wc1Var.getCustom(3);
                    o44Var5.set(12, jo1Var2 != null ? jo1Var2.getString(2) : null);
                    o44Var5.set(14, wc1Var.getString(6));
                    o44Var5.set(15, Integer.valueOf(wc1Var.getInteger(1)));
                    arrayList.add(o44Var5);
                }
                i19 = 5;
                i17 = 6;
            } else {
                o44 o44Var6 = new o44();
                com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
                o44Var6.set(0, Integer.valueOf(b3Var.p(xa1Var.getInteger(1))));
                Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                Object[] objArr = new Object[2];
                th1 th1Var10 = (th1) xa1Var.getCustom(13);
                if (th1Var10 == null || (finderContact3 = (FinderContact) th1Var10.getCustom(0)) == null || (nickname = finderContact3.getNickname()) == null) {
                    nickname = "";
                }
                objArr[0] = b3Var.j(nickname, 6);
                th1 th1Var11 = (th1) xa1Var.getCustom(0);
                if (th1Var11 == null || (finderContact2 = (FinderContact) th1Var11.getCustom(0)) == null || (nickname2 = finderContact2.getNickname()) == null) {
                    nickname2 = "";
                }
                objArr[1] = b3Var.j(nickname2, 6);
                o44Var6.set(1, context.getString(R.string.efj, objArr));
                th1 th1Var12 = (th1) xa1Var.getCustom(13);
                if (th1Var12 == null || (finderContact = (FinderContact) th1Var12.getCustom(0)) == null || (headUrl = finderContact.getHeadUrl()) == null) {
                    headUrl = "";
                }
                o44Var6.set(9, headUrl);
                o44Var6.set(2, new b7(xa1Var).j());
                i16 = 4;
                o44Var6.set(4, Long.valueOf(xa1Var.getLong(12)));
                o44Var6.set(5, xa1Var.getString(2));
                i17 = 6;
                o44Var6.set(6, xa1Var.getString(14));
                th1 th1Var13 = (th1) xa1Var.getCustom(13);
                i19 = 5;
                o44Var6.set(8, Integer.valueOf((th1Var13 == null || (tf1Var = (tf1) th1Var13.getCustom(5)) == null) ? 0 : tf1Var.getInteger(2)));
                arrayList.add(o44Var6);
            }
            i18 = i19;
        }
        return arrayList;
    }
}
