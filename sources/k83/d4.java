package k83;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.modeltalkroom.VideoGroupMember;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes13.dex */
public final class d4 implements com.tencent.mm.plugin.multitalk.model.z, com.tencent.mm.plugin.multitalk.model.b0 {

    /* renamed from: d */
    public q3 f287347d;

    /* renamed from: e */
    public com.tencent.mm.plugin.voip.ui.e f287348e;

    /* renamed from: f */
    public Intent f287349f;

    /* renamed from: g */
    public boolean f287350g;

    /* renamed from: h */
    public com.tencent.mm.sdk.platformtools.e4 f287351h;

    /* renamed from: m */
    public boolean f287353m;

    /* renamed from: p */
    public com.tencent.mm.sdk.platformtools.q3 f287356p;

    /* renamed from: i */
    public int f287352i = 1;

    /* renamed from: n */
    public long f287354n = -1;

    /* renamed from: o */
    public ArrayList f287355o = new ArrayList();

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void B5(String str) {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void C() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void N0() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void Z(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void b(int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0092  */
    @Override // com.tencent.mm.plugin.multitalk.model.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b4() {
        /*
            r8 = this;
            com.tencent.mm.plugin.multitalk.model.v0 r0 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            boolean r0 = r0.B()
            if (r0 == 0) goto L16
            com.tencent.mm.sdk.platformtools.q3 r0 = r8.f287356p
            if (r0 == 0) goto L16
            k83.y3 r1 = new k83.y3
            r1.<init>(r8)
            r0.post(r1)
        L16:
            com.tencent.mm.sdk.platformtools.q3 r0 = r8.f287356p
            if (r0 == 0) goto L22
            k83.z3 r1 = new k83.z3
            r1.<init>(r8)
            r0.post(r1)
        L22:
            com.tencent.mm.plugin.multitalk.model.v0 r0 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            boolean r0 = r0.y()
            if (r0 == 0) goto L33
            com.tencent.mm.plugin.multitalk.model.v0 r0 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            r0.T()
        L33:
            long r0 = java.lang.System.currentTimeMillis()
            com.tencent.mm.plugin.multitalk.model.v0 r2 = com.tencent.mm.plugin.multitalk.model.e3.sa()
            com.tencent.mm.modeltalkroom.MultiTalkGroup r3 = r2.f141370t
            java.lang.String r3 = r3.f67482d
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 == 0) goto L49
            com.tencent.mm.modeltalkroom.MultiTalkGroup r3 = r2.f141370t
            java.lang.String r3 = r3.f67483e
        L49:
            com.tencent.mm.modeltalkroom.MultiTalkGroup r3 = r2.f141370t
            java.lang.String r3 = r3.f67484f
            boolean r3 = r2.w(r3)
            com.tencent.mm.modeltalkroom.MultiTalkGroup r4 = r2.f141370t
            com.tencent.mm.plugin.multitalk.model.o2.b(r4)
            com.tencent.mm.modeltalkroom.MultiTalkGroup r2 = r2.f141370t
            java.lang.String r2 = r2.f67484f
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            if (r3 == 0) goto L67
            com.tencent.mm.plugin.multitalk.ilinkservice.i4 r2 = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE
            java.util.List r2 = r2.y()
        L67:
            java.lang.String r3 = nt0.w1.s()
            boolean r2 = r2.contains(r3)
            r3 = 0
            if (r2 != 0) goto L75
            r8.f287353m = r3
            goto L8b
        L75:
            long r4 = r8.f287354n
            r6 = -1
            int r6 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r6 == 0) goto L86
            long r4 = r0 - r4
            r6 = 5000(0x1388, double:2.4703E-320)
            int r4 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r4 >= 0) goto L86
            goto L90
        L86:
            r3 = 1
            r8.f287353m = r3
            r8.f287354n = r0
        L8b:
            r8.i(r2)
            boolean r3 = r8.f287353m
        L90:
            if (r3 != 0) goto L95
            r8.k()
        L95:
            r8.l()
            com.tencent.mm.plugin.multitalk.model.s0 r0 = com.tencent.mm.plugin.multitalk.model.e3.aa()
            com.tencent.mm.plugin.multitalk.model.r2 r1 = r0.f141316m
            if (r1 == 0) goto Lb3
            boolean r1 = r0.c()
            if (r1 == 0) goto Lb3
            boolean r1 = r0.b()
            if (r1 == 0) goto Lb3
            boolean r1 = r0.f141321r
            if (r1 == 0) goto Lb3
            r0.g()
        Lb3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.d4.b4():void");
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public com.tencent.mm.plugin.multitalk.model.a0 c(String wxUserName) {
        kotlin.jvm.internal.o.g(wxUserName, "wxUserName");
        q3 q3Var = this.f287347d;
        if (q3Var != null) {
            if (TextUtils.isEmpty(q3Var.getF141535m()) || kotlin.jvm.internal.o.b(q3Var.getF141535m(), wxUserName)) {
                return q3Var;
            }
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public void d() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void d5(e4 e4Var, e4 e4Var2) {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.b0
    public com.tencent.mm.plugin.multitalk.model.a0 e(int i16) {
        return null;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void f() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void f0(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public boolean f4() {
        return com.tencent.mm.plugin.multitalk.model.e3.aa().c();
    }

    public final void g(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkSmallWindow", "dismiss now.. isFinish: %b, smallView: %s", Boolean.valueOf(z16), this.f287347d);
        q3 q3Var = this.f287347d;
        if (q3Var != null) {
            if (z16) {
                ad4.b.f2556a.i2(q3Var);
            }
            q3 q3Var2 = this.f287347d;
            if (q3Var2 != null) {
                q3Var2.setOnClickListener(null);
            }
            q3 q3Var3 = this.f287347d;
            if (q3Var3 != null) {
                q3Var3.j();
            }
            this.f287347d = null;
            com.tencent.mm.plugin.multitalk.model.e3.sa().C = null;
            com.tencent.mm.plugin.multitalk.model.e3.aa().f141314h = null;
        } else if (z16) {
            ad4.b.f2556a.a0();
        }
        com.tencent.mm.plugin.multitalk.model.e3.sa().q().h(this);
    }

    public final void h(Intent intent, boolean z16) throws Resources.NotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkSmallWindow", "mini now..", null);
        if (this.f287347d != null) {
            g(false);
        }
        if (this.f287347d == null) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f287347d = new q3(context);
            this.f287350g = false;
        }
        q3 q3Var = this.f287347d;
        if (q3Var != null) {
            boolean zC = com.tencent.mm.plugin.multitalk.model.e3.aa().c();
            n1 n1Var = q3Var.f287584m;
            if (n1Var != null) {
                n1Var.f287525f = zC;
                n1Var.a(n1Var.f287526g, zC);
            }
        }
        q3 q3Var2 = this.f287347d;
        if (q3Var2 != null) {
            boolean z17 = com.tencent.mm.plugin.multitalk.model.e3.sa().f141352e;
            n1 n1Var2 = q3Var2.f287584m;
            if (n1Var2 != null) {
                n1Var2.f287526g = z17;
                n1Var2.a(z17, n1Var2.f287525f);
            }
        }
        this.f287356p = new com.tencent.mm.sdk.platformtools.q3();
        com.tencent.mm.plugin.multitalk.model.e3.sa().C = this;
        com.tencent.mm.plugin.multitalk.model.e3.aa().f141314h = this;
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f287351h;
        if (e4Var != null) {
            e4Var.d();
        }
        q3 q3Var3 = this.f287347d;
        if (q3Var3 != null) {
            q3Var3.setOnClickListener(new t3(intent, this));
        }
        ad4.c cVar = ad4.b.f2556a;
        cVar.g2(8, true, this.f287347d, 3L);
        cVar.F1();
        com.tencent.mm.plugin.multitalk.model.e3.fa().f141330b = null;
        this.f287352i = 1;
        n(false);
        com.tencent.mm.plugin.voip.ui.e eVar = this.f287348e;
        kotlin.jvm.internal.o.d(eVar);
        eVar.c(intent, this.f287347d);
        com.tencent.mm.plugin.multitalk.model.p3 p3VarQ = com.tencent.mm.plugin.multitalk.model.e3.sa().q();
        kotlin.jvm.internal.o.d(p3VarQ);
        p3VarQ.g(0, "");
        p3VarQ.e(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(boolean r4) {
        /*
            r3 = this;
            k83.q3 r0 = r3.f287347d
            if (r0 == 0) goto L47
            boolean r1 = r3.f287350g
            if (r1 != 0) goto L47
            if (r4 != 0) goto L27
            r1 = 0
            if (r0 == 0) goto L15
            boolean r0 = r0.getHasShowDeviceStatus()
            r2 = 1
            if (r0 != r2) goto L15
            goto L16
        L15:
            r2 = r1
        L16:
            if (r2 == 0) goto L27
            k83.q3 r0 = r3.f287347d
            if (r0 != 0) goto L1d
            goto L20
        L1d:
            r0.setHasShowDeviceStatus(r1)
        L20:
            k83.q3 r0 = r3.f287347d
            if (r0 == 0) goto L27
            r0.f()
        L27:
            rd5.u0 r0 = rd5.t0.f344539d
            rd5.t0 r0 = (rd5.t0) r0
            java.lang.String r1 = "showIcon"
            r0.A(r1)
            rd5.u0 r0 = rd5.t0.f344539d
            java.lang.String r2 = "resumeIcon"
            rd5.t0 r0 = (rd5.t0) r0
            r0.A(r2)
            rd5.u0 r0 = rd5.t0.f344539d
            k83.v3 r2 = new k83.v3
            r2.<init>(r3, r4)
            rd5.t0 r0 = (rd5.t0) r0
            r0.h(r2, r1)
        L47:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.d4.i(boolean):void");
    }

    public final void j() {
        if (this.f287347d == null) {
            g(true);
            return;
        }
        this.f287350g = true;
        ((rd5.t0) rd5.t0.f344539d).A("showIcon");
        ((rd5.t0) rd5.t0.f344539d).B(new x3(this));
    }

    public final void k() {
        u1 u1Var;
        Map.Entry entry;
        CopyOnWriteArrayList copyOnWriteArrayList = com.tencent.mm.plugin.multitalk.model.e3.fa().f141330b;
        String str = (copyOnWriteArrayList == null || (entry = (Map.Entry) ph5.n0.X(copyOnWriteArrayList)) == null) ? null : (String) entry.getKey();
        q3 q3Var = this.f287347d;
        boolean z16 = (q3Var != null ? q3Var.getRendererSpeaker() : null) == null;
        q3 q3Var2 = this.f287347d;
        if (kotlin.jvm.internal.o.b(str, q3Var2 != null ? q3Var2.getRendererSpeaker() : null)) {
            q3 q3Var3 = this.f287347d;
            if (q3Var3 != null) {
                u1 u1Var2 = q3Var3.f287583i;
                if (u1Var2 != null) {
                    boolean z17 = x8.f182599a;
                    u1Var2.f287642q = Long.valueOf(SystemClock.elapsedRealtime());
                }
                u1 u1Var3 = q3Var3.f287583i;
                if ((u1Var3 != null && u1Var3.f287637l) || (u1Var = q3Var3.f287583i) == null) {
                    return;
                }
                u1Var.c(q3Var3.getRendererSpeaker());
                return;
            }
            return;
        }
        if (str == null) {
            if (z16) {
                q3 q3Var4 = this.f287347d;
                if (q3Var4 != null) {
                    q3Var4.m(null);
                }
                n(false);
                return;
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            a4 a4Var = new a4(this);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(a4Var, 1000L, false);
            return;
        }
        if (!z16) {
            rd5.u0 u0Var2 = rd5.t0.f344539d;
            b4 b4Var = new b4(this, str);
            rd5.t0 t0Var2 = (rd5.t0) u0Var2;
            t0Var2.getClass();
            t0Var2.z(b4Var, 1000L, false);
            return;
        }
        q3 q3Var5 = this.f287347d;
        if (q3Var5 != null) {
            q3Var5.m(str);
        }
        q3 q3Var6 = this.f287347d;
        if (q3Var6 != null) {
            q3Var6.o(str);
        }
        n(true);
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void k2() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void k3(boolean z16) {
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [boolean] */
    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void k4() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkSmallWindow", "onVideoGroupMemberChange, SubCoreMultiTalk.getMultiTalkManager().getCurrentVideoUserSet().size(): " + com.tencent.mm.plugin.multitalk.model.e3.sa().f141364q.size(), null);
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().y()) {
            if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141364q.size() > com.tencent.mm.plugin.multitalk.model.e3.sa().f141364q.contains(nt0.w1.s())) {
                com.tencent.mm.plugin.multitalk.model.e3.sa().T();
                q3 q3Var = this.f287347d;
                if (q3Var == null || kotlin.jvm.internal.o.b(q3Var.getRendererSpeaker(), "")) {
                    return;
                }
                n(true);
                q3 q3Var2 = this.f287347d;
                if (q3Var2 != null) {
                    q3Var2.p();
                    return;
                }
                return;
            }
            com.tencent.mm.plugin.multitalk.model.e3.sa().W();
            q3 q3Var3 = this.f287347d;
            if (q3Var3 != null) {
                if (kotlin.jvm.internal.o.b(q3Var3.getRendererSpeaker(), "")) {
                    k();
                } else {
                    q3 q3Var4 = this.f287347d;
                    if (q3Var4 != null) {
                        q3Var4.o(q3Var3.getRendererSpeaker());
                    }
                }
            }
            l();
            n(false);
        }
    }

