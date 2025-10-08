package r73;

import android.os.Bundle;
import android.widget.Toast;
import bv4.n0;
import com.tencent.mm.plugin.multitalk.model.e3;
import com.tencent.mm.plugin.multitalk.ui.MultiTalkMainUI;
import com.tencent.mm.plugin.multitalk.ui.b0;
import com.tencent.mm.plugin.multitalk.ui.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import ho4.j0;
import ho4.k0;
import ho4.r;
import jk.g;
import jt.q0;
import jt.r0;
import jt.s0;
import k83.e4;
import mf1.i;
import mf1.p;
import rd5.t0;
import tl3.f0;
import tl3.j;
import tl3.u;

/* loaded from: classes13.dex */
public class f extends i {

    /* renamed from: u */
    public static j0 f342958u;

    /* renamed from: k */
    public com.tencent.mm.plugin.voip.model.e f342959k;

    /* renamed from: l */
    public boolean f342960l;

    /* renamed from: m */
    public boolean f342961m;

    /* renamed from: n */
    public final ho4.f f342962n = new c(this);

    /* renamed from: o */
    public final p f342963o;

    /* renamed from: p */
    public final q0 f342964p;

    /* renamed from: q */
    public int f342965q;

    /* renamed from: r */
    public r0 f342966r;

    /* renamed from: s */
    public MultiTalkMainUI f342967s;

    /* renamed from: t */
    public Toast f342968t;

    public f() {
        b bVar = new b(this);
        this.f342963o = new p(bVar);
        this.f342964p = new q0(bVar, 3);
        h();
        m2.j("MicroMsg.BluetoothMgr", "refreshForbiddenCauseVoipRequest\uff0c".concat("multitalke"), null);
        pf1.c.f326872d = true;
        df1.a.f210906c = 0;
        this.f342965q = -1;
    }

    public static final void B(f fVar, r0 r0Var, boolean z16) {
        fVar.getClass();
        m2.j("MicroMsg.MT.MultiTalkAudioManager", "switchUIVoicePlayDevice: " + r0Var + ", " + z16, null);
        MultiTalkMainUI multiTalkMainUI = fVar.f342967s;
        if (multiTalkMainUI != null) {
            m2.j("MicroMsg.MT.MultiTalkMainUI", "setVoicePlayDevice: " + r0Var, null);
            if (r0Var != null) {
                b0 b0Var = multiTalkMainUI.f141435v;
                b0Var.getClass();
                StringBuilder sb6 = new StringBuilder("setVoicePlayDevice: ");
                int i16 = r0Var.f284104a;
                sb6.append(i16);
                m2.j("MicroMsg.MT.MultiTalkUIViewModel", sb6.toString(), null);
                if (i16 == 3 || i16 == 4) {
                    e3.fa().a(true);
                } else {
                    e3.fa().a(false);
                }
                b0Var.f141449f.postValue(Integer.valueOf(i16));
                x3.h(new z(i16));
            }
        }
        if (z16) {
            return;
        }
        x3.h(new e(fVar, r0Var));
    }

