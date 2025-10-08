package rr2;

import android.app.Activity;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.lifecycle.n;
import b10.x;
import bd4.c0;
import bd4.c1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.HardCoderSystemEvent;
import com.tencent.mm.autogen.events.VoipCallingStatusEvent;
import com.tencent.mm.autogen.events.WearVoipControllerEvent;
import com.tencent.mm.feature.performance.p4;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.voip.model.b2;
import com.tencent.mm.plugin.voip.model.c2;
import com.tencent.mm.plugin.voip.model.d0;
import com.tencent.mm.plugin.voip.model.d0$$c;
import com.tencent.mm.plugin.voip.model.d3;
import com.tencent.mm.plugin.voip.model.e3;
import com.tencent.mm.plugin.voip.model.i1;
import com.tencent.mm.plugin.voip.model.i2;
import com.tencent.mm.plugin.voip.model.j0;
import com.tencent.mm.plugin.voip.model.l0;
import com.tencent.mm.plugin.voip.model.v2protocal;
import com.tencent.mm.plugin.voip.model.z2;
import com.tencent.mm.plugin.voip.video.render.VoIPRenderTextureView;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.y2;
import com.tencent.pigeon.flutter_voip.VoIPFlutterApi;
import dl.ih;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import jd4.t;
import jd4.u;
import jt.r0;
import jt.s0;
import kotlin.jvm.internal.o;
import nd4.m0;
import nd4.o0;
import rd5.t0;
import rd5.u0;
import rg0.j1;
import rr2.m;
import ti1.q0;
import tl3.f0;
import vd4.p0;
import vd4.p1;
import vd4.q;
import vd4.x1;
import vt.i0;
import wt.e0;
import wt.h0;
import yc4.v;

/* loaded from: classes13.dex */
public final class m extends d0 {
    public static final /* synthetic */ int F1 = 0;
    public tr2.c A1;
    public Activity B1;
    public boolean C1;
    public final h0 D1;
    public final IListener E1;

    /* renamed from: s1 */
    public final String f348749s1;

    /* renamed from: t1 */
    public int f348750t1;

    /* renamed from: u1 */
    public long f348751u1;

    /* renamed from: v1 */
    public boolean f348752v1;

    /* renamed from: w1 */
    public boolean f348753w1;

    /* renamed from: x1 */
    public boolean f348754x1;

    /* renamed from: y1 */
    public boolean f348755y1;

    /* renamed from: z1 */
    public tr2.c f348756z1;

    public m(String engineId) {
        o.g(engineId, "engineId");
        this.f348749s1 = engineId;
        ((i0) ((e0) n0.c(e0.class))).getClass();
        this.D1 = new xh1.k();
        final b0 b0Var = b0.f50648d;
        this.E1 = new IListener<HardCoderSystemEvent>(b0Var) { // from class: com.tencent.mm.plugin.flutter.voip.manager.FlutterVoipMgr$hardCoderSystemEventListener$1
            {
                this.__eventId = -637576831;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                HardCoderSystemEvent event = (HardCoderSystemEvent) iEvent;
                o.g(event, "event");
                ih ihVar = event.f51779g;
                if (ihVar == null) {
                    return false;
                }
                m2.j("MicroMsg.FlutterVoipMgr", "summerhardcoder system event [%s]", Integer.valueOf(ihVar.f213152a));
                if (ihVar.f213152a != 1) {
                    return false;
                }
                int i16 = m.F1;
                this.f129130d.G0();
                return false;
            }
        };
    }

