package pa0;

import b94.g5;
import b94.i5;
import com.tencent.mm.autogen.events.TingMusicRecommendStateChangedEvent;
import f74.k8;
import gf5.d30;
import urgen.ur_0025.UR_5379;
import urgen.ur_0025.UR_DAAF;
import vj.i9;
import vj.k9;
import vj.q8;
import wq4.b64;

@cv4.b
/* loaded from: classes9.dex */
public final class z2 extends bv4.w implements q8 {

    /* renamed from: d */
    public b64 f326115d;

    /* renamed from: e */
    public final oh5.g f326116e = oh5.h.a(u2.f326080d);

    /* renamed from: f */
    public final oh5.g f326117f = oh5.h.a(x2.f326105d);

    /* renamed from: g */
    public final oh5.g f326118g = oh5.h.a(n2.f326031d);

    /* renamed from: h */
    public final oh5.g f326119h = oh5.h.a(new o2(this));

    /* renamed from: i */
    public final oh5.g f326120i = oh5.h.a(new p2(this));

    /* renamed from: m */
    public final oh5.g f326121m = oh5.h.a(r2.f326064d);

    /* renamed from: n */
    public final oh5.g f326122n = oh5.h.a(q2.f326054d);

    /* renamed from: o */
    public final oh5.g f326123o = oh5.h.a(new m2(this));

    /* renamed from: p */
    public final oh5.g f326124p = oh5.h.a(new t2(this));

    /* renamed from: q */
    public final oh5.g f326125q = oh5.h.a(y2.f326108d);

    public boolean Ba() {
        return ((Boolean) ((oh5.n) this.f326123o).getValue()).booleanValue();
    }

    public final boolean Ca() {
        return ((Boolean) ((oh5.n) this.f326119h).getValue()).booleanValue();
    }

    public final boolean Fa() {
        return ((Boolean) ((oh5.n) this.f326122n).getValue()).booleanValue();
    }

    public Boolean Ia() {
        b64 b64VarYa = ya();
        if (b64VarYa != null) {
            return Boolean.valueOf(b64VarYa.f395338d);
        }
        return null;
    }

    public final boolean Ka() {
        return ((Boolean) ((oh5.n) this.f326124p).getValue()).booleanValue();
    }

