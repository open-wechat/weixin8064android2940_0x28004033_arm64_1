package cv;

import android.content.res.Resources;
import android.database.Cursor;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.BizCreationCenterInfoUpdateEvent;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.p3;
import com.tencent.mm.storage.q3;
import cv.f0;
import kotlin.jvm.internal.o;
import nt0.kc;
import r53.i3;
import sb0.e3;

/* loaded from: classes12.dex */
public final class f0 {

    /* renamed from: a */
    public static final f0 f206210a = new f0();

    /* renamed from: b */
    public static final r4 f206211b;

    /* renamed from: c */
    public static oh5.l f206212c;

    /* renamed from: d */
    public static final IListener f206213d;

    static {
        r4 r4VarM = r4.M("brandService");
        kotlin.jvm.internal.o.f(r4VarM, "getSingleMMKV(...)");
        f206211b = r4VarM;
        f206212c = new oh5.l("", 0);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f206213d = new IListener<BizCreationCenterInfoUpdateEvent>(b0Var) { // from class: com.tencent.mm.feature.brandservice.flutter.BizFlutterDigestHelper$bizCreationCenterInfoUpdateEvent$1
            {
                this.__eventId = -694955796;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws Resources.NotFoundException {
                BizCreationCenterInfoUpdateEvent event = (BizCreationCenterInfoUpdateEvent) iEvent;
                o.g(event, "event");
                f0.f206210a.a();
                return false;
            }
        };
    }

    public final void a() throws Resources.NotFoundException {
        boolean z16;
        com.tencent.mm.storage.y0 y0Var;
        boolean z17;
        int iCurrentTimeMillis;
        Class cls;
        q3 q3Var;
        long j16;
        boolean z18;
        String str;
        long j17;
        long j18;
        String str2;
        String str3;
        q3 q3Var2;
        long j19;
        com.tencent.mm.pluginsdk.model.h hVar;
        com.tencent.wechat.mm.biz.v0 v0Var;
        int i16;
        String str4;
        String str5;
        p3 p3Var;
        int i17;
        com.tencent.mm.storage.y0 y0Var2;
        long j26;
        String str6;
        String str7;
        boolean z19;
        long jA0;
        String str8;
        int i18;
        int i19;
        int i26;
        String string;
        String str9;
        boolean z26;
        w0 w0Var = w0.f206343a;
        if (w0Var.j()) {
            a3 a3Var = a3.f206169a;
            com.tencent.wechat.mm.biz.c0 c0VarC = a3Var.c();
            com.tencent.wechat.mm.biz.v0 v0VarH = c0VarC != null ? c0VarC.h() : null;
            if (v0VarH == null) {
                return;
            }
            q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).ga();
            p3 p3VarP = q3VarGa.p("officialaccounts");
            if (p3VarP == null) {
                p3VarP = new p3("officialaccounts");
                z16 = true;
            } else {
                z16 = false;
            }
            Cursor cursorA = bu0.x2.Sa().f183627d.a("SELECT * FROM BizTimeLineSingleMsgInfo order by createTime DESC limit 1", null, 0);
            if (cursorA.moveToFirst()) {
                y0Var = new com.tencent.mm.storage.y0();
                y0Var.convertFrom(cursorA);
            } else {
                y0Var = null;
            }
            cursorA.close();
            com.tencent.wechat.mm.biz.c0 c0VarC2 = a3Var.c();
            if (c0VarC2 != null) {
                z17 = z16;
                iCurrentTimeMillis = c0VarC2.e();
            } else {
                z17 = z16;
                iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            }
            long j27 = iCurrentTimeMillis * 1000;
            long j28 = y0Var != null ? y0Var.field_createTime : 0L;
            boolean zG2 = p3VarP.g2(2048);
            p3VarP.h2(128);
            p3VarP.h2(256);
            p3VarP.h2(2048);
            if (wk5.i0.n("hidden_conv_parent", p3VarP.Z0(), true)) {
                p3VarP.W1(null);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizFlutterDigestHelper", "remove hidden_conv_parent, show box again!", null);
            }
            com.tencent.wechat.mm.biz.c0 c0VarC3 = a3Var.c();
            int iL = c0VarC3 != null ? c0VarC3.l() : 0;
            int iM1 = bu0.x2.Sa().m1();
            com.tencent.wechat.iam.biz.y yVar = gk1.h.f247862a;
            gk1.n nVar = gk1.n.f247871a;
            int i27 = nVar.a() ? gk1.h.f247864c : 0;
            if (nVar.a()) {
                cls = i3.class;
                q3Var = q3VarGa;
                j16 = gk1.h.f247863b * 1000;
            } else {
                cls = i3.class;
                q3Var = q3VarGa;
                j16 = 0;
            }
            ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            boolean zL = mh4.l2.l();
            if (zL) {
                i27 = 0;
            }
            int i28 = iM1 + i27;
            if (j16 <= j28 || zL) {
                z18 = false;
            } else {
                j28 = j16;
                z18 = true;
            }
            long j29 = j27 < j28 ? j28 : j27;
            if (i28 > 0) {
                if (zG2) {
                    str4 = "";
                    v0Var = v0VarH;
                    i16 = iM1;
                    if (j28 <= xi1.j.f424004a.b().p("biz_digest_notify_updated_time", 0L)) {
                        p3VarP.f2(2048);
                    }
                } else {
                    v0Var = v0VarH;
                    i16 = iM1;
                    str4 = "";
                }
                p3VarP.h2(16);
                p3VarP.b2(i28);
                if (j28 > j27) {
                    str5 = "biz_digest_notify_updated_time";
                    p3Var = p3VarP;
                    i17 = i28;
                    y0Var2 = y0Var;
                    j26 = j28;
                    str6 = "MicroMsg.BizFlutterDigestHelper";
                    str7 = "getString(...)";
                } else if (y0Var != null) {
                    com.tencent.mm.storage.j0 j0Var = com.tencent.mm.storage.j0.f183492a;
                    j17 = j27;
                    long j36 = y0Var.field_msgId;
                    str5 = "biz_digest_notify_updated_time";
                    if (com.tencent.mm.storage.j0.A == -1) {
                        j26 = j28;
                        str9 = "MicroMsg.BizFlutterDigestHelper";
                        com.tencent.mm.storage.j0.A = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_notify_msg_priority_show_switch, 0);
                    } else {
                        j26 = j28;
                        str9 = "MicroMsg.BizFlutterDigestHelper";
                    }
                    if (com.tencent.mm.storage.j0.A == 0) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizMainCellExposeHelper", "isNotifyMsgShowFirst  mBizNotifyMsgPriorityShowSwitch == 0", null);
                        str7 = "getString(...)";
                        p3Var = p3VarP;
                        i17 = i28;
                        y0Var2 = y0Var;
                        str6 = str9;
                        z26 = false;
                    } else {
                        String strValueOf = String.valueOf(j36);
                        bu0.k kVar = bu0.k.f17874g;
                        str7 = "getString(...)";
                        i17 = i28;
                        y0Var2 = y0Var;
                        long jQ = kVar.q(j0Var.d(strValueOf), 0L) / 1000;
                        int iO = kVar.o(j0Var.c(strValueOf), 0);
                        if (com.tencent.mm.storage.j0.f183515x == -1) {
                            str6 = str9;
                            com.tencent.mm.storage.j0.f183515x = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_notify_msg_priority_show_exposure_count, 0);
                        } else {
                            str6 = str9;
                        }
                        if (com.tencent.mm.storage.j0.f183516y == -1) {
                            p3Var = p3VarP;
                            com.tencent.mm.storage.j0.f183516y = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_biz_notify_msg_priority_show_exposure_time, 0L);
                        } else {
                            p3Var = p3VarP;
                        }
                        if (com.tencent.mm.storage.j0.f183517z == -1) {
                            com.tencent.mm.storage.j0.f183517z = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_notify_msg_priority_show_within_unread_count, 0);
                        }
                        if (com.tencent.mm.storage.i1.f183471a == 0) {
                            com.tencent.mm.storage.i1.f183471a = com.tencent.mm.sdk.platformtools.a3.d().getLong("biz_time_line_last_notify_msg_id", -1L);
                        }
                        long j37 = com.tencent.mm.storage.i1.f183471a;
                        boolean z27 = iO <= com.tencent.mm.storage.j0.f183515x && jQ <= com.tencent.mm.storage.j0.f183516y && iL <= com.tencent.mm.storage.j0.f183517z && j36 != j37;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizMainCellExposeHelper", "isNotifyMsgShowFirst totalExposeTime:" + jQ + "   " + com.tencent.mm.storage.j0.f183516y + "   totalExposeCount:" + iO + "  " + com.tencent.mm.storage.j0.f183515x + "   unReadCount:" + iL + "   " + com.tencent.mm.storage.j0.f183517z + "   msgIdKey:" + strValueOf + "  lastClickedNotifyMsgId:" + j37 + "  result:" + z27, null);
                        z26 = z27;
                    }
                    if (!z26) {
                        p3VarP = p3Var;
                        v0VarH = v0Var;
                        str = str5;
                        q3Var2 = q3Var;
                        j19 = j29;
                        str3 = str4;
                        j18 = j26;
                        str2 = str6;
                    }
                } else {
                    j17 = j27;
                    str = "biz_digest_notify_updated_time";
                    str2 = "MicroMsg.BizFlutterDigestHelper";
                    v0VarH = v0Var;
                    q3Var2 = q3Var;
                    j19 = j29;
                    str3 = str4;
                    j18 = j28;
                }
                if (z18) {
                    p3 p3Var2 = p3Var;
                    boolean z28 = i16 > 0;
                    p3Var2.f2(64);
                    p3Var2.u1(Math.max(Math.min(kc.c(), p3Var2.F0()), j29));
                    if (!z28) {
                        b(p3Var2, v0Var);
                    }
                    if (z17) {
                        q3Var.I(p3Var2);
                    } else {
                        q3Var.a0(p3Var2, p3Var2.l1(), true, true);
                    }
                } else {
                    p3 p3Var3 = p3Var;
                    com.tencent.wechat.mm.biz.v0 v0Var2 = v0Var;
                    q3 q3Var3 = q3Var;
                    kotlin.jvm.internal.o.d(y0Var2);
                    com.tencent.mm.storage.y0 y0Var3 = y0Var2;
                    boolean z29 = i16 > 0;
                    long j38 = y0Var3.field_msgId;
                    if (com.tencent.mm.storage.i1.f183471a == 0) {
                        com.tencent.mm.storage.i1.f183471a = com.tencent.mm.sdk.platformtools.a3.d().getLong("biz_time_line_last_notify_msg_id", -1L);
                    }
                    if (j38 == com.tencent.mm.storage.i1.f183471a) {
                        p3Var3.h2(64);
                    } else {
                        p3Var3.f2(64);
                    }
                    i8 i8Var = new i8();
                    i8Var.g1(y0Var3.field_content);
                    i8Var.G1(y0Var3.field_talker);
                    i8Var.C1(y0Var3.field_status);
                    i8Var.h1(y0Var3.field_createTime);
                    i8Var.setMsgId(y0Var3.field_msgId);
                    i8Var.setType(y0Var3.field_type);
                    i8Var.r3(y0Var3.f250247J);
                    i8Var.m1(y0Var3.field_imgPath);
                    long jMin = Math.min(kc.c(), p3Var3.F0());
                    if (z29) {
                        p3Var3.n2(i8Var);
                        String strV0 = i8Var.V0();
                        p3Var3.t1(strV0 + ':' + i8Var.j());
                        p3Var3.V1(String.valueOf(i8Var.getType()));
                        if (q3Var3.w() != null) {
                            PString pString = new PString();
                            PString pString2 = new PString();
                            PInt pInt = new PInt();
                            i8Var.G1("officialaccounts");
                            i8Var.g1(p3Var3.j());
                            if (y0Var3.K0() || y0Var3.G0() || y0Var3.F0()) {
                                String strD = com.tencent.mm.storage.d2.d(y0Var3);
                                if (!x8.K0(strD)) {
                                    pString.value = strD;
                                    pString2.value = strV0;
                                }
                            } else {
                                ql.a0.d(i8Var, pString, pString2, pInt, true);
                            }
                            if (y0Var3.I0()) {
                                com.tencent.mm.storage.l0 l0Var = y0Var3.I1;
                                if (l0Var != null) {
                                    str8 = l0Var.f183590c;
                                } else {
                                    com.tencent.mm.storage.l0 l0VarA = xi1.o.f424010a.a(y0Var3.field_content);
                                    y0Var3.I1 = l0VarA;
                                    str8 = l0VarA.f183590c;
                                }
                                pString.value = str8;
                            }
                            p3Var3.v1(pString.value);
                            p3Var3.y1(pString2.value);
                            p3Var3.L1(pInt.value);
                        }
                    } else {
                        b(p3Var3, v0Var2);
                    }
                    p3Var3.u1(Math.max(jMin, j29));
                    if (z17) {
                        jA0 = q3Var3.I(p3Var3);
                        z19 = true;
                    } else {
                        z19 = true;
                        jA0 = q3Var3.a0(p3Var3, p3Var3.l1(), true, true);
                    }
                    r4 r4VarM = r4.M("brandService");
                    kotlin.jvm.internal.o.f(r4VarM, "getSingleMMKV(...)");
                    com.tencent.mm.storage.j0 j0Var2 = com.tencent.mm.storage.j0.f183492a;
                    long j39 = y0Var3.field_msgId;
                    com.tencent.mm.storage.j0.f183509r = j39;
                    com.tencent.mm.storage.j0.f183511t = z19;
                    r4VarM.y("BizLastMsgId", j39);
                    com.tencent.mm.sdk.platformtools.m2.j(str6, "doUpdateNotifyMsgDigest ret %d, shouldOfInsert %b, time %d, unread %d, msgId %d, talker:%s", Long.valueOf(jA0), Boolean.valueOf(z17), Long.valueOf(p3Var3.F0()), Integer.valueOf(p3Var3.g1()), Long.valueOf(y0Var3.field_msgId), y0Var3.field_talker);
                }
                if (i27 <= 0 || i16 <= 0) {
                    i18 = i17;
                    i19 = 1000;
                    i26 = i27 > 0 ? 2 : 1;
                } else {
                    i26 = 3;
                    i18 = i17;
                    i19 = 1000;
                }
                if (i18 >= i19) {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nyt);
                    kotlin.jvm.internal.o.f(string, str7);
                } else {
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.n55, Integer.valueOf(i18), str4);
                    kotlin.jvm.internal.o.f(string, str7);
                }
                f206212c = new oh5.l(string, Integer.valueOf(i26));
                xi1.j.f424004a.b().y(str5, j26);
                return;
            }
            str = "biz_digest_notify_updated_time";
            j17 = j27;
            j18 = j28;
            str2 = "MicroMsg.BizFlutterDigestHelper";
            str3 = "";
            q3Var2 = q3Var;
            j19 = j29;
            p3VarP.f2(16);
            p3VarP.b2(iL);
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.n54, Integer.valueOf(iL), str3);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            f206212c = new oh5.l(string2, 4);
            xi1.j jVar = xi1.j.f424004a;
            jVar.b().y(str, j18);
            if (v0VarH.f203561d == 0) {
                com.tencent.mm.sdk.platformtools.m2.s(str2, "doUpdateBizMainCell timeLineInfo is null, msgViewType: " + v0VarH.f203567m, null);
                p3VarP.i2();
                if (!z17) {
                    q3Var2.Y(p3VarP, p3VarP.l1());
                }
                com.tencent.mm.storage.j0.f183509r = -1L;
                return;
            }
            d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(cls))).fa().n(v0VarH.f203563f, true);
            if (d3VarN != null && d3VarN.z2()) {
                p3VarP.f2(32);
            } else {
                p3VarP.h2(32);
            }
            long jC = kc.c();
            long jF0 = p3VarP.F0();
            if (jC > jF0) {
                jC = jF0;
            }
            if (jC >= j19) {
                j19 = jC;
            }
            p3VarP.u1(j19);
            p3VarP.V1(xi1.n.f(v0VarH) ? "285212721" : xi1.n.d(v0VarH) ? "637534257" : (xi1.n.e(v0VarH) || xi1.n.g(v0VarH)) ? "620757041" : str3);
            r4 r4VarB = jVar.b();
            r4VarB.remove(jVar.a());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizDigestUtil", "clearFusionDigest ret: " + r4VarB, null);
            long j46 = j18;
            if (w0Var.i().i("biz_time_line_finder_display_breathing_light", false) && v0VarH.K) {
                long jMax = Math.max(j17, j46);
                com.tencent.wechat.mm.biz.q0 q0Var = com.tencent.mm.pluginsdk.model.z.f179187f;
                com.tencent.wechat.mm.biz.p0 p0Var = q0Var != null ? q0Var.f203417f : null;
                if (p0Var != null) {
                    int iOrdinal = p0Var.ordinal();
                    hVar = iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? new com.tencent.mm.pluginsdk.model.h(false, false) : new com.tencent.mm.pluginsdk.model.h(true, true) : new com.tencent.mm.pluginsdk.model.h(true, false) : new com.tencent.mm.pluginsdk.model.h(false, false);
                } else {
                    com.tencent.mm.pluginsdk.model.z zVar = com.tencent.mm.pluginsdk.model.z.f179182a;
                    if (((Boolean) ((oh5.n) com.tencent.mm.pluginsdk.model.z.f179190i).getValue()).booleanValue() && zVar.g().p("KeyMainRedDotTime", 0L) >= jMax) {
                        String strT = zVar.g().t("KeyMainCellRedDotUserName", str3);
                        String strE = zVar.e(strT);
                        String strS = strT == null ? str3 : com.tencent.mm.pluginsdk.model.z.f179184c.s("click-exportId-".concat(strT), str3);
                        if (strE == null || wk5.n0.K(strE)) {
                            hVar = new com.tencent.mm.pluginsdk.model.h(false, false);
                        } else if (x8.D0(strE, strS)) {
                            String str10 = com.tencent.mm.sdk.platformtools.z.f182616a;
                            hVar = new com.tencent.mm.pluginsdk.model.h(true, false);
                        } else {
                            hVar = new com.tencent.mm.pluginsdk.model.h(true, true);
                        }
                    } else {
                        hVar = new com.tencent.mm.pluginsdk.model.h(false, false);
                    }
                }
            } else {
                hVar = new com.tencent.mm.pluginsdk.model.h(false, false);
            }
            if (hVar.f179036a) {
                com.tencent.wechat.mm.biz.q0 q0Var2 = com.tencent.mm.pluginsdk.model.z.f179187f;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "update finder live red dot, nickname: " + (q0Var2 != null ? q0Var2.f203415d : null), null);
                p3VarP.f2(128);
                if (hVar.f179037b) {
                    p3VarP.f2(256);
                }
            }
            b(p3VarP, v0VarH);
            long jI = z17 ? q3Var2.I(p3VarP) : q3Var2.a0(p3VarP, p3VarP.l1(), true, true);
            if (f206211b != null) {
                com.tencent.mm.storage.j0 j0Var3 = com.tencent.mm.storage.j0.f183492a;
                com.tencent.mm.storage.j0.f183509r = v0VarH.f203561d;
                com.tencent.mm.storage.j0.f183511t = false;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str2, "doUpdateBizMainCell ret " + jI + ", shouldOfInsert " + z17 + ", time " + p3VarP.F0() + ", unreadCount " + p3VarP.g1() + ", msgId " + v0VarH.f203561d + ", userName:" + v0VarH.f203563f + ", msgViewType: " + v0VarH.f203567m + ", type: " + p3VarP.Y0() + ",parentRef:" + p3VarP.Z0(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x01e4  */
    /* JADX WARN: Type inference failed for: r1v101 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v36 */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v53 */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v85 */
    /* JADX WARN: Type inference failed for: r1v86 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(com.tencent.mm.storage.p3 r10, com.tencent.wechat.mm.biz.v0 r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 583
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cv.f0.b(com.tencent.mm.storage.p3, com.tencent.wechat.mm.biz.v0):void");
    }
}
