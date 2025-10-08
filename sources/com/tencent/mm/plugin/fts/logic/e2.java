package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.autogen.events.ActivateEvent;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class e2 extends es2.b implements s53.z {

    /* renamed from: e */
    public es2.y f129293e;

    /* renamed from: f */
    public es2.y f129294f;

    /* renamed from: g */
    public es2.v f129295g;

    /* renamed from: h */
    public ls2.f f129296h;

    /* renamed from: i */
    public boolean f129297i = false;

    /* renamed from: m */
    public final IListener f129298m;

    /* renamed from: n */
    public final IListener f129299n;

    /* renamed from: o */
    public final IListener f129300o;

    /* renamed from: p */
    public final IListener f129301p;

    /* renamed from: q */
    public final e4 f129302q;

    /* renamed from: r */
    public final fs2.m f129303r;

    public e2() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f129298m = new IListener<RevokeNativeMsgEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.logic.FTS5SearchMessageLogic$1
            public FTS5SearchMessageLogic$1(final androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = 690552614;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RevokeNativeMsgEvent revokeNativeMsgEvent = (RevokeNativeMsgEvent) iEvent;
                if (!(revokeNativeMsgEvent instanceof RevokeNativeMsgEvent)) {
                    return false;
                }
                e2 e2Var = this.f129241d;
                ((com.tencent.mm.plugin.fts.t) e2Var.f129293e).b(65576, new s1(e2Var, revokeNativeMsgEvent.f52061g.f212741a));
                return false;
            }
        };
        this.f129299n = new IListener<RevokeMsgEvent>(b0Var2) { // from class: com.tencent.mm.plugin.fts.logic.FTS5SearchMessageLogic$2
            {
                this.__eventId = 675629679;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
                if (!(revokeMsgEvent instanceof RevokeMsgEvent)) {
                    return false;
                }
                e2 e2Var = this.f129242d;
                ((com.tencent.mm.plugin.fts.t) e2Var.f129293e).b(65576, new s1(e2Var, revokeMsgEvent.f52060g.f212649a));
                return false;
            }
        };
        this.f129300o = new FTS5SearchMessageLogic$3(this, b0Var2);
        this.f129301p = new IListener<ActivateEvent>(b0Var2) { // from class: com.tencent.mm.plugin.fts.logic.FTS5SearchMessageLogic$4
            {
                this.__eventId = -1435144905;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ActivateEvent activateEvent = (ActivateEvent) iEvent;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "backgroundIndexListener %s", Boolean.valueOf(activateEvent.f51310g.f212526a));
                boolean z16 = activateEvent.f51310g.f212526a;
                e2 e2Var = this.f129244d;
                if (z16) {
                    e2Var.f129302q.d();
                    return false;
                }
                e2Var.f129302q.c(60000L, 60000L);
                return false;
            }
        };
        this.f129302q = new e4(rg0.j1.e().a(), (d4) new o1(this), false);
        this.f129303r = new p1(this);
    }

    public static boolean j(e2 e2Var, u1 u1Var) {
        e2Var.getClass();
        if (u1Var == null || x8.K0(u1Var.f129449b) || x8.K0(u1Var.f129451d) || u1Var.f129449b.contains(",") || u1Var.f129449b.endsWith("@bottle") || com.tencent.mm.storage.d3.F3(u1Var.f129449b) || u1Var.f129449b.contains(",") || u1Var.f129449b.equals("msginfo@fakeuser")) {
            return false;
        }
        int i16 = u1Var.f129452e;
        if (!(i16 == 1 || i16 == 1107296305)) {
            if (!((65535 & i16) == 49)) {
                if (!(i16 == 48)) {
                    if (!(i16 == 47)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0090  */
    @Override // s53.z
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void T0(s53.e0 r7, s53.d0 r8) {
        /*
            r6 = this;
            boolean r7 = vs4.c.f385908d
            if (r7 == 0) goto L5
            return
        L5:
            java.lang.String r7 = r8.f351945b
            java.lang.String r0 = "insert"
            boolean r7 = r7.equals(r0)
            if (r7 == 0) goto Laf
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            r0 = 0
            r1 = r0
        L16:
            java.util.ArrayList r2 = r8.f351946c
            int r3 = r2.size()
            if (r1 >= r3) goto L9a
            java.lang.Object r2 = r2.get(r1)
            com.tencent.mm.storage.i8 r2 = (com.tencent.mm.storage.i8) r2
            if (r2 == 0) goto L90
            java.lang.String r3 = r2.V0()
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 != 0) goto L90
            java.lang.String r3 = r2.j()
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r3 == 0) goto L3b
            goto L90
        L3b:
            java.lang.String r3 = r2.V0()
            java.lang.String r4 = "@bottle"
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L48
            goto L90
        L48:
            java.lang.String r3 = r2.V0()
            boolean r3 = com.tencent.mm.storage.d3.F3(r3)
            if (r3 == 0) goto L53
            goto L90
        L53:
            java.lang.String r3 = r2.V0()
            java.lang.String r4 = ","
            boolean r3 = r3.contains(r4)
            if (r3 == 0) goto L60
            goto L90
        L60:
            int r3 = r2.getType()
            r4 = 1
            if (r3 == r4) goto L83
            int r3 = r2.getType()
            r5 = 1107296305(0x42000031, float:32.000187)
            if (r3 == r5) goto L83
            boolean r3 = r2.n2()
            if (r3 != 0) goto L83
            boolean r3 = r2.O2()
            if (r3 != 0) goto L83
            boolean r3 = r2.F2()
            if (r3 != 0) goto L83
            goto L90
        L83:
            java.lang.String r3 = r2.V0()
            java.lang.String r5 = "msginfo@fakeuser"
            boolean r3 = r3.equals(r5)
            if (r3 == 0) goto L91
        L90:
            r4 = r0
        L91:
            if (r4 == 0) goto L96
            r7.add(r2)
        L96:
            int r1 = r1 + 1
            goto L16
        L9a:
            int r8 = r7.size()
            if (r8 <= 0) goto Laf
            es2.y r8 = r6.f129293e
            com.tencent.mm.plugin.fts.logic.t1 r0 = new com.tencent.mm.plugin.fts.logic.t1
            r0.<init>(r6, r7)
            com.tencent.mm.plugin.fts.t r8 = (com.tencent.mm.plugin.fts.t) r8
            r7 = 65576(0x10028, float:9.1892E-41)
            r8.b(r7, r0)
        Laf:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.logic.e2.T0(s53.e0, s53.d0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0051  */
    @Override // es2.w
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public fs2.c b(fs2.t r5) {
        /*
            r4 = this;
            java.util.HashSet r0 = r5.f233118j
            if (r0 != 0) goto Lb
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r5.f233118j = r0
        Lb:
            java.util.HashSet r0 = r5.f233118j
            java.lang.String r1 = "msginfo@fakeuser"
            r0.add(r1)
            int r0 = r5.f233110b
            r1 = 1
            if (r0 == r1) goto L5d
            r1 = 3
            if (r0 == r1) goto L57
            r1 = 114(0x72, float:1.6E-43)
            if (r0 == r1) goto L51
            r1 = 256(0x100, float:3.59E-43)
            if (r0 == r1) goto L4b
            r1 = 770(0x302, float:1.079E-42)
            if (r0 == r1) goto L51
            r1 = 772(0x304, float:1.082E-42)
            if (r0 == r1) goto L45
            r1 = 10
            if (r0 == r1) goto L3f
            r1 = 11
            if (r0 == r1) goto L39
            com.tencent.mm.plugin.fts.logic.c2 r0 = new com.tencent.mm.plugin.fts.logic.c2
            r0.<init>(r4, r5)
            goto L85
        L39:
            com.tencent.mm.plugin.fts.logic.w1 r0 = new com.tencent.mm.plugin.fts.logic.w1
            r0.<init>(r4, r5)
            goto L85
        L3f:
            com.tencent.mm.plugin.fts.logic.b2 r0 = new com.tencent.mm.plugin.fts.logic.b2
            r0.<init>(r4, r5)
            goto L85
        L45:
            com.tencent.mm.plugin.fts.logic.v1 r0 = new com.tencent.mm.plugin.fts.logic.v1
            r0.<init>(r4, r5)
            goto L85
        L4b:
            com.tencent.mm.plugin.fts.logic.d2 r0 = new com.tencent.mm.plugin.fts.logic.d2
            r0.<init>(r4, r5)
            goto L85
        L51:
            com.tencent.mm.plugin.fts.logic.a2 r0 = new com.tencent.mm.plugin.fts.logic.a2
            r0.<init>(r4, r5)
            goto L85
        L57:
            com.tencent.mm.plugin.fts.logic.x1 r0 = new com.tencent.mm.plugin.fts.logic.x1
            r0.<init>(r4, r5)
            goto L85
        L5d:
            es2.o r0 = es2.p.f223686b
            long r1 = r0.f223683d
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "MicroMsg.FTS.FTS5SearchMessageLogic"
            java.lang.String r3 = "total message count %d"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r3, r1)
            long r0 = r0.f223683d
            r2 = 1000000(0xf4240, double:4.940656E-318)
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L80
            com.tencent.mm.plugin.fts.logic.z1 r0 = new com.tencent.mm.plugin.fts.logic.z1
            r0.<init>(r4, r5)
            goto L85
        L80:
            com.tencent.mm.plugin.fts.logic.c2 r0 = new com.tencent.mm.plugin.fts.logic.c2
            r0.<init>(r4, r5)
        L85:
            es2.y r5 = r4.f129294f
            r1 = -65536(0xffffffffffff0000, float:NaN)
            com.tencent.mm.plugin.fts.t r5 = (com.tencent.mm.plugin.fts.t) r5
            r5.b(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.logic.e2.b(fs2.t):fs2.c");
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchMessageLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "Create Success!", null);
        this.f129296h = (ls2.f) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(4);
        this.f129293e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        this.f129294f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129184e;
        this.f129295g = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ma();
        this.f129301p.alive();
        this.f129300o.alive();
        this.f129299n.alive();
        this.f129298m.alive();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().s0(this, null);
        ((com.tencent.mm.plugin.fts.t) this.f129293e).b(131112, new r1(this, null));
        return true;
    }

    @Override // es2.b
    public boolean i() {
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().cb(this);
        this.f129301p.dead();
        this.f129300o.dead();
        this.f129299n.dead();
        this.f129298m.dead();
        this.f129296h = null;
        this.f129293e = null;
        this.f129294f = null;
        this.f129302q.d();
        return true;
    }

    public void k(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchMessageLogic", "triggerBuildMessageIndex %s %s", Boolean.valueOf(this.f129297i), Integer.valueOf(i16));
        if (this.f129297i) {
            return;
        }
        this.f129297i = true;
        es2.y yVar = this.f129293e;
        if (yVar != null) {
            ((com.tencent.mm.plugin.fts.t) yVar).b(131112, new q1(this, null));
        }
    }
}