    @Override // com.tencent.mm.plugin.voip.model.d0
    public void C0(int i16) throws Resources.NotFoundException {
        r0 r0Var;
        m2.m("MicroMsg.Voip.NewVoipMgr", "swtchState, action: %s, currentState: %s", nd4.n0.d(i16), nd4.n0.d(this.f166322e.f310485a));
        boolean z16 = false;
        if (!nd4.n0.g(this.f166322e.f310485a)) {
            if (4111 == i16 || (4101 == i16 && (nd4.n0.h(this.f166322e.f310485a) || this.f166336r))) {
                this.f166321d.getClass();
                int i17 = this.E;
                if (i17 == 0 || ((r0Var = this.A) != null && 1 == i17 && 1 == r0Var.f284104a)) {
                    m0 m0Var = (m0) this.f166321d;
                    m0Var.getClass();
                    if (f0.h()) {
                        r0 r0Var2 = m0Var.f310470r;
                        if (r0Var2 != null && r0Var2.f284104a == 1) {
                            z16 = true;
                        }
                        if (z16 && m0Var.f310471s == null) {
                            if (((jk.g) ((s0) n0.c(s0.class))).Ba()) {
                                m0Var.l(4, true);
                            } else if (((jk.g) ((s0) n0.c(s0.class))).Ia()) {
                                m0Var.l(3, true);
                            } else {
                                m0Var.l(2, true);
                            }
                        }
                    } else {
                        r0 r0Var3 = m0Var.f310472t;
                        if (r0Var3 != null && r0Var3.f284104a == 1) {
                            z16 = true;
                        }
                        if (z16) {
                            m0Var.l(2, true);
                        }
                    }
                    this.K = true;
                    r0 r0Var4 = this.A;
                    if (r0Var4 != null && r0Var4.f284104a == 2) {
                        y0();
                    }
                    if (!v.fa().x()) {
                        ((m0) this.f166321d).j();
                    }
                }
            }
        } else if (i16 != 4100) {
            if (i16 == 4101) {
                p1 p1Var = this.f166323f;
                if (p1Var != null) {
                    p1Var.n();
                }
                this.f166337s = false;
                com.tencent.mm.plugin.voip.widget.k kVar = this.I;
                if (kVar != null) {
                    kVar.f167124n = false;
                }
                c1 c1Var = v.fa().f166597x;
                if (c1Var != null) {
                    c1Var.f14638z = false;
                    VoIPRenderTextureView voIPRenderTextureView = c1Var.B;
                    if (voIPRenderTextureView != null) {
                        voIPRenderTextureView.setVisibility(8);
                    }
                    View view = c1Var.f14649e;
                    if (view != null) {
                        TextView textView = (TextView) view.findViewById(R.id.kg6);
                        int iF = c1Var.f();
                        textView.setText(iF);
                        if (c1Var.f14653i == null) {
                            c1Var.f14653i = new c0();
                        }
                        c0 c0Var = c1Var.f14653i;
                        if (c0Var != null) {
                            c0Var.b();
                        }
                        c0 c0Var2 = c1Var.f14653i;
                        if (c0Var2 != null) {
                            String string = view.getResources().getString(iF);
                            o.f(string, "getString(...)");
                            c0Var2.a(textView, string, 500);
                        }
                        View viewFindViewById = view.findViewById(R.id.kfp);
                        viewFindViewById.setBackground(viewFindViewById.getResources().getDrawable(c1Var.d()));
                    }
                }
            } else if (i16 == 4112) {
                z(true);
                v.fa().f166574a.f166394a.X = true;
            } else if (i16 == 4113) {
                z(false);
                v.fa().f166574a.f166394a.X = false;
            }
        } else if (!v.fa().x()) {
            ((m0) this.f166321d).j();
        }
        o0 o0Var = this.f166322e;
        if (o0Var.b(i16)) {
            int iIntValue = ((Integer) ((Map) ((HashMap) o0Var.f310486b).get(Integer.valueOf(o0Var.f310485a))).get(Integer.valueOf(i16))).intValue();
            nd4.n0.d(o0Var.f310485a);
            nd4.n0.d(iIntValue);
            nd4.n0.d(i16);
            o0Var.f310485a = iIntValue;
        } else {
            m2.e("MicroMsg.Voip.VoipStateMachine", "can't tranform due to no such rule", null);
        }
        if (this.f166324g != null) {
            this.f166324g.B1(i16, this.f166322e.f310485a);
        }
        int i18 = this.f166322e.f310485a;
        if (i18 == 4 || i18 == 5) {
            if (this.f166336r) {
                fd4.f.f227957a.c();
                VoipCallingStatusEvent voipCallingStatusEvent = new VoipCallingStatusEvent();
                voipCallingStatusEvent.f52283g.f214197d = 2;
                voipCallingStatusEvent.e();
            }
        } else if (i18 == 258 || i18 == 259) {
            if (!this.f166336r) {
                fd4.f.f227957a.c();
                VoipCallingStatusEvent voipCallingStatusEvent2 = new VoipCallingStatusEvent();
                voipCallingStatusEvent2.f52283g.f214197d = 2;
                voipCallingStatusEvent2.e();
            }
            WearVoipControllerEvent wearVoipControllerEvent = new WearVoipControllerEvent();
            wearVoipControllerEvent.f52325g.f213379a = 5;
            wearVoipControllerEvent.e();
        } else if (i18 == 262) {
            WearVoipControllerEvent wearVoipControllerEvent2 = new WearVoipControllerEvent();
            wearVoipControllerEvent2.f52325g.f213379a = 6;
            wearVoipControllerEvent2.e();
        }
        if (this.f166324g instanceof tr2.e) {
            return;
        }
        ((t0) t0.f344539d).B(new l(i16, this));
    }

