package f74;

import android.content.Context;
import android.os.Bundle;
import gf5.jx;
import gf5.kb0;
import gf5.nb0;
import gf5.vc0;
import gf5.xc0;
import gf5.yc0;
import java.util.List;
import urgen.ur_2BA9.UR_882D;
import urgen.ur_2BA9.UR_C8FE;
import vj.e9;
import vj.ka;
import vj.r9;

/* loaded from: classes9.dex */
public final class f implements vj.n6 {

    /* renamed from: a */
    public final oh5.g f226680a = oh5.h.a(e.f226659d);

    /* renamed from: b */
    public final oh5.g f226681b = oh5.h.a(d.f226645d);

    @Override // vj.n6
    public e9 A() {
        return null;
    }

    public final yt.k2 B() {
        return (yt.k2) ((oh5.n) this.f226680a).getValue();
    }

    @Override // vj.n6
    public int a() {
        ((cf1.e0) B()).getClass();
        return (int) if1.h.f269747a.c().h();
    }

    @Override // vj.n6
    public float b() {
        ((cf1.e0) B()).getClass();
        return if1.h.f269747a.c().b();
    }

    @Override // vj.n6
    public ka c() {
        return ((cf1.e0) B()).da();
    }

    @Override // vj.n6
    public void d(float f16) {
        ((cf1.e0) B()).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAudioServicesImpl", "setPlayRate " + f16, null);
        UR_C8FE.UR_A1B1(((do5.n) if1.h.f269747a.c()).getCppPointer(), f16);
    }

    @Override // vj.n6
    public boolean e(String id6) {
        kotlin.jvm.internal.o.g(id6, "id");
        return ((cf1.e0) B()).ya(id6);
    }

    @Override // vj.n6
    public String f(int i16) {
        kb0 kb0VarR0;
        cf1.e0 e0Var = (cf1.e0) B();
        e0Var.getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (!e0Var.ga() || (kb0VarR0 = ((do5.n) mVarC).r0()) == null) {
            return null;
        }
        return kb0VarR0.b();
    }

    @Override // vj.n6
    public do5.v g() {
        ((cf1.e0) B()).getClass();
        return (do5.v) ((oh5.n) if1.h.f269750d).getValue();
    }

    @Override // vj.n6
    public int getDuration() {
        ((cf1.e0) B()).getClass();
        return (int) if1.h.f269747a.c().g();
    }

    @Override // vj.n6
    public r9 getType() {
        return r9.f383294e;
    }

    @Override // vj.n6
    public do5.j h() {
        ((cf1.e0) B()).getClass();
        return (do5.j) ((oh5.n) if1.h.f269751e).getValue();
    }

    @Override // vj.n6
    public kb0 i() {
        ((cf1.e0) B()).getClass();
        return ((do5.n) if1.h.f269747a.c()).r0();
    }

    @Override // vj.n6
    public boolean isAvailable() {
        return ((cf1.e0) B()).ga();
    }

    @Override // vj.n6
    public int j() {
        ((cf1.e0) B()).getClass();
        return (int) if1.h.f269747a.c().j();
    }

    @Override // vj.n6
    public void k(String taskId, kb0 item, x74.e ext) {
        kotlin.jvm.internal.o.g(taskId, "taskId");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(ext, "ext");
        cf1.e0 e0Var = (cf1.e0) B();
        e0Var.getClass();
        List listC = ph5.b0.c(item);
        if (ext.f421297c == 0) {
            com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.BizAudioServicesImpl", "play with fromScene 0", new Object[0]);
        }
        ah0.v.V(new cf1.b0(listC, ext, e0Var));
    }

