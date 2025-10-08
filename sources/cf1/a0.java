package cf1;

import a10.s0;
import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import bd0.p1;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import com.tencent.mm.plugin.audio.flutter.plugin.FlutterBizAudioPlugin;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.vc0;
import java.util.Map;
import java.util.Set;
import kf1.u0;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import ph5.c1;
import pv.i3;
import urgen.ur_0025.UR_68E4;
import yt.j2;
import yt.k2;

/* loaded from: classes9.dex */
public final class a0 implements j2, x0 {

    /* renamed from: i */
    public static jf1.a f23297i;

    /* renamed from: m */
    public static final oh5.g f23298m;

    /* renamed from: d */
    public final th5.l f23299d;

    /* renamed from: e */
    public String f23300e;

    /* renamed from: f */
    public p1 f23301f;

    /* renamed from: g */
    public final String f23302g;

    /* renamed from: h */
    public final oh5.g f23303h;

    static {
        new q(null);
        f23298m = oh5.h.a(p.f23349d);
    }

    public a0() {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.f23299d = kotlinx.coroutines.internal.b0.f293133a.plus(r3.a(null, 1, null));
        this.f23300e = "";
        this.f23302g = "BizAudioRouter";
        oh5.h.a(y.f23392d);
        this.f23303h = oh5.h.a(new u(this));
        if1.h hVar = if1.h.f269747a;
        m2.j("MicroMsg.BizAudioController", "initBizAudioPlayTaskController", null);
        hVar.c();
        ((e0) ((k2) bv4.n0.c(k2.class))).getClass();
        if (o.f23345e) {
            return;
        }
        o.f23345e = true;
        int i16 = b94.i0.f13465d;
        UR_68E4.UR_2E66(o.f23344d);
    }

    public static final int b(a0 a0Var, vc0 vc0Var) {
        a0Var.getClass();
        m2.j("MicroMsg.BizAudioRouter", "transferTingSceneToBizAudioScene tingScene " + vc0Var.f245476d, null);
        vc0 vc0Var2 = vc0.TingScene_UnDefined;
        int i16 = vc0Var.f245476d;
        if (i16 == 1104 || i16 == 1105) {
            return 1;
        }
        if (i16 == 1300) {
            return 3;
        }
        if (i16 == 3001) {
            return 2;
        }
        if (i16 == 1400) {
            return 4;
        }
        return i16 == 1500 ? 5 : 0;
    }

