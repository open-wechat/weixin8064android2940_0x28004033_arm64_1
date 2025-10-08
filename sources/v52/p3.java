package v52;

import android.content.Context;
import android.content.Intent;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dz0.pa;
import dz0.w6;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import org.json.JSONObject;
import pp2.y6;
import wq4.wg0;
import wq4.zg0;
import x52.nl;

/* loaded from: classes2.dex */
public final class p3 implements c5 {

    /* renamed from: a */
    public static final p3 f378610a = new p3();

    /* renamed from: b */
    public static final ConcurrentHashMap f378611b = new ConcurrentHashMap();

    public void a(Context context, String str, String str2, int i16) {
        if (context != null) {
            if (str == null || str.length() == 0) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("KEY_USERNAME", str);
            intent.putExtra("KEY_NICKNAME", str2);
            intent.putExtra("KEY_COMMENT_SCENE", i16);
            ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Rb(14, 2, i16, intent);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).Ze(context, intent);
        }
    }

    public Intent b(Intent intent, String str, int i16) {
        if (intent == null) {
            intent = new Intent();
        }
        intent.putExtra("KEY_PAGE_TYPE", str);
        intent.putExtra("KEY_PAGE_SUB_TYPE", i16);
        return intent;
    }

    public void c(String str, String str2, b5 b5Var, b5 b5Var2) {
        Boolean boolValueOf;
        if (str == null || str2 == null) {
            if (b5Var2 != null) {
                b5Var2.a(-1000);
                return;
            }
            return;
        }
        j1 j1Var = (j1) ((y6) bv4.n0.c(y6.class));
        j1Var.getClass();
        i1 i1Var = (i1) j1Var.f378517e.get(new h1(str, str2));
        if (i1Var == null || kc.e() - i1Var.f378505b >= j1Var.f378516d) {
            boolValueOf = null;
        } else {
            boolValueOf = Boolean.valueOf(i1Var.f378504a.getInteger(1) == 0);
        }
        if (boolValueOf == null) {
            new g32.l(str, str2, null).j().K(new j3(str, str2, b5Var, b5Var2));
        } else if (b5Var != null) {
            b5Var.a(boolValueOf);
        }
    }

    public void d(Context context, String str, long j16, String str2, String str3, Map map, b5 b5Var, b5 b5Var2) {
        if (str2 == null) {
            if (b5Var2 != null) {
                b5Var2.a(-1000);
                return;
            }
            return;
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        if ((map != null && map.containsKey("is_from_ad")) && kotlin.jvm.internal.o.b(map.get("is_from_ad"), Boolean.TRUE)) {
            c0Var.f292771d = true;
        }
        if (h(j16)) {
            if (c0Var.f292771d) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1837L, 1L, 1L);
            }
            new g32.w3(0L, str3, 65, 2, "", true, null, null, 0L, null, false, false, str2 == null ? "" : str2, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67063744, null).j().K(new k3(j16, c0Var, str, "", b5Var, b5Var2));
        } else if (b5Var != null) {
            b5Var.a(null);
        }
    }

    public boolean e() {
        if (((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Oe()) {
            return false;
        }
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.f420533q2).getValue()).p()).intValue() == 1;
    }

    public boolean f() {
        return g12.g.f235098a.b();
    }

    public boolean g() {
        nl nlVar = nl.f420402a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) nl.f420460h1).getValue()).p()).intValue() == 1;
        boolean z17 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderNearbyLiveSwitch", 1) == 1;
        boolean zXg = ((w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();
        boolean z18 = ((Number) ((o32.g) ((oh5.n) nl.f420436e1).getValue()).p()).intValue() == 1;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderUtilApi", "isEnableNearbyLiveFriends isValidUser:" + z17 + " hasFinder:" + zXg + " isEnableNearbyLiveFriends:" + z18, null);
        return z16 || (z17 && zXg && z18);
    }

    public final boolean h(long j16) {
        ConcurrentHashMap concurrentHashMap = f378611b;
        if (!concurrentHashMap.containsKey(Long.valueOf(j16))) {
            return true;
        }
        oh5.l lVar = (oh5.l) concurrentHashMap.get(Long.valueOf(j16));
        long jLongValue = lVar != null ? ((Number) lVar.f319907d).longValue() : 0L;
        nl nlVar = nl.f420402a;
        return System.currentTimeMillis() - jLongValue > ((long) (nl.E2 * 1000));
    }

    public void i(int i16, Intent intent, String feedExportId, long j16, String str, String str2, String reportExtraInfo) {
        kotlin.jvm.internal.o.g(feedExportId, "feedExportId");
        kotlin.jvm.internal.o.g(reportExtraInfo, "reportExtraInfo");
        Intent intent2 = intent == null ? new Intent() : intent;
        intent2.putExtra("KEY_PARAMS_DO_ACTION", i16);
        zb5.e0 e0Var = (zb5.e0) bv4.n0.c(zb5.e0.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        wg0 wg0Var = new wg0();
        wg0Var.set(0, feedExportId);
        wg0Var.set(1, "");
        wg0Var.set(2, Long.valueOf(j16));
        zg0 zg0Var = new zg0();
        zg0Var.set(0, str2 == null ? "" : str2);
        zg0Var.set(1, "");
        zg0Var.set(2, Boolean.FALSE);
        zg0Var.set(3, -1);
        zg0Var.set(4, -1);
        zg0Var.set(5, -1);
        m3 m3Var = new m3(j16, str, reportExtraInfo, str2);
        f1 f1Var = (f1) e0Var;
        f1Var.getClass();
        String string = wg0Var.getString(0);
        if (string == null || string.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.j(f1Var.f378465d, "enterLiveD encryptedObjectId invalid", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDataTransferUtil", "EncryptedLiveFeedInfo.logInfo enterLiveD, encryptedObjectId: " + wg0Var.getString(0) + ", nonceId: " + wg0Var.getString(1) + ", liveId: " + ah0.v.t(wg0Var.getLong(2)) + ", ", null);
        md2.g gVar = md2.g.f304041a;
        gVar.d(zg0Var);
        gVar.e(zg0Var, "enterLiveD");
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        String string2 = wg0Var.getString(1);
        pa.c3(paVar, 0L, string2 == null ? "" : string2, 65, 2, "", true, null, null, 0L, null, false, false, string, null, 0, null, 53184, null).j().K(new d1(m3Var, f1Var, context, intent2, zg0Var));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(66:244|(1:249)(1:248)|(1:254)(1:253)|255|(1:260)(1:259)|(1:262)|263|(36:265|(1:267)|(4:271|(1:273)(1:274)|(1:276)(1:277)|278)|(1:280)(1:281)|282|(1:284)(1:285)|(1:287)(1:288)|(1:290)(1:291)|292|(1:294)(1:295)|(1:297)|298|462|299|(2:301|302)(1:303)|466|304|(1:306)(1:307)|(1:309)|310|317|(1:323)(1:322)|(2:464|325)|(1:330)|331|(1:333)(1:334)|335|(1:337)(1:338)|(1:340)(1:341)|342|(1:344)(1:345)|(1:347)(2:348|(1:350))|351|(1:357)(1:356)|(1:359)|(23:367|(1:369)|(1:371)|372|(2:374|(1:376)(18:377|(1:381)(1:382)|383|(1:388)(1:387)|389|(1:391)(1:(1:393))|394|(1:396)|(1:402)|403|(1:408)(1:407)|409|(1:411)(1:412)|(5:(1:419)(1:418)|420|(3:422|(1:424)|425)(1:426)|427|(3:(3:430|(1:432)|(1:436)(5:437|(1:439)|440|(1:443)|444))(1:433)|434|(0)(0))(3:445|(1:447)(1:448)|449))(1:450)|(1:455)(1:454)|(1:459)|460|461))(1:378)|379|(0)(0)|383|(2:385|388)(0)|389|(0)(0)|394|(0)|(3:398|400|402)|403|(2:405|408)(0)|409|(0)(0)|(0)(0)|(2:452|455)(0)|(2:457|459)|460|461)(4:362|(1:364)(1:365)|366|469))(1:268)|269|(0)|(0)(0)|282|(0)(0)|(0)(0)|(0)(0)|292|(0)(0)|(0)|298|462|299|(0)(0)|466|304|(0)(0)|(0)|310|317|(2:319|323)(0)|(0)|(0)|331|(0)(0)|335|(0)(0)|(0)(0)|342|(0)(0)|(0)(0)|351|(2:353|357)(0)|(0)|(0)|367|(0)|(0)|372|(0)(0)|379|(0)(0)|383|(0)(0)|389|(0)(0)|394|(0)|(0)|403|(0)(0)|409|(0)(0)|(0)(0)|(0)(0)|(0)|460|461) */
    /* JADX WARN: Code restructure failed: missing block: B:312:0x012f, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:314:0x0131, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:315:0x0132, code lost:
    
        r22 = "key_extra_info";
        r48 = r12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:316:0x0136, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderUtilApi", r0, "parse snsUxInfo failed", new java.lang.Object[0]);
     */
    /* JADX WARN: Removed duplicated region for block: B:271:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x00ec A[Catch: all -> 0x0131, TRY_LEAVE, TryCatch #0 {all -> 0x0131, blocks: (B:299:0x00e8, B:301:0x00ec), top: B:462:0x00e8 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0102 A[Catch: all -> 0x012f, TryCatch #2 {all -> 0x012f, blocks: (B:304:0x00fe, B:306:0x0102, B:310:0x010a), top: B:466:0x00fe }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:348:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0214 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:369:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x030b  */
    /* JADX WARN: Removed duplicated region for block: B:391:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:408:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:436:0x03b4  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x049e  */
    /* JADX WARN: Removed duplicated region for block: B:452:0x04a2  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x04aa  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0150 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j(com.tencent.mm.protocal.protobuf.FinderObject r52, java.lang.String r53, java.lang.String r54, v52.b5 r55, java.lang.String r56, long r57, v52.b5 r59, java.lang.String r60, java.lang.String r61, wq4.dw1 r62, long r63, android.content.Intent r65, java.util.Map r66, java.lang.String r67) {
        /*
            Method dump skipped, instructions count: 1209
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: v52.p3.j(com.tencent.mm.protocal.protobuf.FinderObject, java.lang.String, java.lang.String, v52.b5, java.lang.String, long, v52.b5, java.lang.String, java.lang.String, wq4.dw1, long, android.content.Intent, java.util.Map, java.lang.String):void");
    }

    public String l(String str, int i16, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            jSONObject.put("commentscene", str);
        }
        if (str4 == null || str4.length() == 0) {
            JSONObject jSONObject2 = new JSONObject();
            if (i16 >= 0) {
                jSONObject2.put("source_type", i16);
            }
            if (str2 != null) {
                jSONObject2.put("ref_page_type", str2);
            }
            if (str3 != null) {
                jSONObject2.put("page_type", str3);
            }
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, jSONObject2);
        } else {
            jSONObject.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str4);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