    @Override // vj.n6
    public void l(String listenId, x74.e ext) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        kotlin.jvm.internal.o.g(ext, "ext");
        cf1.e0 e0Var = (cf1.e0) B();
        e0Var.getClass();
        ah0.v.V(new cf1.d0(listenId, ext, e0Var));
    }

    /* JADX WARN: Removed duplicated region for block: B:74:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0089 A[EDGE_INSN: B:92:0x0089->B:93:0x008a BREAK  A[LOOP:0: B:83:0x0065->B:87:0x0072]] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x008d  */
    @Override // vj.n6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m(vj.r9 r7, java.lang.String r8, gf5.fz r9, java.lang.String r10) {
        /*
            r6 = this;
            oh5.g r0 = r6.f226681b
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 != 0) goto L12
            return r1
        L12:
            vj.r9 r0 = vj.r9.f383294e
            r2 = 1
            if (r7 != r0) goto L18
            return r2
        L18:
            if (r8 != 0) goto L1f
            if (r9 != 0) goto L1f
            if (r10 != 0) goto L1f
            return r1
        L1f:
            if (r9 == 0) goto L2e
            byte[] r7 = r9.toByteArray()
            java.lang.String r0 = ""
            boolean r7 = urgen.ur_2BA9.UR_5405.UR_9DEB(r0, r7)
            if (r7 == 0) goto L2e
            return r2
        L2e:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "isValidListenId "
            r7.<init>(r0)
            r7.append(r8)
            java.lang.String r7 = r7.toString()
            java.lang.String r0 = "TingFlutterPluginHelperImpl"
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r7, r3)
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r8)
            if (r7 == 0) goto L4b
        L49:
            r7 = r1
            goto L8e
        L4b:
            if (r8 == 0) goto L89
            r7 = 10
            wk5.a.a(r7)
            int r0 = r8.length()
            if (r0 == 0) goto L89
            if (r0 == r2) goto L75
            char r4 = r8.charAt(r1)
            r5 = 45
            if (r4 != r5) goto L64
            r4 = r2
            goto L65
        L64:
            r4 = r1
        L65:
            if (r4 >= r0) goto L80
            char r5 = r8.charAt(r4)
            int r5 = java.lang.Character.digit(r5, r7)
            if (r5 >= 0) goto L72
            goto L89
        L72:
            int r4 = r4 + 1
            goto L65
        L75:
            char r0 = r8.charAt(r1)
            int r0 = java.lang.Character.digit(r0, r7)
            if (r0 >= 0) goto L80
            goto L89
        L80:
            java.math.BigInteger r0 = new java.math.BigInteger
            wk5.a.a(r7)
            r0.<init>(r8, r7)
            goto L8a
        L89:
            r0 = r3
        L8a:
            if (r0 != 0) goto L8d
            goto L49
        L8d:
            r7 = r2
        L8e:
            if (r7 == 0) goto La0
            kotlin.jvm.internal.o.d(r8)
            if (r9 == 0) goto L99
            byte[] r3 = r9.toByteArray()
        L99:
            boolean r7 = urgen.ur_2BA9.UR_5405.UR_9DEB(r8, r3)
            if (r7 == 0) goto La0
            return r2
        La0:
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.K0(r10)
            if (r7 != 0) goto Lb0
            kotlin.jvm.internal.o.d(r10)
            boolean r7 = urgen.ur_2BA9.UR_5405.UR_CF6C(r10)
            if (r7 == 0) goto Lb0
            return r2
        Lb0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.f.m(vj.r9, java.lang.String, gf5.fz, java.lang.String):boolean");
    }

    @Override // vj.n6
    public void n(boolean z16) {
        if (z16) {
            ((cf1.e0) B()).getClass();
            UR_882D.UR_A990(((do5.i) if1.h.f269747a.b()).getCppPointer());
        } else {
            ((cf1.e0) B()).getClass();
            UR_882D.UR_57FF(((do5.i) if1.h.f269747a.b()).getCppPointer());
        }
    }

    @Override // vj.n6
    public boolean next() {
        ((cf1.e0) B()).getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (mVarC == null) {
            return false;
        }
        UR_C8FE.UR_D25D(((do5.n) mVarC).getCppPointer());
        return true;
    }

    @Override // vj.n6
    public void o(Context context, boolean z16, kb0 kb0Var, x74.e eVar, jx jxVar, Bundle bundle, vc0 enterScene, vj.a aVar, Boolean bool, di5.a aVar2) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(enterScene, "enterScene");
        cf1.a0 a0Var = (cf1.a0) ((cf1.e0) B()).fa();
        StringBuilder sb6 = new StringBuilder("goToBizAudioPlayerActivity play: ");
        sb6.append(z16);
        sb6.append(", withFloatBall: ");
        sb6.append(eVar != null ? Boolean.valueOf(eVar.f421298d) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizAudioRouter", sb6.toString(), null);
        if (kb0Var != null && kb0Var.d() != null && !x74.l.n(kb0Var.d().f240146e)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BizAudioRouter", "goToBizAudioPlayerActivity not support listenType, title: %s, listenId: %s", u4.j(kb0Var), kb0Var.d().getListenId());
            return;
        }
        if (eVar != null) {
            eVar.f421310p = kb0Var != null ? kb0Var.b() : null;
        }
        kotlinx.coroutines.l.d(a0Var, null, null, new cf1.w(a0Var, kb0Var, eVar, context, enterScene, bool, aVar, bundle, z16, null, jxVar, aVar2, null), 3, null);
    }

    @Override // vj.n6
    public void p(boolean z16) {
    }

    @Override // vj.n6
    public boolean pause() {
        ((cf1.e0) B()).getClass();
        ((do5.n) if1.h.f269747a.c()).o0();
        return true;
    }

    @Override // vj.n6
    public boolean q(String str) {
        return ((cf1.e0) B()).sa(str);
    }

    @Override // vj.n6
    public void r(boolean z16) {
        ((cf1.e0) B()).getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (mVarC != null) {
            UR_C8FE.UR_51AB(((do5.n) mVarC).getCppPointer(), z16, true);
        }
    }

    @Override // vj.n6
    public boolean resume() {
        cf1.e0 e0Var = (cf1.e0) B();
        e0Var.getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (!e0Var.ma()) {
            return false;
        }
        ((do5.n) mVarC).Z0();
        return true;
    }

    @Override // vj.n6
    public void s(jx categoryItem) {
        kotlin.jvm.internal.o.g(categoryItem, "categoryItem");
        ((cf1.e0) B()).getClass();
        do5.n nVar = (do5.n) if1.h.f269747a.c();
        do5.a aVarJ0 = nVar.j0();
        yc0 yc0VarG0 = aVarJ0 != null ? ((do5.c) aVarJ0).g0() : null;
        if (yc0VarG0 == null || !kotlin.jvm.internal.o.b(yc0VarG0.b().b().c(), categoryItem.c())) {
            return;
        }
        String strC = categoryItem.c();
        kotlin.jvm.internal.o.f(strC, "getCategoryId(...)");
        if (strC.length() > 0) {
            UR_C8FE.UR_1B62(nVar.getCppPointer());
        }
    }

    @Override // vj.n6
    public boolean seekTo(long j16) {
        ((cf1.e0) B()).getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (mVarC == null) {
            return false;
        }
        ((do5.n) mVarC).c1(j16);
        return true;
    }

    @Override // vj.n6
    public boolean stop() {
        ((cf1.e0) B()).getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (mVarC == null) {
            return false;
        }
        ((do5.n) mVarC).stop();
        return true;
    }

    @Override // vj.n6
    public void t(int i16) {
        ((cf1.e0) B()).getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (mVarC != null) {
            UR_C8FE.UR_E81E(((do5.n) mVarC).getCppPointer(), i16, true);
        }
    }

    @Override // vj.n6
    public boolean u() {
        return ((cf1.e0) B()).ma();
    }

    @Override // vj.n6
    public void v(kb0 kb0Var, List list, jx jxVar, nb0 nb0Var, x74.e ext) {
        kotlin.jvm.internal.o.g(ext, "ext");
        ((cf1.e0) B()).Ba(kb0Var, list, jxVar, nb0Var, ext);
    }

    /* JADX WARN: Removed duplicated region for block: B:185:0x0148  */
    @Override // vj.n6
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public org.json.JSONObject w(gf5.kb0 r7, float r8) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f74.f.w(gf5.kb0, float):org.json.JSONObject");
    }

    @Override // vj.n6
    public Context x() {
        ((cf1.e0) B()).getClass();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return context;
    }

    @Override // vj.n6
    public xc0 y() {
        B().getClass();
        return null;
    }

    @Override // vj.n6
    public boolean z() {
        ((cf1.e0) B()).getClass();
        do5.m mVarC = if1.h.f269747a.c();
        if (mVarC == null) {
            return false;
        }
        ((do5.n) mVarC).G0();
        return true;
    }
}