    public static Object f(a0 a0Var, p1 p1Var, Context context, FlutterPageStyle flutterPageStyle, Long l16, Bundle bundle, Continuation continuation, int i16, Object obj) {
        Long l17 = (i16 & 4) != 0 ? null : l16;
        Bundle bundle2 = (i16 & 8) != 0 ? null : bundle;
        a0Var.getClass();
        if (bundle2 != null) {
            StringBuilder sb6 = new StringBuilder("showBizStyle extras, count: ");
            sb6.append(bundle2.size());
            sb6.append(", keys: ");
            Set<String> setKeySet = bundle2.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "keySet(...)");
            sb6.append(ph5.n0.e0(setKeySet, ", ", null, null, 0, null, null, 62, null));
            m2.j("MicroMsg.BizAudioRouter", sb6.toString(), null);
            bundle2.remove("key_listen_sync_item_type");
            bundle2.remove("key_enter_tab");
            bundle2.remove("key_red_dot_buffer");
            bundle2.remove("key_active_ext_info");
            bundle2.remove("key_discover_entrance_reddot");
            Parcel parcelObtain = Parcel.obtain();
            kotlin.jvm.internal.o.f(parcelObtain, "obtain(...)");
            bundle2.writeToParcel(parcelObtain, 0);
            m2.j("MicroMsg.BizAudioRouter", "showBizStyle extras after, count: " + bundle2.size() + ", size: " + parcelObtain.dataSize(), null);
        }
        ((bi1.a0) ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).fa()).C = null;
        kotlinx.coroutines.l.d(y0.b(), null, null, new z(bundle2, a0Var, p1Var, context, flutterPageStyle, l17, null), 3, null);
        return oh5.f0.f319900a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(boolean r10, kotlin.coroutines.Continuation r11) {
        /*
            r9 = this;
            boolean r0 = r11 instanceof cf1.r
            if (r0 == 0) goto L13
            r0 = r11
            cf1.r r0 = (cf1.r) r0
            int r1 = r0.f23356i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f23356i = r1
            goto L18
        L13:
            cf1.r r0 = new cf1.r
            r0.<init>(r9, r11)
        L18:
            java.lang.Object r11 = r0.f23354g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f23356i
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L41
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r10 = r0.f23351d
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lb6
        L2d:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r11)
            throw r10
        L35:
            long r4 = r0.f23353f
            boolean r10 = r0.f23352e
            java.lang.Object r2 = r0.f23351d
            cf1.a0 r2 = (cf1.a0) r2
            kotlin.ResultKt.throwOnFailure(r11)
            goto L72
        L41:
            kotlin.ResultKt.throwOnFailure(r11)
            long r5 = java.lang.System.currentTimeMillis()
            java.lang.String r11 = "cancelDelayTerminal"
            r2 = 0
            java.lang.String r7 = "MicroMsg.BizAudioRouter"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r11, r2)
            oh5.g r11 = r9.f23303h
            oh5.n r11 = (oh5.n) r11
            java.lang.Object r11 = r11.getValue()
            mt.k r11 = (mt.k) r11
            r11.b()
            bd0.p1 r11 = r9.f23301f
            if (r11 != 0) goto Lb9
            r0.f23351d = r9
            r0.f23352e = r10
            r0.f23353f = r5
            r0.f23356i = r4
            java.lang.Object r11 = r9.d(r0)
            if (r11 != r1) goto L70
            return r1
        L70:
            r2 = r9
            r4 = r5
        L72:
            r6 = r11
            bd0.p1 r6 = (bd0.p1) r6
            r2.f23301f = r6
            java.lang.String r7 = r2.f23302g
            r6.b(r7)
            java.lang.Boolean r10 = java.lang.Boolean.valueOf(r10)
            oh5.l r7 = new oh5.l
            java.lang.String r8 = "coldBootInPlayer"
            r7.<init>(r8, r10)
            java.lang.Long r10 = new java.lang.Long
            r10.<init>(r4)
            oh5.l r4 = new oh5.l
            java.lang.String r5 = "coldBootClickTime"
            r4.<init>(r5, r10)
            java.lang.Integer r10 = new java.lang.Integer
            r5 = 0
            r10.<init>(r5)
            oh5.l r5 = new oh5.l
            java.lang.String r8 = "coldBootScene"
            r5.<init>(r8, r10)
            oh5.l[] r10 = new oh5.l[]{r7, r4, r5}
            java.util.Map r10 = ph5.c1.j(r10)
            r0.f23351d = r11
            r0.f23356i = r3
            java.lang.String r3 = "audio_player"
            java.lang.Object r10 = r2.e(r6, r3, r10, r0)
            if (r10 != r1) goto Lb5
            return r1
        Lb5:
            r10 = r11
        Lb6:
            r11 = r10
            bd0.p1 r11 = (bd0.p1) r11
        Lb9:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: cf1.a0.c(boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object d(Continuation continuation) {
        return new p1(((s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "biz_audio", ph5.n0.r0(ph5.c0.i(new zg5.e(), new u0(), new kf1.p(), ((hr2.e) ((ir2.g) bv4.n0.c(ir2.g.class))).aa(null), new kf1.i(), new kf1.n(), new kf1.j(), new i3(), new FlutterBizAudioPlugin()), ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Sa()));
    }

    public final Object e(p1 p1Var, String str, Map map, Continuation continuation) throws Throwable {
        m2.j("MicroMsg.BizAudioRouter", "pushWithDefaultParams, routeName: " + str + ", params: " + map, null);
        Map mapK = c1.k(new oh5.l("enableMiniProgram", 1), new oh5.l("isWechatUser", 1), new oh5.l("audioNew", Boolean.TRUE), new oh5.l("reset_home", 0), new oh5.l("player_expand", 0));
        if (map == null) {
            map = ph5.q0.f327432d;
        }
        mapK.putAll(map);
        Object objN = p1Var.n(str, mapK, continuation);
        return objN == uh5.a.f373049d ? objN : oh5.f0.f319900a;
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext */
    public th5.l getF7257e() {
        return this.f23299d;
    }
}