    public final void D0(tr2.c cVar, int i16) {
        m2.j("MicroMsg.FlutterVoipMgr", "addRenderSurfaceTexture, renderMode:" + i16 + ", mVoipRenderMgr:" + this.f166323f, null);
        p1 p1Var = this.f166323f;
        if (p1Var != null) {
            SurfaceTexture surfaceTexture = cVar.f366729d;
            o.g(surfaceTexture, "surfaceTexture");
            q qVar = new q(surfaceTexture, 0, 0);
            x1 x1Var = p1Var.f381093g;
            if (x1Var != null) {
                if (x1Var.b(qVar)) {
                    x1 x1Var2 = p1Var.f381093g;
                    if (x1Var2 != null) {
                        x1Var2.a(qVar, i16);
                    }
                    p1Var.k(qVar, i16);
                    p0 p0Var = p1Var.f381106t;
                    if (i16 == 0) {
                        vd4.o0 o0Var = p0Var.f381084a;
                        o0Var.f381079a = surfaceTexture;
                        o0Var.f381080b = qVar;
                    } else {
                        vd4.o0 o0Var2 = p0Var.f381085b;
                        o0Var2.f381079a = surfaceTexture;
                        o0Var2.f381080b = qVar;
                    }
                }
            }
            cVar.f366730e = new g(p1Var, qVar, i16);
            SurfaceTexture surfaceTexture2 = cVar.f366729d;
            o.g(surfaceTexture2, "surfaceTexture");
            m2.j("MicroMsg.FlutterVoipMgr", "onSurfaceTextureReady: " + surfaceTexture2, null);
            p1Var.k(qVar, i16);
            cVar.f366732g.g(n.STARTED);
        }
    }

