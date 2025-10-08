package t32;

import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.util.Base64;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderAppPushRouteProxyUI;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.storage.md0;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import dz0.w6;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import oe2.z3;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.f5;
import pp2.t6;

/* loaded from: classes9.dex */
public final class r1 implements t6 {

    /* renamed from: b */
    public int f360503b;

    /* renamed from: d */
    public boolean f360505d;

    /* renamed from: i */
    public boolean f360510i;

    /* renamed from: j */
    public boolean f360511j;

    /* renamed from: a */
    public final oh5.g f360502a = oh5.h.a(new n1(this));

    /* renamed from: c */
    public final r4 f360504c = r4.M("FinderGlobalPushNewXmlConsumer");

    /* renamed from: e */
    public final ConcurrentLinkedQueue f360506e = new ConcurrentLinkedQueue();

    /* renamed from: f */
    public final q3 f360507f = new q3("FinderGlobalPushNewXmlConsumerHandler");

    /* renamed from: g */
    public final b1 f360508g = new b1(this);

    /* renamed from: h */
    public long f360509h = -1;

    public r1() {
        com.tencent.mm.app.x.INSTANCE.a(new w0(this));
        Context applicationContext = a3.f181960a.getApplicationContext();
        Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
        if (application != null) {
            application.registerActivityLifecycleCallbacks(new y0(this));
        }
    }

    public static final boolean a(r1 r1Var, long j16) {
        r1Var.getClass();
        return (j16 & nt0.w1.k()) != 0;
    }