    public void Ma(Boolean bool, boolean z16) {
        if (bool == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "saveMusicRecommendStateLocal fail state null", null);
            return;
        }
        b64 b64VarYa = ya();
        Boolean boolValueOf = b64VarYa != null ? Boolean.valueOf(b64VarYa.f395338d) : null;
        b64 b64VarYa2 = ya();
        if (b64VarYa2 != null) {
            b64VarYa2.f395338d = bool.booleanValue();
        }
        aa();
        if (!z16 || kotlin.jvm.internal.o.b(boolValueOf, bool)) {
            return;
        }
        Ta(boolValueOf, bool.booleanValue());
    }

    public boolean Na() {
        if (!Ca()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "showTingDiscoverEntry not enable, not show", null);
            return false;
        }
        if (((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "showTingDiscoverEntry isTeenMode and not show", null);
            return false;
        }
        if (((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).sa()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "showTingDiscoverEntry isInAudioPanelBlackList and not show", null);
            return false;
        }
        if (!((nt0.w1.i() & 32768) == 32768)) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "showTingDiscoverEntry tingEntryClose and not show", null);
        return false;
    }

    public boolean Pa() {
        if (!Ca()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "showTingDiscoverEntry not enable, not show", null);
            return false;
        }
        if (((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "showTingDiscoverEntry isTeenMode and not show", null);
            return false;
        }
        if (!((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).sa()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "showTingDiscoverEntry isInAudioPanelBlackList and not show", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean Ra(int r4) {
        /*
            r3 = this;
            oh5.g r0 = r3.f326120i
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 == 0) goto L3d
            boolean r0 = x74.l.m(r4)
            if (r0 != 0) goto L1d
            boolean r0 = x74.l.g(r4)
            if (r0 == 0) goto L3d
        L1d:
            r0 = 101(0x65, float:1.42E-43)
            r2 = 1
            if (r4 != r0) goto L24
            r0 = r2
            goto L25
        L24:
            r0 = r1
        L25:
            if (r0 != 0) goto L33
            r0 = 103(0x67, float:1.44E-43)
            if (r4 != r0) goto L2d
            r0 = r2
            goto L2e
        L2d:
            r0 = r1
        L2e:
            if (r0 == 0) goto L31
            goto L33
        L31:
            r0 = r1
            goto L34
        L33:
            r0 = r2
        L34:
            if (r0 != 0) goto L3d
            boolean r4 = x74.l.j(r4)
            if (r4 != 0) goto L3d
            r1 = r2
        L3d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: pa0.z2.Ra(int):boolean");
    }

    public boolean Sa() {
        String strIa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_ting_audio_square_remove", null);
        return strIa == null || Integer.parseInt(strIa) != 0;
    }

    public final void Ta(Boolean bool, boolean z16) {
        ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
        if (bi1.f0.f16256a.a()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TingEntryConfigService", "tryNotifyMusicRecommendStateChanged old: " + bool + ", newState: " + z16, null);
            ((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).getClass();
            bi1.s0.f16295a.b();
            TingMusicRecommendStateChangedEvent tingMusicRecommendStateChangedEvent = new TingMusicRecommendStateChangedEvent();
            tingMusicRecommendStateChangedEvent.f52236g.getClass();
            tingMusicRecommendStateChangedEvent.e();
        }
    }

    public final void aa() {
        b64 b64VarYa = ya();
        if (b64VarYa != null) {
            y84.a.f432916a.h("key_listen_user_config", b64VarYa.toByteArray());
        }
        b64 b64VarYa2 = ya();
        if (b64VarYa2 != null) {
            try {
                d30 d30Var = new d30();
                d30Var.parseFrom(b64VarYa2.toByteArray());
                int i16 = i5.f13470d;
                g5 g5Var = (g5) UR_DAAF.UR_1332();
                if (g5Var != null) {
                    byte[] byteArray = d30Var.toByteArray();
                    long cppPointer = ((i5) g5Var).getCppPointer();
                    kotlin.jvm.internal.o.d(byteArray);
                    UR_DAAF.UR_5D87(cppPointer, byteArray, false);
                }
            } catch (Throwable unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.TingEntryConfigService", "syncToUserConfigAff error", null);
            }
        }
    }

    public boolean da() {
        if (Ka()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "enableAddToListenMenu isWeChatUser and not enable", null);
            return false;
        }
        if (((vt.b) ((wt.z) bv4.n0.c(wt.z.class))).sa()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "enableAddToListenMenu isInAudioPanelBlackList and not enable", null);
            return false;
        }
        if (!((m44.f) ((jp1.q) bv4.n0.c(jp1.q.class))).isTeenMode()) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.TingEntryConfigService", "enableAddToListenMenu isTeenMode and not enable", null);
        return false;
    }

    public boolean fa() {
        return ((Boolean) ((oh5.n) this.f326118g).getValue()).booleanValue();
    }

    public boolean ga() {
        if (!Ca()) {
            return false;
        }
        ((h90.e1) ((i90.w0) bv4.n0.c(i90.w0.class))).getClass();
        boolean z16 = (nt0.w1.i() & 2097152) != 2097152;
        com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.SettingFindMoreReddotService", "canShowReddot_Ting return " + z16, null);
        return z16;
    }

    public boolean ma() {
        return ((Boolean) ((oh5.n) this.f326121m).getValue()).booleanValue();
    }

    public boolean sa() {
        b94.c cVar;
        i9 i9VarMa = ((m4) ((k9) bv4.n0.c(k9.class))).Ma();
        if (i9VarMa == null || (cVar = (b94.c) ((oh5.n) ((k8) i9VarMa).f226802h).getValue()) == null) {
            return false;
        }
        return UR_5379.UR_A941(((b94.e) cVar).getCppPointer());
    }

    public final b64 ya() {
        if (this.f326115d == null) {
            byte[] bArrB = y84.a.f432916a.b("key_listen_user_config");
            if (bArrB != null) {
                b64 b64Var = new b64();
                b64Var.parseFrom(bArrB);
                this.f326115d = b64Var;
            } else {
                this.f326115d = new b64();
            }
        }
        return this.f326115d;
    }
}
