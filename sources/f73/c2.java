package f73;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.w2;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.l5;
import com.tencent.mm.vfs.r5;
import com.tencent.mm.vfs.r6;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import nt0.g9;
import pq3.p2;
import yt.q2;

/* loaded from: classes11.dex */
public class c2 extends de5.b {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f1 f226375e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d2 f226376f;

    public c2(d2 d2Var, f1 f1Var) {
        this.f226376f = d2Var;
        this.f226375e = f1Var;
    }

    @Override // de5.g
    public String getKey() {
        return "autoScanRemove";
    }

    @Override // java.lang.Runnable
    public void run() {
        c1 c1Var = null;
        this.f226376f.f226384a.f226418v = null;
        int iA = g9.a();
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerdel checkUnfinishedDeleteMsgTask ret[%s]", Integer.valueOf(iA));
        if (iA > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(418L, 8L, 1L, true);
        }
        g2 g2Var = this.f226376f.f226384a;
        f1 f1Var = this.f226375e;
        g2Var.getClass();
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv startScan", null);
        rg0.j1.i();
        if (rg0.j1.u().l()) {
            HashMap map = new HashMap();
            r5 r5Var = (r5) a3.f199467a.a();
            if (r5Var.f199851f == null) {
                r5Var.f199851f = Collections.unmodifiableList(r5Var.f199847b);
            }
            for (l5 l5Var : r5Var.f199851f) {
                String str = l5Var.f199753d;
                String str2 = l5Var.f199754e;
                LinkedList linkedList = (LinkedList) map.get(str2 + "/");
                if (linkedList == null) {
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(str);
                    map.put(str2 + "/", linkedList2);
                } else {
                    linkedList.add(str);
                }
            }
            String strD = vj0.b.D();
            r6 r6Var = new r6(strD);
            if (r6Var.m() && r6Var.w()) {
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv startScan root[%s] exist[%b], diretory[%b]", strD, Boolean.valueOf(r6Var.m()), Boolean.valueOf(r6Var.w()));
                HashMap map2 = new HashMap(73);
                rg0.j1.i();
                String strE = rg0.j1.u().e();
                if (!g2Var.sa(map, map2, "voice/", 1)) {
                    String str3 = strE + "voice/";
                    map2.put(str3.substring(0, str3.length() - 1), 1);
                }
                if (!g2Var.sa(map, map2, "voice2/", 2)) {
                    String str4 = strE + "voice2/";
                    map2.put(str4.substring(0, str4.length() - 1), 2);
                }
                if (!g2Var.sa(map, map2, "image/", 3)) {
                    String str5 = strE + "image/";
                    map2.put(str5.substring(0, str5.length() - 1), 3);
                }
                if (!g2Var.sa(map, map2, "image2/", 4)) {
                    String str6 = strE + "image2/";
                    map2.put(str6.substring(0, str6.length() - 1), 4);
                }
                if (!g2Var.sa(map, map2, "sfs/", 5)) {
                    String str7 = strE + "sfs/";
                    map2.put(str7.substring(0, str7.length() - 1), 5);
                }
                if (!g2Var.sa(map, map2, "avatar/", 6)) {
                    map2.put(wf1.x.a().substring(0, wf1.x.a().length() - 1), 6);
                }
                if (!g2Var.sa(map, map2, "emoji/", 7)) {
                    String str8 = strE + "emoji/";
                    map2.put(str8.substring(0, str8.length() - 1), 7);
                }
                if (!g2Var.sa(map, map2, "video/", 8)) {
                    String str9 = strE + "video/";
                    map2.put(str9.substring(0, str9.length() - 1), 8);
                }
                if (!g2Var.sa(map, map2, "package/", 9)) {
                    map2.put(gs1.a.a().substring(0, gs1.a.a().length() - 1), 9);
                }
                if (!g2Var.sa(map, map2, "mailapp/", 10)) {
                    String str10 = strE + "mailapp/";
                    map2.put(str10.substring(0, str10.length() - 1), 10);
                }
                if (!g2Var.sa(map, map2, "openapi/", 11)) {
                    map2.put(qd3.p.da().substring(0, qd3.p.da().length() - 1), 11);
                }
                if (!g2Var.sa(map, map2, "attachment/", 12)) {
                    String str11 = strE + "attachment/";
                    map2.put(str11.substring(0, str11.length() - 1), 12);
                }
                if (!g2Var.sa(map, map2, "brandicon/", 13)) {
                    ((xt.i) ((q2) bv4.n0.c(q2.class))).getClass();
                    String strAa = ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).aa();
                    ((xt.i) ((q2) bv4.n0.c(q2.class))).getClass();
                    map2.put(strAa.substring(0, ((bu0.b1) ((bu0.e2) bv4.n0.c(bu0.e2.class))).aa().length() - 1), 13);
                }
                if (!g2Var.sa(map, map2, "voiceremind/", 14)) {
                    String str12 = strE + "voiceremind/";
                    map2.put(str12.substring(0, str12.length() - 1), 14);
                }
                if (!g2Var.sa(map, map2, "recbiz/", 15)) {
                    map2.put(lh3.l.a().substring(0, lh3.l.a().length() - 1), 15);
                }
                map2.put(uv0.c.a().substring(0, uv0.c.a().length() - 1), 16);
                if (!g2Var.sa(map, map2, "favorite/", 17)) {
                    map2.put(w2.a().substring(0, w2.a().length() - 1), 17);
                }
                if (!g2Var.sa(map, map2, "draft/", 18)) {
                    String str13 = strE + "draft/";
                    map2.put(str13.substring(0, str13.length() - 1), 18);
                }
                if (!g2Var.sa(map, map2, "record/", 19)) {
                    String str14 = strE + "record/";
                    map2.put(str14.substring(0, str14.length() - 1), 19);
                }
                if (!g2Var.sa(map, map2, "sns/", 20)) {
                    map2.put(((p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).aa().substring(0, ((p2) ((cw3.a0) bv4.n0.c(cw3.a0.class))).aa().length() - 1), 20);
                }
                if (!g2Var.sa(map, map2, "wenote/", 21)) {
                    String str15 = strE + "wenote/";
                    map2.put(str15.substring(0, str15.length() - 1), 21);
                }
                if (!g2Var.sa(map, map2, "remark/", 22)) {
                    ((h80.p) ((i80.n) bv4.n0.c(i80.n.class))).getClass();
                    String strA = nk3.a.a();
                    ((h80.p) ((i80.n) bv4.n0.c(i80.n.class))).getClass();
                    map2.put(strA.substring(0, nk3.a.a().length() - 1), 22);
                }
                if (!g2Var.sa(map, map2, "xlog/", 23)) {
                    map2.put(vj0.b.h0(), 23);
                }
                if (!g2Var.sa(map, map2, "Download/", 24)) {
                    map2.put(vj0.b.t().substring(0, vj0.b.t().length() - 1), 24);
                }
                if (!g2Var.sa(map, map2, "Game/", 25)) {
                    map2.put(vj0.b.z().substring(0, vj0.b.z().length() - 1), 25);
                }
                map2.put(vj0.b.m().substring(0, vj0.b.m().length() - 1), 26);
                String str16 = strE + "avatar/";
                map2.put(str16.substring(0, str16.length() - 1), 27);
                if (!g2Var.sa(map, map2, "backupRecover/", 28)) {
                    String str17 = strE + "backupRecover/";
                    map2.put(str17.substring(0, str17.length() - 1), 28);
                }
                if (!g2Var.sa(map, map2, "bizimg/", 29)) {
                    String str18 = strE + "bizimg/";
                    map2.put(str18.substring(0, str18.length() - 1), 29);
                }
                String str19 = strE + "bizmsg/";
                map2.put(str19.substring(0, str19.length() - 1), 30);
                String str20 = strE + "boots/";
                map2.put(str20.substring(0, str20.length() - 1), 31);
                String str21 = strE + "dbback/";
                map2.put(str21.substring(0, str21.length() - 1), 32);
                String str22 = strE + "locallog/";
                map2.put(str22.substring(0, str22.length() - 1), 33);
                String str23 = strE + "logcat/";
                map2.put(str23.substring(0, str23.length() - 1), 34);
                if (!g2Var.sa(map, map2, "msgsynchronize/", 35)) {
                    String str24 = strE + "msgsynchronize/";
                    map2.put(str24.substring(0, str24.length() - 1), 35);
                }
                String str25 = strE + "music/";
                map2.put(str25.substring(0, str25.length() - 1), 36);
                if (!g2Var.sa(map, map2, "oneday/", 37)) {
                    map2.put(((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).aa().substring(0, ((p14.e) ((q14.f) bv4.n0.c(q14.f.class))).aa().length() - 1), 37);
                }
                if (!g2Var.sa(map, map2, "openim/", 38)) {
                    String str26 = strE + "openim/";
                    map2.put(str26.substring(0, str26.length() - 1), 38);
                }
                String str27 = strE + "story/";
                map2.put(str27.substring(0, str27.length() - 1), 39);
                map2.put(vj0.b.i().substring(0, vj0.b.i().length() - 1), 40);
                map2.put(vj0.b.j().substring(0, vj0.b.j().length() - 1), 41);
                String str28 = hx.e1.f265519a;
                map2.put(str28.substring(0, str28.length() - 1), 42);
                map2.put(vj0.b.k().substring(0, vj0.b.k().length() - 1), 43);
                map2.put(vj0.b.l().substring(0, vj0.b.l().length() - 1), 44);
                map2.put(vj0.b.n().substring(0, vj0.b.n().length() - 1), 45);
                if (!g2Var.sa(map, map2, "CDNTemp/", 46)) {
                    map2.put(vj0.b.o().substring(0, vj0.b.o().length() - 1), 46);
                }
                map2.put(vj0.b.p().substring(0, vj0.b.p().length() - 1), 47);
                map2.put(vj0.b.q().substring(0, vj0.b.q().length() - 1), 48);
                map2.put(vj0.b.s().substring(0, vj0.b.s().length() - 1), 49);
                map2.put(vj0.b.v().substring(0, vj0.b.v().length() - 1), 50);
                map2.put(vj0.b.w().substring(0, vj0.b.w().length() - 1), 51);
                map2.put(vj0.b.y().substring(0, vj0.b.y().length() - 1), 52);
                map2.put(vj0.b.A().substring(0, vj0.b.A().length() - 1), 53);
                map2.put(vj0.b.B().substring(0, vj0.b.B().length() - 1), 54);
                map2.put(vj0.b.C().substring(0, vj0.b.C().length() - 1), 55);
                map2.put(vj0.b.E().substring(0, vj0.b.E().length() - 1), 56);
                map2.put(vj0.b.F().substring(0, vj0.b.F().length() - 1), 57);
                map2.put(vj0.b.G().substring(0, vj0.b.G().length() - 1), 58);
                if (!g2Var.sa(map, map2, "sns_ad_landingpages/", 59)) {
                    map2.put(vj0.b.I().substring(0, vj0.b.I().length() - 1), 59);
                }
                map2.put(vj0.b.J().substring(0, vj0.b.J().length() - 1), 60);
                map2.put(vj0.b.M().substring(0, vj0.b.M().length() - 1), 61);
                if (!g2Var.sa(map, map2, "vproxy/", 62)) {
                    map2.put(vj0.b.N().substring(0, vj0.b.N().length() - 1), 62);
                }
                map2.put(vj0.b.O().substring(0, vj0.b.O().length() - 1), 63);
                map2.put(vj0.b.P().substring(0, vj0.b.P().length() - 1), 64);
                if (!g2Var.sa(map, map2, "wallet/", 65)) {
                    map2.put(vj0.b.Q().substring(0, vj0.b.Q().length() - 1), 65);
                }
                map2.put(vj0.b.g0().substring(0, vj0.b.g0().length() - 1), 66);
                map2.put(vj0.b.R().substring(0, vj0.b.R().length() - 1), 67);
                map2.put(vj0.b.S().substring(0, vj0.b.S().length() - 1), 68);
                map2.put(vj0.b.T().substring(0, vj0.b.T().length() - 1), 69);
                map2.put(vj0.b.U().substring(0, vj0.b.U().length() - 1), 70);
                map2.put(vj0.b.V().substring(0, vj0.b.V().length() - 1), 72);
                String str29 = strE + "scanner/";
                map2.put(str29.substring(0, str29.length() - 1), 73);
                map2.put(vj0.b.L().substring(0, vj0.b.L().length() - 1), 74);
                map2.put(vj0.b.a().substring(0, vj0.b.a().length() - 1), 75);
                map2.put(vj0.b.H().substring(0, vj0.b.H().length() - 1), 76);
                map2.put(vj0.b.K().substring(0, vj0.b.K().length() - 1), 77);
                map2.put(vj0.b.u().substring(0, vj0.b.u().length() - 1), 78);
                map2.put(vj0.b.W().substring(0, vj0.b.W().length() - 1), 79);
                map2.put(vj0.b.X().substring(0, vj0.b.X().length() - 1), 80);
                if (!g2Var.sa(map, map2, "favoffline/", 81)) {
                    map2.put(vj0.b.x().substring(0, vj0.b.x().length() - 1), 81);
                }
                if (!g2Var.sa(map, map2, "finder/", 82)) {
                    String str30 = strE + "finder/";
                    map2.put(str30.substring(0, str30.length() - 1), 82);
                }
                String str31 = strE + "shakemusic/";
                map2.put(str31.substring(0, str31.length() - 1), 83);
                String str32 = strE + "recordPlugin/";
                map2.put(str32.substring(0, str32.length() - 1), 84);
                String str33 = strE + "audio/";
                map2.put(str33.substring(0, str33.length() - 1), 85);
                c1Var = new c1(r6Var.o());
                ((rd5.t0) rd5.t0.f344539d).h(new e2(g2Var, map2, c1Var, r6Var, f1Var), "summerhv_scanFile");
            } else {
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv startScan failed as path not exists[%s]", strD);
                ((b2) f1Var).a(-1, null);
            }
        } else {
            m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv startScan failed as sdcard not available", null);
            ((b2) f1Var).a(-1, null);
        }
        g2Var.f226419w = c1Var;
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv auto scan started[%s]", this.f226376f.f226384a.f226419w);
    }
}