    public static /* synthetic */ void i(r1 r1Var, ConcurrentHashMap concurrentHashMap, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            concurrentHashMap = r1Var.j();
        }
        r1Var.h(concurrentHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean b() {
        /*
            r6 = this;
            android.content.Context r0 = com.tencent.mm.sdk.platformtools.a3.f181960a
            r1 = 0
            boolean r0 = gp.b.l(r0, r1)
            int r2 = r6.f360503b
            r3 = 1
            if (r2 > 0) goto L11
            if (r0 == 0) goto Lf
            goto L11
        Lf:
            r2 = r1
            goto L12
        L11:
            r2 = r3
        L12:
            if (r2 == 0) goto L9e
            if (r0 != 0) goto L9e
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            boolean r0 = r0.b0()
            if (r0 == 0) goto L9e
            java.lang.Class<pp2.b8> r0 = pp2.b8.class
            bv4.m r0 = bv4.n0.c(r0)
            pp2.b8 r0 = (pp2.b8) r0
            java.lang.Class<dc5.g> r2 = dc5.g.class
            bv4.m r2 = bv4.n0.c(r2)
            dc5.g r2 = (dc5.g) r2
            vf2.k r2 = (vf2.k) r2
            java.util.Set r4 = r2.f381340i
            int r4 = r4.size()
            if (r4 <= 0) goto L3a
            r4 = r3
            goto L3b
        L3a:
            r4 = r1
        L3b:
            if (r4 != 0) goto L4d
            java.util.Set r2 = r2.f381339h
            int r2 = r2.size()
            if (r2 <= 0) goto L47
            r2 = r3
            goto L48
        L47:
            r2 = r1
        L48:
            if (r2 == 0) goto L4b
            goto L4d
        L4b:
            r2 = r1
            goto L4e
        L4d:
            r2 = r3
        L4e:
            com.tencent.mm.plugin.finder.service.l3 r0 = (com.tencent.mm.plugin.finder.service.l3) r0
            java.util.Set r4 = r0.f118685r
            int r4 = r4.size()
            if (r4 <= 0) goto L5a
            r4 = r3
            goto L5b
        L5a:
            r4 = r1
        L5b:
            boolean r5 = r0.f118674d
            if (r5 == 0) goto L67
            boolean r0 = r0.Ba()
            if (r0 == 0) goto L67
            r0 = r3
            goto L68
        L67:
            r0 = r1
        L68:
            if (r2 != 0) goto L6e
            if (r4 != 0) goto L6e
            if (r0 == 0) goto L6f
        L6e:
            r1 = r3
        L6f:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r5 = "[checkInFinder] isInNearby="
            r3.<init>(r5)
            r3.append(r2)
            java.lang.String r2 = ", isFinderForeground="
            r3.append(r2)
            r3.append(r4)
            java.lang.String r2 = ", isHomeFromFinderTask="
            r3.append(r2)
            r3.append(r0)
            java.lang.String r0 = ", finderSceneCount="
            r3.append(r0)
            int r0 = r6.f360503b
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            r2 = 0
            java.lang.String r3 = "Finder.GlobalPushNewXmlConsumer"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
            r2 = r1
        L9e:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: t32.r1.b():boolean");
    }

    public final void c(long j16, c1 source) {
        kotlin.jvm.internal.o.g(source, "source");
        boolean z16 = true;
        if (this.f360511j && source != c1.f360407h && source != c1.f360403d) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (this.f360509h == -1) {
                this.f360509h = jUptimeMillis;
            }
            long j17 = jUptimeMillis - this.f360509h;
            a20 a20Var = a20.f118939a;
            if (!(j17 > ((long) 2) * ((long) ((Number) ((o32.g) ((oh5.n) a20.f119199r5).getValue()).p()).intValue()))) {
                return;
            } else {
                this.f360511j = false;
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!gp.b.F(a3.f181960a, false) && !gp.b.H() && !this.f360510i && !this.f360505d) {
            z16 = false;
        }
        if (!z16) {
            q3 q3Var = this.f360507f;
            b1 b1Var = this.f360508g;
            q3Var.removeCallbacks(b1Var);
            b1Var.getClass();
            b1Var.f360400d = source;
            if (j16 > 0) {
                q3Var.postDelayed(b1Var, j16);
            } else {
                q3Var.post(b1Var);
            }
        }
        m2.j("Finder.GlobalPushNewXmlConsumer", "[checkPendTaskToRun] Cost=" + (System.currentTimeMillis() - jCurrentTimeMillis) + "ms source=" + source + " delayMs=" + j16 + " isCurrentSensitiveScene=" + z16 + '[' + this.f360510i + ']', null);
    }

    public final Intent d(String str, String str2, String str3, long j16, String str4, long j17, int i16, long j18, String str5, int i17, int i18) throws JSONException {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.addFlags(268435456);
        intent.putExtra("Finder.GlobalPushNewXmlConsumer", true);
        intent.putExtra("KEY_SESSION_ID", str);
        intent.putExtra("KEY_REPORT_EXT_INFO", str2);
        intent.putExtra("KEY_PUSH_CTRL_FLAG", j17);
        intent.putExtra("KEY_PUSH_DEMOTION_FLAG", j18);
        intent.putExtra("KEY_TASK_ID", str3);
        intent.putExtra("KEY_OBJECT_ID", j16);
        intent.putExtra("KEY_OBJECT_NONCE_ID", str4);
        intent.putExtra("KEY_PUSH_RETURN_TO", i16);
        intent.putExtra("KEY_UDF_KV", str5);
        intent.putExtra("KEY_JUMP_TYPE_CODE", i17);
        intent.putExtra("KEY_PUSH_LEVEL", i18);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("taskId", str3);
        intent.putExtra("key_extra_info", jSONObject.toString());
        intent.setClass(a3.f181960a, FinderAppPushRouteProxyUI.class);
        return intent;
    }

    public final Intent e(String str, String str2, String str3, long j16, String str4, String str5, int i16, long j17, long j18, int i17, String str6, int i18, int i19) throws JSONException {
        Intent intentD = d(str, str2, str3, j16, str4, j17, i17, j18, str6, i18, i19);
        intentD.putExtra("KEY_ROUTE_TYPE", 0);
        ((w6) ((f5) bv4.n0.c(f5.class))).Rb(29, 2, 20, intentD);
        intentD.putExtra("KEY_BY_PASS_INFO_TYPE", i16);
        intentD.putExtra("KEY_BY_PASS_INFO", str5);
        intentD.putExtra("KEY_OBJECT_ID", j16);
        intentD.putExtra("KEY_OBJECT_NONCE_ID", str4);
        intentD.putExtra("KEY_TARGET_TAB_TYPE", 4);
        intentD.putExtra("KEY_SOURCE_TYPE", 2);
        intentD.putExtra("KEY_FINDER_JUMP_HOT_TAB", true);
        intentD.putExtra("KEY_FINDER_IS_NEED_REFRESH_TAB", true);
        intentD.putExtra("FROM_SCENE_KEY", 5);
        return intentD;
    }

    public final void f(String str, Map map, int i16, boolean z16, String str2, String str3, String str4) throws JSONException, Resources.NotFoundException {
        FinderJumpInfo finderJumpInfo;
        Object obj = map.get(".sysmsg.content.object_id");
        String str5 = (String) obj;
        if (!(!(str5 == null || str5.length() == 0))) {
            obj = null;
        }
        String str6 = (String) obj;
        String str7 = str6 == null ? "" : str6;
        long jY = ah0.v.Y(str7);
        String str8 = (String) map.get(".sysmsg.content.nonce_id");
        String str9 = str8 == null ? "" : str8;
        String str10 = (String) map.get(".sysmsg.content.title");
        if (str10 == null) {
            str10 = "";
        }
        String str11 = (String) map.get(".sysmsg.content.body");
        String str12 = str11 == null ? "" : str11;
        String str13 = (String) map.get(".sysmsg.content.image_url");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = x8.D1((String) map.get(".sysmsg.content.jump_to"), 0);
        int iD1 = x8.D1((String) map.get(".sysmsg.content.fail_return_to"), 0);
        String str14 = (String) map.get(".sysmsg.content.bypass_info");
        String str15 = str14 == null ? "" : str14;
        int iD12 = x8.D1((String) map.get(".sysmsg.content.action_type"), 0);
        long jE1 = x8.E1((String) map.get(".sysmsg.content.demotion_flag"));
        long jE12 = x8.E1((String) map.get(".sysmsg.content.ctrl_flag"));
        int iD13 = x8.D1((String) map.get(".sysmsg.content.bypass_type"), 0);
        int iD14 = x8.D1((String) map.get(".sysmsg.content.auth_icon_type"), 0);
        int iD15 = x8.D1((String) map.get(".sysmsg.content.alert_display_time"), 0);
        int i17 = f0Var.f292775d != 2 ? 1 : 2;
        String str16 = (String) map.get(".sysmsg.content.jump_info");
        byte[] bArrDecode = Base64.decode(str16 != null ? str16 : "", 0);
        if (!(!(bArrDecode == null || bArrDecode.length == 0))) {
            bArrDecode = null;
        }
        if (bArrDecode != null) {
            if (f0Var.f292775d != 6) {
                f0Var.f292775d = 10000;
            }
            FinderJumpInfo finderJumpInfo2 = new FinderJumpInfo();
            finderJumpInfo2.parseFrom(bArrDecode);
            finderJumpInfo = finderJumpInfo2;
        } else {
            finderJumpInfo = null;
        }
        if (str10.length() == 0) {
            m2.e("Finder.GlobalPushNewXmlConsumer", "title is null.", null);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23669, str, "return", Long.valueOf(System.currentTimeMillis()), "12", Integer.valueOf(iD12), Integer.valueOf(f0Var.f292775d));
            return;
        }
        String string = a3.f181960a.getResources().getString(R.string.f8e);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        boolean z17 = (jE12 & 1) != 0;
        boolean z18 = (jE12 & 128) != 0;
        if (str13 == null || str13.length() == 0) {
            l(str9, str7, jY, f0Var.f292775d, str15, iD13, str, string, str10, str12, null, z17, z18, jE1, jE12, iD1, iD14, iD15, str2, i17, i16, z16, str3, str4, finderJumpInfo);
            return;
        }
        zk5.w wVarA = zk5.z.a(Integer.MAX_VALUE, null, null, 6, null);
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new z3(str13, f40.f119621e), p1Var.h(oe2.o1.f319035q));
        g1 g1Var = new g1(wVarA);
        cVarB.getClass();
        cVarB.f247285d = g1Var;
        cVarB.f247291j = new j1(wVarA);
        cVarB.f247290i = new k1(wVarA);
        cVarB.a();
        kotlinx.coroutines.l.f(null, new l1(wVarA, this, str9, str7, jY, f0Var, str15, iD13, str, string, str10, str12, z17, z18, jE1, jE12, iD1, iD14, iD15, str2, i17, i16, z16, str3, str4, finderJumpInfo, iD12, null), 1, null);
    }

    public final boolean g(String str) {
        NotificationManager notificationManager = (NotificationManager) a3.f181960a.getSystemService("notification");
        a1 a1Var = (a1) j().get(str);
        int i16 = a1Var != null ? a1Var.f360382a : 0;
        boolean z16 = a1Var != null ? a1Var.f360383b : false;
        m2.j("Finder.GlobalPushNewXmlConsumer", "[cancel] taskId=" + str + " notificationId=" + i16 + " isInnerPush=" + z16, null);
        if (z16) {
            ((as2.l1) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa()).l("notification-" + i16);
        } else if (notificationManager != null) {
            notificationManager.cancel(i16);
        }
        u();
        return j().remove(str) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00d7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(java.util.concurrent.ConcurrentHashMap r20) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t32.r1.h(java.util.concurrent.ConcurrentHashMap):void");
    }

    public final ConcurrentHashMap j() {
        return (ConcurrentHashMap) ((oh5.n) this.f360502a).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:302:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x01ce A[Catch: all -> 0x0e6b, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0e6b, blocks: (B:306:0x005c, B:309:0x0091, B:313:0x00ca, B:317:0x00d7, B:321:0x00e8, B:335:0x0113, B:339:0x0128, B:344:0x01a7, B:350:0x01c0, B:364:0x01f4, B:366:0x021a, B:379:0x0240, B:354:0x01ce), top: B:560:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:356:0x01d4 A[Catch: all -> 0x01ef, TRY_ENTER, TryCatch #6 {all -> 0x01ef, blocks: (B:341:0x012e, B:348:0x01b0, B:352:0x01c8, B:384:0x0251, B:398:0x02a0, B:404:0x02cd, B:356:0x01d4, B:358:0x01e7), top: B:564:0x012e }] */
    /* JADX WARN: Removed duplicated region for block: B:360:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:519:0x0d25  */
    /* JADX WARN: Removed duplicated region for block: B:520:0x0d28  */
    /* JADX WARN: Removed duplicated region for block: B:524:0x0d36 A[Catch: all -> 0x0e5f, TryCatch #12 {all -> 0x0e5f, blocks: (B:522:0x0d2c, B:524:0x0d36, B:525:0x0dca), top: B:575:0x0d2c }] */
    /* JADX WARN: Removed duplicated region for block: B:525:0x0dca A[Catch: all -> 0x0e5f, TRY_LEAVE, TryCatch #12 {all -> 0x0e5f, blocks: (B:522:0x0d2c, B:524:0x0d36, B:525:0x0dca), top: B:575:0x0d2c }] */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0e8a  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x012e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:573:0x0229 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:577:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.modelbase.q0 k(java.lang.String r56, java.util.Map r57, com.tencent.mm.modelbase.p0 r58, java.lang.String r59) {
        /*
            Method dump skipped, instructions count: 3766
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t32.r1.k(java.lang.String, java.util.Map, com.tencent.mm.modelbase.p0, java.lang.String):com.tencent.mm.modelbase.q0");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x03ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(java.lang.String r32, java.lang.String r33, long r34, int r36, java.lang.String r37, int r38, java.lang.String r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, android.graphics.Bitmap r43, boolean r44, boolean r45, long r46, long r48, int r50, int r51, int r52, java.lang.String r53, int r54, int r55, boolean r56, java.lang.String r57, java.lang.String r58, com.tencent.mm.protocal.protobuf.FinderJumpInfo r59) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: t32.r1.l(java.lang.String, java.lang.String, long, int, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.lang.String, android.graphics.Bitmap, boolean, boolean, long, long, int, int, int, java.lang.String, int, int, boolean, java.lang.String, java.lang.String, com.tencent.mm.protocal.protobuf.FinderJumpInfo):void");
    }

    public final void m(z0 z0Var) throws JSONException {
        this.f360506e.add(z0Var);
        Map map = z0Var.f360546b;
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            try {
                jSONObject.put((String) entry.getKey(), entry.getValue());
            } catch (Exception unused) {
            }
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String str = (String) z0Var.f360546b.get(".sysmsg.content.task_id");
        if (str == null) {
            str = "";
        }
        md0 md0Var = new md0();
        md0Var.field_localId = str;
        String str2 = z0Var.f360545a;
        md0Var.field_subType = str2 != null ? str2 : "";
        md0Var.field_valuesJSON = string;
        md0Var.field_pendingReason = z0Var.f360548d;
        md0Var.field_createTime = kc.c();
        md0Var.field_type = 1;
        m2.j("Finder.NewXmlDataLogic", "insertNewXmlData data: " + md0Var + ", success: " + ((w6) bv4.n0.c(w6.class)).ae().insert(md0Var), null);
    }

    public final boolean n() {
        return (nt0.w1.k() & 2305843009213693952L) == 0;
    }

    public final boolean o() {
        return (nt0.w1.k() & 34359738368L) != 0;
    }

    public final boolean p() {
        return (nt0.w1.k() & 9007199254740992L) != 0;
    }

    public final boolean q() {
        return (nt0.w1.k() & 70368744177664L) != 0;
    }

    public final boolean r() {
        return rg0.j1.u().d().o(y2.USERINFO_FINDER_APP_PUSH_SETTING_SHOW_BOOLEAN, false);
    }

    public final void s(Intent intent, int i16, String str, String str2, Bitmap bitmap, boolean z16, boolean z17, int i17, int i18, int i19, boolean z18) {
        yr2.c t1Var;
        if (i19 == 2) {
            t1Var = new s1("notification-" + i16, str, str2, bitmap, i17, i18 * 1000, z16, z17, intent);
        } else {
            t1Var = new t1("notification-" + i16, str, str2, bitmap, i17, i18 * 1000, z16, z17, intent);
        }
        if (!z18) {
            ((as2.l1) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa()).f(t1Var);
            ((as2.g) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa()).c();
            return;
        }
        as2.l1 l1Var = (as2.l1) ((d10.k) ((e10.s) bv4.n0.c(e10.s.class))).aa();
        l1Var.getClass();
        ((rd5.t0) rd5.t0.f344539d).B(new as2.h1(l1Var, t1Var));
    }

    public final z0 t(md0 md0Var) {
        HashMap linkedHashMap;
        String str = md0Var.field_subType;
        if (str.length() == 0) {
            str = null;
        }
        String field_valuesJSON = md0Var.field_valuesJSON;
        kotlin.jvm.internal.o.f(field_valuesJSON, "field_valuesJSON");
        if (field_valuesJSON.length() == 0) {
            linkedHashMap = new LinkedHashMap();
        } else {
            try {
                JSONObject jSONObject = new JSONObject(field_valuesJSON);
                linkedHashMap = new HashMap();
                Iterator<String> itKeys = jSONObject.keys();
                kotlin.jvm.internal.o.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    kotlin.jvm.internal.o.d(next);
                    linkedHashMap.put(next, jSONObject.get(next).toString());
                }
            } catch (Exception unused) {
                linkedHashMap = new LinkedHashMap();
            }
        }
        return new z0(str, linkedHashMap, null, md0Var.field_pendingReason);
    }

    public final void u() {
        StringBuilder sb6 = new StringBuilder();
        for (Map.Entry entry : j().entrySet()) {
            sb6.append((String) entry.getKey());
            sb6.append("=");
            sb6.append(((a1) entry.getValue()).f360382a);
            sb6.append("@");
            sb6.append(((a1) entry.getValue()).f360383b ? 1 : 0);
            sb6.append(";");
        }
        this.f360504c.putString("HITORY_NOTIFICATION_RECORD", sb6.toString());
        m2.j("Finder.GlobalPushNewXmlConsumer", "[updateHistoryNotificationListRecord] " + ((Object) sb6), null);
    }
}
