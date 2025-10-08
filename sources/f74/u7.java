package f74;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.ting.TingFlutterActivity;
import com.tencent.unit_rc.BaseObjectDef;
import gf5.fz;
import gf5.jx;
import gf5.kb0;
import gf5.mb0;
import gf5.nb0;
import gf5.qu;
import gf5.vc0;
import gf5.wu;
import gf5.xu;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.coroutines.Continuation;
import urgen.ur_0025.UR_68E4;
import urgen.ur_0025.UR_B9B9;
import urgen.ur_0025.UR_D52B;
import urgen.ur_0025.UR_DAAF;
import urgen.ur_2BA9.UR_5769;
import urgen.ur_C563.UR_9607;
import vj.d9;
import vj.h9;
import vj.i9;
import vj.k9;
import vj.la;
import vj.q8;
import vj.u8;
import vj.v8;
import vj.z9;

/* loaded from: classes9.dex */
public final class u7 implements h9, kotlinx.coroutines.x0 {

    /* renamed from: s */
    public static final f6 f227023s = new f6(null);

    /* renamed from: t */
    public static final FlutterPageStyle f227024t = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 3581, null);

    /* renamed from: u */
    public static p74.a f227025u;

    /* renamed from: v */
    public static final oh5.g f227026v;

    /* renamed from: w */
    public static di5.a f227027w;

    /* renamed from: x */
    public static long f227028x;

    /* renamed from: y */
    public static final Class f227029y;

    /* renamed from: d */
    public final th5.l f227030d;

    /* renamed from: e */
    public String f227031e;

    /* renamed from: f */
    public vc0 f227032f;

    /* renamed from: g */
    public bd0.p1 f227033g;

    /* renamed from: h */
    public final String f227034h;

    /* renamed from: i */
    public Boolean f227035i;

    /* renamed from: m */
    public Boolean f227036m;

    /* renamed from: n */
    public long f227037n;

    /* renamed from: o */
    public final oh5.g f227038o;

    /* renamed from: p */
    public final oh5.g f227039p;

    /* renamed from: q */
    public final oh5.g f227040q;

    /* renamed from: r */
    public final oh5.g f227041r;

    static {
        oh5.h.a(e6.f226665d);
        f227026v = oh5.h.a(d6.f226655d);
        f227029y = TingFlutterActivity.class;
    }

    public u7() {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f227030d = kotlinx.coroutines.internal.b0.f293133a.plus(kotlinx.coroutines.r3.a(null, 1, null));
        this.f227031e = "";
        this.f227032f = vc0.TingScene_UnDefined;
        this.f227034h = "TingRouter";
        this.f227038o = oh5.h.a(j7.f226777d);
        this.f227039p = oh5.h.a(i6.f226755d);
        oh5.h.a(k6.f226794d);
        this.f227040q = oh5.h.a(q7.f226932d);
        this.f227041r = oh5.h.a(new y6(this));
        if (t4.f226982e) {
            return;
        }
        t4.f226982e = true;
        int i16 = b94.i0.f13465d;
        UR_68E4.UR_2E66(t4.f226981d);
    }

    public static /* synthetic */ Object J(u7 u7Var, bd0.p1 p1Var, String str, Map map, boolean z16, Continuation continuation, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            map = null;
        }
        Map map2 = map;
        if ((i16 & 4) != 0) {
            z16 = true;
        }
        return u7Var.I(p1Var, str, map2, z16, continuation);
    }

    public static Object O(u7 u7Var, bd0.p1 p1Var, Context context, boolean z16, Long l16, Boolean bool, boolean z17, Bundle bundle, Continuation continuation, int i16, Object obj) {
        boolean z18 = (i16 & 2) != 0 ? false : z16;
        Long l17 = (i16 & 4) != 0 ? null : l16;
        Boolean bool2 = (i16 & 8) != 0 ? null : bool;
        boolean z19 = (i16 & 16) != 0 ? false : z17;
        Bundle bundle2 = (i16 & 32) != 0 ? null : bundle;
        u7Var.getClass();
        if (bundle2 != null) {
            StringBuilder sb6 = new StringBuilder("showTingStyle extras, count: ");
            sb6.append(bundle2.size());
            sb6.append(", keys: ");
            Set<String> setKeySet = bundle2.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "keySet(...)");
            sb6.append(ph5.n0.e0(setKeySet, ", ", null, null, 0, null, null, 62, null));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", sb6.toString(), null);
            bundle2.remove("key_listen_sync_item_type");
            bundle2.remove("key_enter_tab");
            bundle2.remove("key_red_dot_buffer");
            bundle2.remove("key_active_ext_info");
            bundle2.remove("key_discover_entrance_reddot");
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
            bundle2.writeToParcel(parcelObtain, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "showTingStyle extras after, count: " + bundle2.size() + ", size: " + parcelObtain.dataSize(), null);
        }
        boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : u7Var.n(context);
        pa0.i3 i3Var = (pa0.i3) f6.a(f227023s);
        if (!i3Var.f325979d) {
            i3Var.f325979d = true;
        }
        ((bi1.a0) ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).fa()).C = null;
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new t7(bundle2, u7Var, zBooleanValue, z19, p1Var, context, z18, l17, null), 3, null);
        return oh5.f0.f319900a;
    }

    public static final Object g(u7 u7Var, Continuation continuation) {
        Object objH;
        u7Var.getClass();
        v4.g("start to destroyEngine", "MicroMsg.TingRouter");
        bd0.p1 p1Var = u7Var.f227033g;
        u7Var.f227033g = null;
        oh5.f0 f0Var = oh5.f0.f319900a;
        return (p1Var == null || (objH = p1Var.h(u7Var.f227034h, continuation)) != uh5.a.f373049d) ? f0Var : objH;
    }

    public static final void h(u7 u7Var, kb0 kb0Var, x74.e eVar, jx jxVar, List list) {
        u7Var.getClass();
        if (kb0Var != null) {
            if (((k8) ((i9) bv4.n0.c(i9.class))).Ta(kb0Var.b())) {
                ((k8) ((i9) bv4.n0.c(i9.class))).Mb();
                return;
            }
        }
        if (kb0Var != null) {
            i9 i9Var = (i9) bv4.n0.c(i9.class);
            String strB = kb0Var.b();
            kotlin.jvm.internal.o.f(strB, "getClientId(...)");
            if (((k8) i9Var).hb(strB)) {
                return;
            }
        }
        ((k8) ((i9) bv4.n0.c(i9.class))).sb(kb0Var, list, jxVar, null, eVar);
    }

    public static final boolean i(u7 u7Var) {
        u01.b0 b0VarA;
        b94.j5 j5Var;
        u7Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i16 = b94.y4.f13534d;
        b94.w4 w4Var = (b94.w4) UR_B9B9.UR_1332();
        if (!((w4Var == null || (j5Var = (b94.j5) UR_B9B9.UR_A27C(((b94.y4) w4Var).getCppPointer())) == null || !UR_D52B.UR_8067(((b94.k5) j5Var).getCppPointer(), "clicfg_ting_app_dissambled", false)) ? false : true) || (b0VarA = u01.d0.f368711d.a()) == null) {
            return false;
        }
        byte[][] bArrUR_8178 = UR_9607.UR_8178(((u01.d0) b0VarA).getCppPointer());
        int length = bArrUR_8178.length;
        wu[] wuVarArr = new wu[length];
        for (int i17 = 0; i17 < length; i17++) {
            wuVarArr[i17] = new wu();
        }
        for (int i18 = 0; i18 < length; i18++) {
            u01.l.a(bArrUR_8178[i18], wuVarArr[i18]);
        }
        wu wuVar = null;
        for (int i19 = 0; i19 < length; i19++) {
            wu wuVar2 = wuVarArr[i19];
            if ((wuVar2.f245922m[2] ? wuVar2.f245917e : qu.HybridRouterBizTypeDefault) == qu.HybridRouterBizTypeTing && wuVar2.f245919g == 1) {
                wuVar = wuVar2;
            }
        }
        if (wuVar == null) {
            return false;
        }
        boolean z16 = wuVar.f245922m[6];
        xu xuVar = xu.HybridRouterPageStateDefault;
        if ((z16 ? wuVar.f245921i : xuVar) == xuVar) {
            return false;
        }
        if (z16) {
            xuVar = wuVar.f245921i;
        }
        return xuVar != xu.HybridRouterPageStatePageExit;
    }

    public static /* synthetic */ Object m(u7 u7Var, boolean z16, boolean z17, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        return u7Var.l(z16, z17, continuation);
    }

    public static /* synthetic */ bd0.p1 s(u7 u7Var, bd0.q qVar, String str, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = "ting";
        }
        if ((i16 & 4) != 0) {
            z16 = false;
        }
        return u7Var.q(qVar, str, z16);
    }

    public void A(Context context, boolean z16, kb0 kb0Var, x74.e eVar, jx jxVar, Bundle bundle, vc0 enterScene, di5.a aVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        z(context, z16, kb0Var, null, eVar, jxVar, bundle, enterScene, aVar);
    }

    public void B(vc0 enterScene, boolean z16, nb0 nb0Var, String str) {
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "gotoHomePageAudioTab scene: " + enterScene, null);
        o00.e eVar = (o00.e) bv4.n0.c(o00.e.class);
        eVar.getClass();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((mp2.g) eVar).ga(context);
    }

    public final boolean C() {
        return ((Boolean) ((oh5.n) this.f227038o).getValue()).booleanValue() || ((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean D(Context context) throws SecurityException {
        f6 f6Var = f227023s;
        if (!((pa0.i3) f6.a(f6Var)).fa()) {
            return false;
        }
        if (context instanceof Activity) {
            if ((context instanceof d9) && ((d9) context).getF103741s()) {
                return true;
            }
            v8 v8VarA = f6.a(f6Var);
            int taskId = ((Activity) context).getTaskId();
            Integer num = ((pa0.i3) v8VarA).f325981f;
            return num != null && num.intValue() == taskId;
        }
        ActivityManager.RunningTaskInfo runningTaskInfoM = com.tencent.mm.app.x.m(context);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "canReUseTingFlutterActivityInstance topActivity: " + runningTaskInfoM.topActivity + ", taskId: " + runningTaskInfoM.id, null);
        v8 v8VarA2 = f6.a(f6Var);
        int i16 = runningTaskInfoM.id;
        Integer num2 = ((pa0.i3) v8VarA2).f325981f;
        return num2 != null && num2.intValue() == i16;
    }

    public void E(Context context, String routeName, Map map, FlutterPageStyle flutterPageStyle) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(routeName, "routeName");
        kotlinx.coroutines.l.d(this, null, null, new n7(routeName, this, map, context, flutterPageStyle, null), 3, null);
    }

    public final boolean F(boolean z16) {
        if (((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ca()) {
            return z16;
        }
        return true;
    }

    public void G(x74.e ext, List contexts) {
        kotlin.jvm.internal.o.g(ext, "ext");
        kotlin.jvm.internal.o.g(contexts, "contexts");
        vc0 vc0VarI = vc0.i(ext.f421297c);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "playAndOpenFocusUpdateWithContexts scene: " + vc0VarI, null);
        kotlin.jvm.internal.o.d(vc0VarI);
        L(vc0VarI);
        x74.l.r(ext, true, null, null, 12, null);
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Object obj : contexts) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            kb0 kb0Var = new kb0();
            kb0Var.j((fz) obj);
            kb0Var.g("ting_" + i16);
            arrayList.add(kb0Var);
            i16 = i17;
        }
        jx jxVar = new jx();
        jxVar.j("1018");
        jxVar.k(2);
        jxVar.m(16);
        nb0 nb0Var = new nb0();
        mb0 mb0Var = new mb0();
        mb0Var.f242294e.addAll(contexts);
        mb0Var.f242295f[2] = true;
        nb0Var.f242728o = mb0Var;
        nb0Var.D[9] = true;
        ((j4) ((u8) bv4.n0.c(u8.class))).fa(false);
        if (ph5.n0.X(arrayList) != null) {
            ((k8) ((i9) bv4.n0.c(i9.class))).sb((kb0) ph5.n0.V(arrayList), arrayList, jxVar, nb0Var, ext);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "playAndOpenFocusUpdateWithContexts fail: tingItemList.first is empty!", null);
        }
        kotlinx.coroutines.l.d(this, null, null, new o7(this, "1018", nb0Var, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01c2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0136  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object H(bd0.p1 r25, android.content.Context r26, boolean r27, gf5.kb0 r28, x74.e r29, android.os.Bundle r30, kotlin.coroutines.Continuation r31) {
        /*
            Method dump skipped, instructions count: 667
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.u7.H(bd0.p1, android.content.Context, boolean, gf5.kb0, x74.e, android.os.Bundle, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object I(bd0.p1 p1Var, String str, Map map, boolean z16, Continuation continuation) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "pushWithDefaultParams, routeName: " + str + ", params: " + map + ", routeConfig: " + z16, null);
        Map mapT = t(z16);
        if (map == null) {
            map = ph5.q0.f327432d;
        }
        mapT.putAll(map);
        Object objN = p1Var.n(str, mapT, continuation);
        return objN == uh5.a.f373049d ? objN : oh5.f0.f319900a;
    }

    public void K(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "resetHome " + z16, null);
        this.f227036m = Boolean.valueOf(z16);
    }

    public final void L(vc0 vc0Var) {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        v4.g("set currEnterScene: " + vc0Var + ", uuid: " + string, "MicroMsg.TingRouter");
        this.f227032f = vc0Var;
        this.f227031e = string;
        BaseObjectDef baseObjectDefIa = ((k8) ((i9) bv4.n0.c(i9.class))).Ia();
        if (baseObjectDefIa != null) {
            String sessionId = this.f227031e;
            vc0 enterScene = this.f227032f;
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            kotlin.jvm.internal.o.g(enterScene, "enterScene");
            UR_5769.UR_5DD9(((do5.u) baseObjectDefIa).getCppPointer(), sessionId, enterScene.f245476d);
        }
    }

    public void M(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "setPlayerExpand " + z16, null);
        this.f227035i = Boolean.valueOf(z16);
    }

    public final Object N(Continuation continuation) {
        return ((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma();
    }

    public final List P() {
        return ph5.n0.r0(ph5.c0.i(new zg5.e(), new r0(), new v2(), new i4(), ((hr2.e) ((ir2.g) bv4.n0.c(ir2.g.class))).aa(null), new a3(), new a1(), new p0(), new c3(), new g4()), ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Sa());
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public th5.l getF7257e() {
        return this.f227030d;
    }

    public void j(Context context, z9 bizType, List list, di5.p callback, vc0 enterScene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(bizType, "bizType");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        kotlinx.coroutines.l.d(this, null, null, new g6(this, enterScene, bizType, list, context, callback, null), 3, null);
    }

    public void k(kb0 item, vc0 enterScene) {
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "goToSelfAlbumPage scene: " + enterScene + ", item: " + item.d().getTitle(), null);
        x74.e eVar = new x74.e(null, 0, enterScene.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        L(enterScene);
        x74.l.r(eVar, true, null, item, 4, null);
        kotlinx.coroutines.l.d(this, null, null, new h6(this, item, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object l(boolean r23, boolean r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 453
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.u7.l(boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean n(Context context) {
        boolean z16 = com.tencent.mm.app.x.INSTANCE.f51246n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "canReUseTingFlutterActivityInstance isAppForeground: " + z16, null);
        if (z16) {
            return D(context);
        }
        return false;
    }

    public void o(Context context, jx categoryItem, vc0 enterScene, x74.e eVar, di5.a aVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(categoryItem, "categoryItem");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        h9.c(this, context, categoryItem, null, la.f383176e, enterScene, eVar, aVar, null, null, null, false, 1920, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(android.content.Context r11, gf5.jx r12, gf5.vc0 r13, boolean r14, di5.a r15) {
        /*
            r10 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "categoryItem"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.String r0 = "enterScene"
            kotlin.jvm.internal.o.g(r13, r0)
            boolean r0 = r10.v()
            if (r0 != 0) goto L16
            return
        L16:
            m84.v r0 = m84.v.f303586a
            b94.n1 r1 = r0.a()
            java.lang.String r2 = r12.c()
            r3 = 0
            if (r1 != 0) goto L24
            goto L4b
        L24:
            r4 = r1
            b94.p1 r4 = (b94.p1) r4
            b94.e2 r4 = r4.o0()
            if (r4 == 0) goto L4b
            b94.k2 r4 = (b94.k2) r4
            b94.c0 r4 = r4.t1()
            if (r4 != 0) goto L36
            goto L4b
        L36:
            b94.d0 r4 = (b94.d0) r4
            gf5.jx r4 = r4.g0()
            if (r4 != 0) goto L46
            java.lang.String r4 = "MicroMsg.TingChatRoomUtil"
            java.lang.String r5 = "getCurRoomCategoryId chatRoomCategory is null"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r3)
            goto L4b
        L46:
            java.lang.String r4 = r4.c()
            goto L4c
        L4b:
            r4 = r3
        L4c:
            boolean r2 = kotlin.jvm.internal.o.b(r2, r4)
            if (r2 != 0) goto L5e
            boolean r0 = r0.c(r1)
            if (r0 == 0) goto L5e
            f74.o6 r11 = f74.o6.f226887d
            ah0.v.V(r11)
            return
        L5e:
            r10.L(r13)
            java.lang.Class<vj.i9> r0 = vj.i9.class
            bv4.m r0 = bv4.n0.c(r0)
            vj.i9 r0 = (vj.i9) r0
            f74.k8 r0 = (f74.k8) r0
            r0.getClass()
            b94.v1 r0 = b94.w1.f13530d
            b94.u1 r0 = r0.a()
            if (r0 == 0) goto L8f
            gf5.bc0 r1 = gf5.bc0.TingChatRoom
            b94.w1 r0 = (b94.w1) r0
            b94.n1 r0 = r0.g0(r1)
            if (r0 == 0) goto L8f
            b94.p1 r0 = (b94.p1) r0
            b94.e2 r0 = r0.o0()
            if (r0 == 0) goto L8f
            b94.k2 r0 = (b94.k2) r0
            b94.c0 r0 = r0.t1()
            goto L90
        L8f:
            r0 = r3
        L90:
            if (r0 != 0) goto La3
            java.lang.String r12 = "MicroMsg.TingRouter"
            java.lang.String r13 = "onFloatBallCoverClick: chatRoomCategoryId is null"
            com.tencent.mm.sdk.platformtools.m2.s(r12, r13, r3)
            f74.p6 r12 = new f74.p6
            r12.<init>(r11)
            ah0.v.V(r12)
            return
        La3:
            kotlin.jvm.internal.h0 r3 = new kotlin.jvm.internal.h0
            r3.<init>()
            f74.q6 r1 = new f74.q6
            r1.<init>(r3, r11)
            ah0.v.V(r1)
            f74.u6 r9 = new f74.u6
            r1 = r9
            r2 = r10
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r11
            r8 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            b94.d0 r0 = (b94.d0) r0
            byte[] r11 = r12.toByteArray()
            b94.v0 r12 = new b94.v0
            r12.<init>()
            r12.f13518e = r9
            long r13 = r0.getCppPointer()
            kotlin.jvm.internal.o.d(r11)
            urgen.ur_0025.UR_5D5A.UR_05C3(r13, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.u7.p(android.content.Context, gf5.jx, gf5.vc0, boolean, di5.a):void");
    }

    public final bd0.p1 q(bd0.q qVar, String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "createFlutterInstance, plugin: " + str + ", forceNavigator: " + z16, null);
        int i16 = b94.i5.f13470d;
        b94.g5 g5Var = (b94.g5) UR_DAAF.UR_1332();
        if (g5Var != null) {
            UR_DAAF.UR_2BF4(((b94.i5) g5Var).getCppPointer());
        }
        bd0.p1 p1Var = new bd0.p1(qVar, str, P());
        if (z16) {
            p1Var.p(new s7(this, p1Var, new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4093, null)));
        }
        return p1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object r(kotlin.coroutines.Continuation r7) {
        /*
            r6 = this;
            boolean r0 = r7 instanceof f74.v6
            if (r0 == 0) goto L13
            r0 = r7
            f74.v6 r0 = (f74.v6) r0
            int r1 = r0.f227067g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f227067g = r1
            goto L18
        L13:
            f74.v6 r0 = new f74.v6
            r0.<init>(r6, r7)
        L18:
            java.lang.Object r7 = r0.f227065e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f227067g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r0 = r0.f227064d
            f74.u7 r0 = (f74.u7) r0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L42
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            r0.f227064d = r6
            r0.f227067g = r3
            java.lang.Object r7 = r6.N(r0)
            if (r7 != r1) goto L41
            return r1
        L41:
            r0 = r6
        L42:
            r1 = r7
            bd0.q r1 = (bd0.q) r1
            r2 = 0
            r3 = 0
            r4 = 6
            r5 = 0
            bd0.p1 r7 = s(r0, r1, r2, r3, r4, r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.u7.r(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0133  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map t(boolean r12) {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.u7.t(boolean):java.util.Map");
    }

    public void u(di5.a aVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "destroyFlutterEngine", null);
        kotlinx.coroutines.l.d(this, null, null, new z6(this, aVar, null), 3, null);
    }

    public final boolean v() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f227037n) < 1000) {
            v4.g("double tap check failed", "MicroMsg.TingRouter");
            return false;
        }
        this.f227037n = jCurrentTimeMillis;
        return true;
    }

    public void w(Context context, vc0 enterScene) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "enterRadioChannel enterScene: " + enterScene, null);
        Bundle bundle = new Bundle();
        bundle.putInt("key_enter_tab", 2);
        xh1.m.d(context, bundle, !((pa0.m4) ((k9) bv4.n0.c(k9.class))).Ba());
        k8 k8Var = (k8) ((i9) bv4.n0.c(i9.class));
        ((u7) k8Var.Ka()).K(true);
        h9.f(k8Var.Ka(), k8Var.Ma(), bundle, enterScene, new x74.e(null, 0, enterScene.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null), null, 16, null);
    }

    public void x(Context context, byte[] buffer, Map map, di5.p pVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(buffer, "buffer");
        try {
            K(true);
            M(false);
            kotlinx.coroutines.l.d(this, null, null, new b7(this, buffer, context, null), 3, null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingRouter", "finderSleepMode jump to ting error " + e16, null);
        }
    }

    public void y(Context context, Bundle bundle, vc0 enterScene, x74.e eVar, di5.a aVar) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", "goToTingFlutterActivity, enterScene: " + enterScene, null);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = eVar;
        if (eVar == null) {
            h0Var.f292782d = new x74.e(null, 0, enterScene.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        }
        L(enterScene);
        x74.l.q((x74.e) h0Var.f292782d, true, context, ((k8) ((i9) bv4.n0.c(i9.class))).Hb());
        kotlinx.coroutines.l.d(this, null, null, new e7(this, enterScene, bundle, h0Var, context, aVar, null), 3, null);
    }

    public void z(Context context, boolean z16, kb0 kb0Var, List list, x74.e eVar, jx jxVar, Bundle bundle, vc0 enterScene, di5.a aVar) {
        x74.e eVar2 = eVar;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        boolean z17 = bundle != null ? bundle.getBoolean("openInNewActivity", false) : false;
        StringBuilder sb6 = new StringBuilder("goToTingPlayerActivity play: ");
        sb6.append(z16);
        sb6.append(", withFloatBall: ");
        sb6.append(eVar2 != null ? Boolean.valueOf(eVar2.f421298d) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingRouter", sb6.toString(), null);
        if (kb0Var != null && kb0Var.d() != null && !c94.v.b(context, kb0Var.d().f240146e, true)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingRouter", "goToTingPlayerActivity not support listenType, title: %s, listenId: %s", u4.j(kb0Var), kb0Var.d().getListenId());
            return;
        }
        L(enterScene);
        if (eVar2 == null) {
            eVar2 = new x74.e(null, 0, enterScene.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        }
        x74.e eVar3 = eVar2;
        eVar3.f421310p = kb0Var != null ? kb0Var.b() : null;
        x74.l.q(eVar3, true, context, kb0Var);
        kotlinx.coroutines.l.d(this, null, null, new h7(this, z17, enterScene, z16, kb0Var, list, jxVar, eVar3, aVar, context, bundle, null), 3, null);
    }
}