    public final void E0() {
        tr2.c cVar;
        tr2.c cVar2;
        if (this.f348753w1) {
            if (!this.f348754x1 && (cVar2 = this.f348756z1) != null) {
                this.f348754x1 = true;
                D0(cVar2, 0);
            }
            if (this.f348755y1 || (cVar = this.A1) == null) {
                return;
            }
            this.f348755y1 = true;
            D0(cVar, 1);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0039  */
    @Override // com.tencent.mm.plugin.voip.model.d0, com.tencent.mm.plugin.voip.model.l3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void F(int r5, java.lang.String r6, int r7, java.lang.String r8) {
        /*
            r4 = this;
            sr2.b0 r0 = sr2.b0.f358301d
            pr2.e r0 = pr2.f.f330207d
            r0.getClass()
            r0 = -9000(0xffffffffffffdcd8, float:NaN)
            if (r5 == r0) goto L45
            r0 = 211(0xd3, float:2.96E-43)
            if (r5 == r0) goto L42
            r0 = 233(0xe9, float:3.27E-43)
            if (r5 == r0) goto L3f
            r0 = 241(0xf1, float:3.38E-43)
            if (r5 == r0) goto L3c
            r0 = 248(0xf8, float:3.48E-43)
            if (r5 == r0) goto L39
            r0 = 1200(0x4b0, float:1.682E-42)
            if (r5 == r0) goto L36
            r0 = 244(0xf4, float:3.42E-43)
            if (r5 == r0) goto L39
            r0 = 245(0xf5, float:3.43E-43)
            if (r5 == r0) goto L39
            switch(r5) {
                case 235: goto L33;
                case 236: goto L30;
                case 237: goto L2d;
                default: goto L2a;
            }
        L2a:
            pr2.f r0 = pr2.f.f330208e
            goto L47
        L2d:
            pr2.f r0 = pr2.f.f330210g
            goto L47
        L30:
            pr2.f r0 = pr2.f.f330211h
            goto L47
        L33:
            pr2.f r0 = pr2.f.f330209f
            goto L47
        L36:
            pr2.f r0 = pr2.f.f330216p
            goto L47
        L39:
            pr2.f r0 = pr2.f.f330217q
            goto L47
        L3c:
            pr2.f r0 = pr2.f.f330214n
            goto L47
        L3f:
            pr2.f r0 = pr2.f.f330213m
            goto L47
        L42:
            pr2.f r0 = pr2.f.f330212i
            goto L47
        L45:
            pr2.f r0 = pr2.f.f330215o
        L47:
            com.tencent.pigeon.flutter_voip.VoIPFlutterApi r1 = sr2.b0.f358302e
            if (r1 == 0) goto L57
            rd5.u0 r2 = rd5.t0.f344539d
            sr2.j r3 = new sr2.j
            r3.<init>(r1, r0, r8)
            rd5.t0 r2 = (rd5.t0) r2
            r2.B(r3)
        L57:
            super.F(r5, r6, r7, r8)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "onError "
            r7.<init>(r8)
            r7.append(r5)
            java.lang.String r5 = ", "
            r7.append(r5)
            r7.append(r6)
            java.lang.String r5 = r7.toString()
            r6 = 0
            java.lang.String r7 = "MicroMsg.FlutterVoipMgr"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rr2.m.F(int, java.lang.String, int, java.lang.String):void");
    }

    public final boolean F0(boolean z16, di5.l miniOk) {
        Window window;
        o.g(miniOk, "miniOk");
        if (!i0(true)) {
            miniOk.invoke(Boolean.FALSE);
            return false;
        }
        Activity activity = this.B1;
        View decorView = (activity == null || (window = activity.getWindow()) == null) ? null : window.getDecorView();
        xh1.m.a(this.B1, false);
        ((t0) t0.f344539d).B(new j(this, z16, decorView, miniOk));
        return true;
    }

    public final void G0() {
        p1 p1Var;
        pd4.a aVar;
        if (this.f166336r) {
            return;
        }
        if (this.f166337s) {
            l();
        } else {
            p();
        }
        if (!v.fa().f166578e || !this.f166337s || (p1Var = this.f166323f) == null || (aVar = p1Var.f381089c) == null || true == ((rd4.a) aVar).f344459a) {
            return;
        }
        m0(10);
        u0(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x016a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean H0(android.app.Activity r11) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rr2.m.H0(android.app.Activity):boolean");
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void I(boolean z16) throws Resources.NotFoundException {
        sr2.b0.f358301d.l(pr2.b.f330195h);
        m2.o("MicroMsg.Voip.NewVoipMgr", "onShutDown", new Object[0]);
        o0 o0Var = this.f166322e;
        if (o0Var == null) {
            m2.s("MicroMsg.Voip.NewVoipMgr", "shutdown when startVoIP() didn't get called", null);
        } else {
            String string = nd4.n0.h(o0Var.f310485a) ? a3.f181960a.getString(R.string.kaa, o0(x8.H1(this.B))) : this.f166336r ? a3.f181960a.getString(R.string.ka4) : a3.f181960a.getString(R.string.ka2);
            String str = "voip_content_video";
            if (this.f166336r || nd4.n0.h(this.f166322e.f310485a)) {
                String strH1 = this.f166334q.h1();
                if (this.f166337s) {
                    int i16 = i8.f183483g2;
                } else {
                    int i17 = i8.f183483g2;
                    str = "voip_content_voice";
                }
                c2.d(strH1, str, this.f166336r ? 1 : 0, 6, string);
            } else if (!this.f166336r && z16) {
                String strH12 = this.f166334q.h1();
                if (this.f166337s) {
                    int i18 = i8.f183483g2;
                } else {
                    int i19 = i8.f183483g2;
                    str = "voip_content_voice";
                }
                c2.d(strH12, str, this.f166336r ? 1 : 0, 6, string);
            }
            ((m0) this.f166321d).d();
            this.f166329n = nd4.n0.h(this.f166322e.f310485a);
            if (f0()) {
                this.f166342x = 4106;
            } else {
                C0(4106);
                k0();
            }
            v.fa().k();
            if (!this.Q) {
                nd4.d0.j(v.fa().m(), v.fa().n(), !this.f166336r ? 1 : 0, 4);
                this.Q = true;
            }
        }
        m2.j("MicroMsg.FlutterVoipMgr", "onShutdown withTip:" + z16, null);
    }

    public final void I0(boolean z16) {
        m0(z16 ? 2 : 1);
        m0 m0Var = (m0) this.f166321d;
        m0Var.getClass();
        if (z16) {
            i1 i1Var = v.fa().f166574a.f166394a.A;
            if (i1Var.f166545b != null) {
                if (i1Var.B == 1) {
                    v2protocal v2protocalVar = i1Var.f166547d.f166478x;
                    v2protocalVar.N = v2protocalVar.OpenSLEnableMute();
                    nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "seenli, opensl enableMute, audioRecorderErrorCode=" + i1Var.f166547d.f166478x.N);
                } else {
                    i1Var.f166545b.n(true);
                    m2.j("MicroMsg.Voip.VoipDeviceHandler", "qipeng, enableMute.", null);
                }
            }
            v.fa().O(9, true);
            v.fa().P(true);
        } else {
            i1 i1Var2 = v.fa().f166574a.f166394a.A;
            if (i1Var2.f166545b != null) {
                if (i1Var2.B == 1) {
                    v2protocal v2protocalVar2 = i1Var2.f166547d.f166478x;
                    v2protocalVar2.N = v2protocalVar2.OpenSLDisableMute();
                    nd4.d0.c("MicroMsg.Voip.VoipDeviceHandler", "seenli, opensl disableMute, audioRecorderErrorCode=" + i1Var2.f166547d.f166478x.N);
                } else {
                    i1Var2.f166545b.n(false);
                    m2.j("MicroMsg.Voip.VoipDeviceHandler", "qipeng, disableMute.", null);
                }
            }
            v.fa().O(8, true);
            v.fa().P(false);
        }
        m0Var.f310477y = z16;
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[3];
        objArr[0] = 2;
        objArr[1] = 0;
        objArr[2] = Integer.valueOf(z16 ? 2 : 1);
        g0Var.c(11080, objArr);
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void S() throws Resources.NotFoundException {
        r0 r0Var;
        m2.j("MicroMsg.Voip.NewVoipMgr", "onConnected", null);
        C0(4102);
        this.B = x8.i1();
        this.G = System.currentTimeMillis();
        if (this.f166323f != null) {
            if (v.aa().f269430j) {
                v.fa().f166574a.o(true);
            } else {
                v.fa().f166574a.o(false);
            }
        }
        v.aa().f269438r = System.currentTimeMillis();
        g0(3);
        this.f166346z = true;
        i2 i2VarFa = v.fa();
        long j16 = this.B;
        i2VarFa.f166595v = j16;
        boolean z16 = this.f166337s;
        boolean z17 = this.f166336r;
        String str = this.f166331p;
        j1.u().d().x(y2.USERINFO_VOIP_STATUS_PUSH_BOOLEAN, Boolean.FALSE);
        j1.u().d().x(y2.USERINFO_VOIP_STATUS_VIDEO_MODE_BOOLEAN, Boolean.valueOf(z16));
        j1.u().d().x(y2.USERINFO_VOIP_STATUS_OUT_CALL_BOOLEAN, Boolean.valueOf(z17));
        j1.u().d().x(y2.USERINFO_VOIP_STATUS_BEFORE_TIME_LONG, Long.valueOf(j16));
        j1.u().d().x(y2.USERINFO_VOIP_STATUS_TO_USER_STRING, str);
        j1.u().d().i(true);
        if (this.f166324g != null) {
            this.f166324g.j5(this.B);
        }
        boolean zQ = v.fa().f166574a.f166394a.q();
        boolean zR = v.fa().f166574a.f166394a.r();
        if (this.f166337s && this.f166336r && !zR && !zQ) {
            v.fa().O(1, true);
        }
        if (!this.f166337s) {
            v.fa().O(1, false);
        }
        if (!nd4.n0.g(this.f166322e.f310485a)) {
            g0.INSTANCE.c(11080, 1, 0, 0);
        }
        x8.L1(a3.f181960a, true);
        i2 i2VarFa2 = v.fa();
        int i16 = v.fa().f166574a.f166394a.f166478x.f166782J;
        e3 e3Var = i2VarFa2.f166574a;
        e3Var.getClass();
        if (i16 > 0) {
            e3.F = i16;
        }
        d3 d3Var = new d3(e3Var);
        e3Var.f166408o = d3Var;
        a3.f181960a.registerReceiver(d3Var, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        nd4.d.b();
        de5.c cVar = e3Var.f166397d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        de5.c cVar2 = e3Var.f166398e;
        if (cVar2 != null) {
            cVar2.cancel(false);
        }
        de5.c cVar3 = e3Var.f166399f;
        if (cVar3 != null) {
            cVar3.cancel(false);
        }
        e3Var.f166405l = new com.tencent.mm.plugin.voip.model.a3(e3Var);
        e3Var.f166406m = new z2(e3Var);
        e3Var.f166407n = new com.tencent.mm.plugin.voip.model.y2(e3Var);
        u0 u0Var = t0.f344539d;
        com.tencent.mm.plugin.voip.model.a3 a3Var = e3Var.f166405l;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        e3Var.f166397d = ((t0) u0Var).e(a3Var, 0L, timeUnit.toMillis(e3.F));
        e3Var.f166398e = ((t0) t0.f344539d).e(e3Var.f166406m, 0L, timeUnit.toMillis(3));
        e3Var.f166399f = ((t0) t0.f344539d).e(e3Var.f166407n, 0L, timeUnit.toMillis(10));
        b2.a().d();
        b2.a().b(this);
        int iM = v.fa().m();
        m2.j("MicroMsg.VoipBeautyPerfStat", "setRoomId:" + iM, null);
        l0.f166661a = iM;
        u uVar = u.f279538a;
        u.f279544g = System.currentTimeMillis();
        de5.c cVar4 = this.V;
        if (cVar4 != null) {
            cVar4.cancel(false);
        }
        this.V = ((t0) t0.f344539d).d(new d0$$c(), 0L, 10000L);
        if (!nd4.n0.g(this.f166322e.f310485a) && (r0Var = this.A) != null && r0Var.f284104a == 2) {
            y0();
        }
        m2.j("MicroMsg.FlutterVoipMgr", "onConnected", null);
        sr2.b0 b0Var = sr2.b0.f358301d;
        int iM2 = v.fa().m();
        VoIPFlutterApi voIPFlutterApi = sr2.b0.f358302e;
        if (voIPFlutterApi != null) {
            voIPFlutterApi.onConnected(iM2, new sr2.h(iM2));
        }
        if (((m0) this.f166321d).f310477y) {
            I0(true);
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void X() throws Resources.NotFoundException {
        String str;
        m2.j("MicroMsg.Voip.NewVoipMgr", "onReject", null);
        fd4.f.f227957a.d();
        C0(4099);
        String strH1 = this.f166334q.h1();
        if (this.f166337s) {
            int i16 = i8.f183483g2;
            str = "voip_content_video";
        } else {
            int i17 = i8.f183483g2;
            str = "voip_content_voice";
        }
        boolean z16 = this.f166336r;
        c2.d(strH1, str, z16 ? 1 : 0, 6, a3.f181960a.getString(R.string.kai));
        k0();
        if (this.f166324g instanceof tr2.e) {
            return;
        }
        sr2.b0.f358301d.l(pr2.b.f330193f);
    }

    @Override // com.tencent.mm.plugin.voip.model.d0
    public void k0() {
        super.k0();
        this.C1 = true;
    }

    @Override // com.tencent.mm.plugin.voip.model.d0
    public void n0() {
        m2.j("MicroMsg.FlutterVoipMgr", "finish: activity=" + this.B1, null);
        if (this.B1 == null) {
            ((a10.a) ((x) n0.c(x.class))).aa(this.f348749s1);
        }
        sr2.b0.f358301d.f();
        this.E1.dead();
        this.f348756z1 = null;
        this.A1 = null;
        super.n0();
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void onRoomReady() throws Resources.NotFoundException {
        m2.j("MicroMsg.Voip.NewVoipMgr", "onRoomReady", null);
        if (this.f166344y && v.fa().m() != 0) {
            this.f166344y = false;
            A0();
        }
        if (this.f166336r) {
            C0(4097);
        }
        jd4.q.f279496a.a(Integer.valueOf(v.fa().m()), Long.valueOf(v.fa().n()), this.f166331p, Boolean.valueOf(this.f166336r));
        u uVar = u.f279538a;
        long jM = v.fa().m();
        long jN = v.fa().n();
        u.f279539b = jM;
        u.f279540c = jN;
        Integer numValueOf = Integer.valueOf(v.fa().m());
        Long lValueOf = Long.valueOf(v.fa().n());
        t tVar = ((m0) this.f166321d).f310478z;
        if (tVar != null && numValueOf != null) {
            tVar.f279536g = numValueOf.intValue();
            if (lValueOf != null) {
                tVar.f279537h = lValueOf.longValue();
            }
        }
        this.f166346z = true;
        this.f166338t = v.fa().m();
        this.f166339u = v.fa().n();
        this.f166340v = v.fa().o();
        g0(1);
        j0.p(v.fa().z());
        long j16 = this.f166339u;
        m2.j("MiroMsg.proc.VoipTracker", "#markVoipStart: " + j16, null);
        ((q0) ((co4.q) n0.c(co4.q.class))).fa().putLong("voip-start-" + j16, System.currentTimeMillis());
        lf3.g gVar = d0.f166319r1;
        if (gVar != null) {
            ((p4) gVar).b(Long.valueOf(this.f166339u));
        }
        ((kb0.m) ((n80.n) n0.c(n80.n.class))).ma(String.valueOf(this.f166339u), this.f166336r ? 1 : 2, this.f166340v == 0 ? 1 : 2, 1);
        this.f348750t1 = v.fa().m();
        this.f348751u1 = v.fa().n();
        m2.j("MicroMsg.FlutterVoipMgr", "onRoomReady, roomId:" + this.f348750t1 + ", roomKey:" + this.f348751u1, null);
        v.fa().getClass();
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void y(int i16) {
        if (this.f166324g != null) {
            this.f166324g.y(i16);
        }
        id4.b bVarAa = v.aa();
        if (i16 > 0) {
            bVarAa.f269428h = i16;
        } else {
            bVarAa.getClass();
        }
    }

    @Override // com.tencent.mm.plugin.voip.model.l3
    public void z(boolean z16) {
        if (this.f166324g != null) {
            this.f166324g.z(z16);
        }
        sr2.b0.f358301d.n(z16 ? pr2.g.f330226n : pr2.g.f330227o, null);
    }
}