    public static /* synthetic */ void O(f fVar, int i16, boolean z16, int i17, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchOutput");
        }
        if ((i17 & 2) != 0) {
            z16 = false;
        }
        fVar.N(i16, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean C(boolean r6) {
        /*
            r5 = this;
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r6)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.MT.MultiTalkAudioManager"
            java.lang.String r2 = "setSpeakerPhoneOn, isSpeakerPhoneOn: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            r5.z(r6)
            com.tencent.mm.plugin.voip.model.e r0 = r5.f342959k
            r2 = 0
            if (r0 == 0) goto L1e
            boolean r3 = r0.f166357a
            r4 = 1
            if (r3 != r4) goto L1e
            goto L1f
        L1e:
            r4 = r2
        L1f:
            if (r4 == 0) goto L27
            if (r0 == 0) goto L27
            boolean r2 = r0.j(r6)
        L27:
            r5.f342960l = r2
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r2)
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r0 = "setSpeakerPhoneOn, result %b"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r6)
            boolean r6 = r5.f342960l
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: r73.f.C(boolean):boolean");
    }

    public final int D() {
        com.tencent.mm.plugin.voip.model.e eVar = this.f342959k;
        if (eVar != null) {
            return eVar.g();
        }
        return 0;
    }

    public final boolean E() {
        return l(3) || l(4);
    }

    public void F() {
        if (!d()) {
            G();
            return;
        }
        ((t0) t0.f344539d).g(new d(this));
    }

    public void G() {
        u();
        a(false);
        p("multitalke");
        this.f342963o.b();
        j0 j0Var = f342958u;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
        }
        f342958u = null;
    }

    public final void H(boolean z16, int i16) {
        if (i16 != 0) {
            this.f304750i = null;
            Bundle bundle = new Bundle();
            bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "close");
            bundle.putInt("streamType", D());
            ((u) ((j) n0.c(j.class))).ma(tl3.i.MULTITALK, bundle);
        } else if (((g) ((s0) n0.c(s0.class))).Ia() || ((g) ((s0) n0.c(s0.class))).Ba()) {
            m2.j("MicroMsg.MT.MultiTalkAudioManager", "requestAudioDeviceToStartRing but waitting the bt connected", null);
            L(z16);
            this.f304750i = null;
        } else {
            m2.j("MicroMsg.MT.MultiTalkAudioManager", "requestAudioDeviceToStartRing ignore bluetooth or not bt plug", null);
            L(z16);
        }
        if (z16 || f0.f365501a.k()) {
            P();
        }
    }

    public final void I() {
        P();
        boolean zBa = ((g) ((s0) n0.c(s0.class))).Ba();
        Boolean boolValueOf = Boolean.valueOf(l(3));
        Boolean boolValueOf2 = Boolean.valueOf(l(4));
        h();
        m2.j("MicroMsg.MT.MultiTalkAudioManager", "startPlay, isHeadsetPlugged: %b, isBluetoothConnected: %b, isUsingExternalAudioDevice:%b, isBluetoothCanUse:%b, %s", boolValueOf, boolValueOf2, Boolean.valueOf(pf1.c.f326870b || pf1.d.f326875b), Boolean.valueOf(zBa), Integer.valueOf(hashCode()));
        k0 k0Var = (k0) n0.c(k0.class);
        r rVar = r.f263809c;
        f342958u = k0Var.ig(rVar, null);
        if (zBa) {
            N(4, false);
        } else if (((g) ((s0) n0.c(s0.class))).Ia()) {
            N(3, false);
        } else {
            N(1, false);
        }
        j0 j0Var = f342958u;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
        }
        j0 j0VarIg = ((k0) n0.c(k0.class)).ig(rVar, this.f342962n);
        f342958u = j0VarIg;
        if (j0VarIg != null && ((io4.e) j0VarIg).f271784c) {
            m2.j("MicroMsg.MT.MultiTalkAudioManager", "requestAudioFocus: gain focus", null);
            M(false);
        } else {
            m2.j("MicroMsg.MT.MultiTalkAudioManager", "requestAudioFocus: not gain focus", null);
            M(true);
        }
    }

    public final void J() {
        m2.j("MicroMsg.MT.MultiTalkAudioManager", "requestPreviousDevice: " + this.f342966r, null);
        r0 r0Var = this.f342966r;
        if (r0Var == null) {
            I();
        } else {
            N(r0Var != null ? r0Var.f284104a : 1, false);
        }
    }

    public final void K(MultiTalkMainUI multiTalkMainUI, boolean z16) {
        this.f342967s = multiTalkMainUI;
        if (multiTalkMainUI == null) {
            if (z16) {
                this.f342966r = null;
                return;
            }
            return;
        }
        m2.j("MicroMsg.MT.MultiTalkAudioManager", "setMultiTalkUIProxy: " + this.f342967s + ", " + this.f342966r, null);
        ((g) ((s0) n0.c(s0.class))).aa(this.f342964p);
    }

    public final void L(boolean z16) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isOutCall", z16);
        bundle.putString(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "start");
        ((u) ((j) n0.c(j.class))).ma(tl3.i.MULTITALK, bundle);
    }

    public final void M(boolean z16) {
        if (js4.d.b() && js4.d.g()) {
            this.f342961m = z16;
            com.tencent.mm.plugin.voip.model.e eVar = this.f342959k;
            if (eVar != null) {
                eVar.S = z16;
            }
            ((u) ((j) n0.c(j.class))).sa(z16);
        }
    }

    public final void N(int i16, boolean z16) {
        m2.j("MicroMsg.MT.MultiTalkAudioManager", "switchOutput: " + i16 + ", " + z16, null);
        e3.sa().M(i16 != 2);
        this.f342963o.c(i16, z16);
    }

    public final void P() {
        if (((g) ((s0) n0.c(s0.class))).Ba()) {
            m2.j("MicroMsg.MT.MultiTalkAudioManager", "tryRequestBluetoothDevice, ret:" + q("multitalke", 4), null);
        }
    }

    public void Q() {
        m2.j("MicroMsg.MT.MultiTalkAudioManager", "MultiTalkAudioManager: unInit", null);
        F();
        this.f342967s = null;
        this.f342966r = null;
        ((g) ((s0) n0.c(s0.class))).cb(this.f342964p);
        ((g) ((s0) n0.c(s0.class))).release();
    }

    @Override // mf1.h
    public void n(int i16) {
        if (e3.sa().f141368s == e4.Init) {
            super.n(i16);
        }
        super.n(i16);
        boolean z16 = false;
        switch (i16) {
            case 1:
            case 3:
            case 6:
            case 7:
                m2.j("MicroMsg.MT.MultiTalkAudioManager", "qipeng, BCT_BT_ScoStateDisconnected", null);
                boolean z17 = e3.sa().A() && !l(3);
                if (e3.sa().A() && !l(3)) {
                    z17 = e3.sa().f141354g;
                }
                if (l(3)) {
                    e3.fa().a(true);
                } else {
                    e3.fa().c(z17);
                }
                m2.j("MicroMsg.MT.MultiTalkAudioManager", "isSpeakerAfterBluetoothDisconnected: isHeadsetPlugged: %s, isHandsFree: %s, isHandsFreeUIStatus: %s, isRingStop: %s, isBluetoothConnected: %s, isSpeaker: %s", Boolean.valueOf(l(3)), Boolean.valueOf(e3.sa().f141353f), Boolean.valueOf(e3.sa().f141354g), Boolean.valueOf(e3.sa().A()), Boolean.valueOf(l(4)), Boolean.valueOf(z17));
                e3.sa().R(z17);
                e3.fa().a(false);
                if (l(3)) {
                    e3.sa().P(false);
                    e3.fa().a(true);
                } else {
                    e3.sa().P(true);
                }
                if (!z17) {
                    if (!l(3)) {
                        e3.Ca().m(2);
                        break;
                    } else {
                        e3.Ca().m(3);
                        break;
                    }
                } else {
                    e3.Ca().m(1);
                    break;
                }
            case 2:
                m2.j("MicroMsg.MT.MultiTalkAudioManager", "qipeng, BCT_BT_ScoStateConnected", null);
                e3.sa().P(false);
                a(false);
                e3.sa().R(false);
                e3.fa().a(true);
                e3.fa().c(false);
                e3.Ca().m(4);
                break;
            case 8:
                m2.j("MicroMsg.MT.MultiTalkAudioManager", "qipeng, BCT_HP_HeadsetPlugged", null);
                m2.j("MicroMsg.MT.MultiTalkAudioManager", "isHeadsetPlug connected, isHandsFree: %s, isHandsFreeUIStatus: %s, isRingStop: %s, isBluetoothConnected: %s", Boolean.valueOf(e3.sa().f141353f), Boolean.valueOf(e3.sa().f141354g), Boolean.valueOf(e3.sa().A()), Boolean.valueOf(l(3)));
                e3.sa().P(false);
                e3.sa().R(false);
                e3.Ca().m(3);
                e3.fa().a(true);
                e3.fa().c(false);
                break;
            case 9:
                m2.j("MicroMsg.MT.MultiTalkAudioManager", "qipeng, BCT_HP_HeadsetUnPlugged", null);
                m2.j("MicroMsg.MT.MultiTalkAudioManager", "isHeadsetPlug disconnected, isHandsFree: %s, isHandsFreeUIStatus: %s, isRingStop: %s, isBluetoothConnected: %s", Boolean.valueOf(e3.sa().f141353f), Boolean.valueOf(e3.sa().f141354g), Boolean.valueOf(e3.sa().A()), Boolean.valueOf(l(4)));
                boolean z18 = e3.sa().A() ? e3.sa().f141354g : true;
                e3.fa().a(false);
                if (l(4)) {
                    e3.fa().a(true);
                } else {
                    z16 = z18;
                }
                if (z16) {
                    e3.Ca().m(1);
                } else if (l(4)) {
                    e3.Ca().m(4);
                } else {
                    e3.Ca().m(2);
                }
                e3.sa().R(z16);
                e3.sa().P(true);
                e3.fa().c(z16);
                break;
        }
    }
}
