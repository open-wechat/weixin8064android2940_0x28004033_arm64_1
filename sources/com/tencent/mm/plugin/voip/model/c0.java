package com.tencent.mm.plugin.voip.model;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.autogen.mmdata.rpt.VoipNewCallWhenInCallReportStruct;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderEvent;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PLong;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.r6;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import wq4.op6;

/* loaded from: classes13.dex */
public final class c0 extends n implements com.tencent.mm.plugin.voip.ui.g {
    private byte[] field_capInfo;
    private byte[] field_peerId;

    /* renamed from: r */
    public final bd4.c1 f166290r;

    /* renamed from: s */
    public final e3 f166291s;

    /* renamed from: t */
    public final NewVoipIncomingCallManager$voipListener$1 f166292t;

    /* renamed from: u */
    public final NewVoipIncomingCallManager$renderListener$1 f166293u;

    /* renamed from: v */
    public final Set f166294v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r3v1, types: [com.tencent.mm.plugin.voip.model.NewVoipIncomingCallManager$voipListener$1] */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.tencent.mm.plugin.voip.model.NewVoipIncomingCallManager$renderListener$1] */
    public c0(bd4.c1 floatCardManager, e3 implVoip) {
        super(floatCardManager);
        kotlin.jvm.internal.o.g(floatCardManager, "floatCardManager");
        kotlin.jvm.internal.o.g(implVoip, "implVoip");
        this.f166290r = floatCardManager;
        this.f166291s = implVoip;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f166292t = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.voip.model.NewVoipIncomingCallManager$voipListener$1
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent event = (VoipEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f52286g.f214525b != 11) {
                    return false;
                }
                ((rd5.t0) rd5.t0.f344539d).B(new b0(this.f166232d));
                return false;
            }
        };
        this.f166293u = new IListener<VoIPRenderEvent>(b0Var) { // from class: com.tencent.mm.plugin.voip.model.NewVoipIncomingCallManager$renderListener$1
            {
                this.__eventId = -1223349174;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoIPRenderEvent event = (VoIPRenderEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                if (event.f167045g != 2) {
                    return false;
                }
                ((rd5.t0) rd5.t0.f344539d).B(new a0(this.f166231d));
                return false;
            }
        };
        this.f166294v = new LinkedHashSet();
    }

    @Override // com.tencent.mm.plugin.voip.model.n
    public void B() {
        super.B();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "release", null);
        dead();
        dead();
        this.f166710n = null;
        this.field_capInfo = null;
        this.field_peerId = null;
    }

    public void D() {
        op6 op6Var = this.f166710n;
        if (op6Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "onReject, roomInfo:" + o.a(op6Var), null);
        C();
        String str = op6Var.f406725i;
        long j16 = op6Var.f406721e;
        int i16 = op6Var.f406720d;
        boolean z16 = op6Var.f406726m == 0;
        new ed4.g(2, nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a), i16, new byte[0], new byte[0], j16, false, false, null).O();
        k0 k0Var = new k0(i16, j16, 0L, str, z16, false);
        String str2 = op6Var.f406725i;
        int i17 = i8.f183483g2;
        c2.e(str2, z16 ? "voip_content_video" : "voip_content_voice", 0, 6, com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kae), false, k0Var, null);
        op6 op6Var2 = this.f166710n;
        if (op6Var2 != null) {
            j(1, op6Var2);
        }
        B();
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void L(int i16) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean U(boolean z16) {
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean V() {
        D();
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void W() {
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void Y(boolean z16, boolean z17, String str) {
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean a() {
        return this.f166711o && this.f166712p;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void b(com.tencent.mm.plugin.voip.ui.f iVoipUI) {
        kotlin.jvm.internal.o.g(iVoipUI, "iVoipUI");
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void c() {
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean d(boolean z16) {
        if (!z16) {
            return yc4.v.fa().f166579f;
        }
        op6 op6Var = this.f166710n;
        return op6Var != null && op6Var.f406726m == 0;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void e() {
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean f() {
        op6 op6Var = this.f166710n;
        return op6Var != null && op6Var.f406726m == 0;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void g(VoIPRenderTextureView voIPRenderTextureView) {
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void h(op6 roomInfo) {
        kotlin.jvm.internal.o.g(roomInfo, "roomInfo");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "startAcceptVoIP, roomInfo:" + o.a(roomInfo), null);
        boolean z16 = true;
        if (!this.f166291s.p(roomInfo)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.VoipIncomingCallManager", "startAcceptVoIP setInviteContent failed!", null);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.q(11525, true, true, Integer.valueOf(roomInfo.f406720d), Long.valueOf(roomInfo.f406721e), Integer.valueOf(roomInfo.f406726m), 5, Integer.valueOf(nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a)), Long.valueOf(System.currentTimeMillis()));
            g0Var.q(11526, true, true, Integer.valueOf(yc4.v.fa().m()), Long.valueOf(yc4.v.fa().n()), Long.valueOf(yc4.v.fa().o()), 7);
            nd4.d0.i(0);
            return;
        }
        final boolean zF = f();
        final i2 i2VarFa = yc4.v.fa();
        final String str = roomInfo.f406725i;
        final long j16 = roomInfo.f406721e;
        final boolean z17 = true;
        i2VarFa.getClass();
        final Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        com.tencent.mm.app.x xVar = com.tencent.mm.app.x.INSTANCE;
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.Voip.VoipService", "start VideoActivity in foreground,%s", Boolean.valueOf(xVar.f51246n));
        nd4.b0.n();
        e3 e3Var = i2VarFa.f166574a;
        e3Var.f166414u = str;
        e3Var.f166416w = false;
        e3Var.f166415v = zF;
        i2VarFa.G();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (nd4.b0.f310386c && zF && i2VarFa.E == null) {
            yc4.v.aa().d();
            if (!eo.h.a(26) && (!xVar.f51246n || i2VarFa.u() || i2VarFa.v())) {
                z16 = false;
            }
            vd4.p1 p1Var = new vd4.p1(false, z16);
            i2VarFa.E = p1Var;
            if (nd4.b0.f310396m) {
                p1Var.f();
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new p2(i2VarFa, zF, str, j16));
        final boolean z18 = false;
        ((or2.e) bv4.n0.c(or2.e.class)).b4(context, str, zF, new di5.l() { // from class: com.tencent.mm.plugin.voip.model.i2$$d
            @Override // di5.l
            public final Object invoke(Object obj) {
                boolean z19;
                Intent intent;
                i2 i2Var = i2VarFa;
                String str2 = str;
                boolean z26 = zF;
                long j17 = j16;
                boolean z27 = z18;
                Context context2 = context;
                long j18 = jCurrentTimeMillis;
                boolean z28 = z17;
                Intent intent2 = (Intent) obj;
                i2Var.getClass();
                if (nd4.b0.f310392i) {
                    i2Var.f166576c = true;
                    z19 = z28;
                    intent = intent2;
                    i2Var.F(str2, z26, false, j17);
                } else {
                    z19 = z28;
                    intent = intent2;
                }
                PString pString = new PString();
                PBool pBool = new PBool();
                PBool pBool2 = new PBool();
                PInt pInt = new PInt();
                PLong pLong = new PLong();
                pString.value = str2;
                pBool.value = z27;
                pBool2.value = z26;
                pInt.value = nd4.n0.c(pBool.value, z26);
                pLong.value = j17;
                yc4.a aVarT = yc4.v.fa().t(context2, pString, pBool, pBool2, pInt, pLong, ((or2.e) bv4.n0.c(or2.e.class)).Yb(intent));
                if (aVarT == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipService", "voip mgr init failed and not allow to continue accept incoming call", null);
                } else {
                    if (z26) {
                        ((d0) aVarT).l();
                    } else {
                        ((d0) aVarT).p();
                    }
                    i2Var.D = new nd4.m0();
                    j0.p(i2Var.z());
                    intent.putExtra("Voip_User", str2);
                    intent.putExtra("Voip_Outcall", z27);
                    intent.putExtra("Voip_VideoCall", z26);
                    intent.putExtra("Voip_LastPage_Hash", j18);
                    intent.putExtra("Voip_CallRoomKey", j17);
                    if (z19) {
                        intent.setFlags(603979776);
                        intent.addFlags(268435456);
                    }
                    if (Build.VERSION.SDK_INT >= 29 && !com.tencent.mm.app.x.INSTANCE.f51246n) {
                        i2Var.f166596w = j18;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "start channel ring, now:" + i2Var.f166596w, null);
                    }
                    ((eb0.a) ((fb0.e) bv4.n0.c(fb0.e.class))).aa(context2, intent, null, "", intent.getComponent().getClassName(), true, tl3.i0.h(str2), true, true);
                    if (tl3.f0.j() && eo.e0.g()) {
                        com.tencent.mm.sdk.platformtools.a3.f181960a.grantUriPermission("com.android.systemui", com.tencent.mm.sdk.platformtools.i1.b(com.tencent.mm.sdk.platformtools.a3.f181960a, r6.j(new File(tl3.i0.j(str2).h()))), 1);
                    }
                    jd4.u.f279538a.c(false, z27);
                }
                return null;
            }
        });
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void i(op6 roomInfo) {
        v2protocal v2protocalVar;
        v2protocal v2protocalVar2;
        kotlin.jvm.internal.o.g(roomInfo, "roomInfo");
        String str = roomInfo.f406725i;
        g1 g1Var = this.f166291s.f166394a;
        byte[] bArr = null;
        this.field_capInfo = (g1Var == null || (v2protocalVar2 = g1Var.f166478x) == null) ? null : v2protocalVar2.field_capInfo;
        if (g1Var != null && (v2protocalVar = g1Var.f166478x) != null) {
            bArr = v2protocalVar.field_peerId;
        }
        this.field_peerId = bArr;
        WeakReference weakReference = new WeakReference(this);
        bd4.c1 c1Var = this.f166290r;
        c1Var.getClass();
        c1Var.C = weakReference;
        c1Var.f14637y = new z(this);
        this.f166291s.d(roomInfo.f406720d, roomInfo.f406721e, 1, this.field_peerId, this.field_capInfo, str);
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean isEnable() {
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_voip_allow_incoming_call_when_connected, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoipIncomingCallManager", "clicfg_voip_allow_incoming_call_when_connected value:" + zNa, null);
        return zNa;
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void j(int i16, op6 roomInfo) {
        kotlin.jvm.internal.o.g(roomInfo, "roomInfo");
        if (isEnable()) {
            if (i16 == 9) {
                Set set = this.f166294v;
                if (set.contains(Integer.valueOf(roomInfo.f406720d))) {
                    return;
                } else {
                    set.add(Integer.valueOf(roomInfo.f406720d));
                }
            }
            long jN = yc4.v.fa().n();
            int iM = yc4.v.fa().m();
            long j16 = roomInfo.f406721e;
            int i17 = roomInfo.f406720d;
            VoipNewCallWhenInCallReportStruct voipNewCallWhenInCallReportStruct = new VoipNewCallWhenInCallReportStruct();
            voipNewCallWhenInCallReportStruct.f58862d = jN;
            voipNewCallWhenInCallReportStruct.f58863e = iM;
            voipNewCallWhenInCallReportStruct.f58864f = j16;
            voipNewCallWhenInCallReportStruct.f58865g = i17;
            voipNewCallWhenInCallReportStruct.f58866h = i16;
            voipNewCallWhenInCallReportStruct.k();
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void k(VoIPRenderTextureView voIPRenderTextureView, int i16) {
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean l() {
        z();
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public void m(boolean z16, boolean z17) {
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public boolean n(boolean z16) {
        if (z16) {
            return false;
        }
        return yc4.v.fa().f166574a.i();
    }

    @Override // com.tencent.mm.plugin.voip.model.p1
    public void o() {
        alive();
        alive();
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean p() {
        z();
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean q() {
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.model.n
    public void s() {
        yc4.a aVar = yc4.v.fa().f166575b;
        if (aVar != null) {
            ((d0) aVar).q0();
        }
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean t() {
        D();
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean v() {
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.ui.g
    public boolean x() {
        return true;
    }
}