    public final void l() {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        List list = com.tencent.mm.plugin.multitalk.model.e3.sa().f141366r;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                VideoGroupMember videoGroupMember = (VideoGroupMember) it.next();
                if (!kotlin.jvm.internal.o.b(videoGroupMember.f67495e, nt0.w1.s())) {
                    arrayList.add(Integer.valueOf(videoGroupMember.f67494d));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            if (kotlin.jvm.internal.o.b(ph5.n0.V0(this.f287355o), ph5.n0.V0(arrayList))) {
                z16 = true;
            } else {
                this.f287355o = arrayList;
                z16 = false;
            }
            if (z16) {
                return;
            }
            if (this.f287355o.size() == 1) {
                com.tencent.mm.plugin.multitalk.ilinkservice.i4 i4Var = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE;
                Integer num = (Integer) ph5.n0.V(this.f287355o);
                i4Var.getClass();
                i4Var.H(new com.tencent.mm.plugin.multitalk.ilinkservice.h3(i4Var, num, false));
            } else {
                com.tencent.mm.plugin.multitalk.ilinkservice.i4 i4Var2 = com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE;
                ArrayList arrayList2 = this.f287355o;
                i4Var2.getClass();
                i4Var2.H(new com.tencent.mm.plugin.multitalk.ilinkservice.g3(i4Var2, arrayList2, false));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkSmallWindow", "ilink subscribeByUserMids ok, mids:" + arrayList + " and subscribe one is " + this.f287355o, null);
        }
    }

    public final void m(int i16) {
        q3 q3Var = this.f287347d;
        if (q3Var != null) {
            q3Var.setVoicePlayDevice(i16);
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void m3() {
        j();
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0014, code lost:
    
        r1 = 4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(boolean r23) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.d4.n(boolean):void");
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void n1(com.tencent.mm.plugin.multitalk.model.n2 n2Var, com.tencent.mm.plugin.multitalk.model.n2 n2Var2) {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void o() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void s0(int i16, int i17) {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void t2(String str) {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void t5() {
    }

    @Override // com.tencent.mm.plugin.multitalk.model.z
    public void w4() {
    }
}
