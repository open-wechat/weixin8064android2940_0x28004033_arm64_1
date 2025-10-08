package of1;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import cf1.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import dz0.w6;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import pp2.f5;
import urgen.ur_2BA9.UR_882D;
import wt.a0;
import wt.h0;
import yt.j2;
import yt.k2;

/* loaded from: classes9.dex */
public class j extends UIComponent implements p {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f319269d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f319270e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f319271f;

    /* renamed from: g, reason: collision with root package name */
    public jf1.b f319272g;

    /* renamed from: h, reason: collision with root package name */
    public jf1.b f319273h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f319274i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f319275m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f319276n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f319277o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f319278p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f319279q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f319269d = oh5.h.a(f.f319265d);
        this.f319270e = oh5.h.a(a.f319260d);
        oh5.h.a(new i(activity));
        this.f319271f = oh5.h.a(b.f319261d);
        oh5.h.a(new g(activity));
    }

    public static final void C3(Continuation continuation, boolean z16) {
        try {
            continuation.resumeWith(Result.m311constructorimpl(Boolean.valueOf(z16)));
        } catch (Exception e16) {
            m2.n("MicroMsg.BizAudioFloatBallAnimationUIC", e16, "exitWithAnimation exception", new Object[0]);
        }
    }

    public final void B3() {
        if (!this.f319277o && ((e0) ((k2) n0.c(k2.class))).ma()) {
            ((e0) ((k2) n0.c(k2.class))).getClass();
            do5.m mVarC = if1.h.f269747a.c();
            if (mVarC != null) {
                ((do5.n) mVarC).stop();
            }
        }
    }

    @Override // of1.p
    public void D0(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f319273h = listener;
    }

    public final a0 D3() {
        return (a0) ((oh5.n) this.f319270e).getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean E3() {
        /*
            r8 = this;
            oh5.g r0 = r8.f319271f
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r1 = 0
            if (r0 != 0) goto La9
            java.lang.Class<s00.x0> r0 = s00.x0.class
            bv4.m r2 = bv4.n0.c(r0)
            s00.x0 r2 = (s00.x0) r2
            com.tencent.mm.feature.finder.live.v4 r2 = (com.tencent.mm.feature.finder.live.v4) r2
            r2.getClass()
            com.tencent.mm.plugin.finder.live.view.k0 r2 = qb2.nc.f334687d
            r3 = 0
            if (r2 == 0) goto L28
            android.content.Context r2 = r2.getContext()
            goto L29
        L28:
            r2 = r3
        L29:
            boolean r4 = r2 instanceof android.app.Activity
            if (r4 == 0) goto L30
            android.app.Activity r2 = (android.app.Activity) r2
            goto L31
        L30:
            r2 = r3
        L31:
            if (r2 == 0) goto La9
            int r4 = r2.getTaskId()
            boolean r2 = r2.isFinishing()
            if (r2 != 0) goto L59
            java.lang.Class<yt.i2> r5 = yt.i2.class
            bv4.m r5 = bv4.n0.c(r5)
            yt.i2 r5 = (yt.i2) r5
            ht.f r5 = (ht.f) r5
            java.lang.Integer r5 = r5.f264723e
            r6 = 1
            if (r5 != 0) goto L4d
            goto L55
        L4d:
            int r5 = r5.intValue()
            if (r5 != r4) goto L55
            r5 = r6
            goto L56
        L55:
            r5 = r1
        L56:
            if (r5 == 0) goto L59
            goto L5a
        L59:
            r6 = r1
        L5a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "needAddFloatBallWhenExit finderLiveId: "
            r5.<init>(r7)
            r5.append(r4)
            java.lang.String r4 = ", finderLiveActFinish: "
            r5.append(r4)
            r5.append(r2)
            java.lang.String r2 = ", sameTask: "
            r5.append(r2)
            r5.append(r6)
            java.lang.String r2 = r5.toString()
            java.lang.String r4 = "MicroMsg.BizAudioFloatBallAnimationUIC"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r2, r3)
            if (r6 == 0) goto La9
            bv4.m r0 = bv4.n0.c(r0)
            s00.x0 r0 = (s00.x0) r0
            com.tencent.mm.feature.finder.live.v4 r0 = (com.tencent.mm.feature.finder.live.v4) r0
            boolean r0 = r0.Ce()
            if (r0 == 0) goto La9
            java.lang.String r0 = "needAddFloatBallWhenExit false for visitor living and stop"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r0, r3)
            java.lang.Class<wt.z> r0 = wt.z.class
            bv4.m r0 = bv4.n0.c(r0)
            wt.z r0 = (wt.z) r0
            vt.b r0 = (vt.b) r0
            wt.a0 r0 = r0.fa()
            if (r0 == 0) goto La8
            r2 = 3
            wt.a0.r0(r0, r1, r3, r2, r3)
        La8:
            return r1
        La9:
            wt.a0 r0 = r8.D3()
            if (r0 == 0) goto Lb3
            bi1.a0 r0 = (bi1.a0) r0
            boolean r1 = r0.f16240t
        Lb3:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: of1.j.E3():boolean");
    }

    public final void F3() {
        if (this.f319276n) {
            return;
        }
        j2 j2VarFa = ((e0) ((k2) n0.c(k2.class))).fa();
        if (kotlin.jvm.internal.o.b(((cf1.a0) j2VarFa).f23300e, getIntent().getStringExtra("session_id"))) {
            UR_882D.UR_57FF(((do5.i) if1.h.f269747a.b()).getCppPointer());
        }
        this.f319276n = true;
    }

    public final void G3() {
        boolean zB = kotlin.jvm.internal.o.b(((cf1.a0) ((e0) ((k2) n0.c(k2.class))).fa()).f23300e, getIntent().getStringExtra("session_id"));
        boolean zE3 = E3();
        m2.j("MicroMsg.BizAudioFloatBallAnimationUIC", "tryShowBizAudioFloatBall exitNotAddFloatBall: " + this.f319278p + ", canAddFloatBall: " + zE3 + ", isSessionValid: " + zB, null);
        if (this.f319278p || !zB || ((w6) ((f5) n0.c(f5.class))).Oe()) {
            B3();
            return;
        }
        if (!zE3) {
            a0 a0VarD3 = D3();
            if (a0VarD3 != null) {
                ((bi1.a0) a0VarD3).f16238r = true;
            }
            UR_882D.UR_A990(((do5.i) if1.h.f269747a.b()).getCppPointer());
            B3();
            return;
        }
        a0 a0VarD32 = D3();
        if (a0VarD32 != null) {
            ((bi1.a0) a0VarD32).f16238r = true;
        }
        a0 a0VarD33 = D3();
        if (a0VarD33 != null) {
            ((bi1.a0) a0VarD33).m2();
        }
        UR_882D.UR_A990(((do5.i) if1.h.f269747a.b()).getCppPointer());
    }

    @Override // of1.p
    public void M1(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f319273h = null;
    }

    @Override // of1.p
    public void c1(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f319272g = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0179  */
    @Override // of1.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object d(boolean r11, boolean r12, kotlin.coroutines.Continuation r13) {
        /*
            Method dump skipped, instructions count: 396
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: of1.j.d(boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // of1.p
    public void m3(jf1.b listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f319272g = listener;
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        this.f319274i = true;
        h0 h0Var = (h0) ((oh5.n) this.f319269d).getValue();
        if (h0Var != null) {
            ((xh1.k) h0Var).c(getActivity().getIntent(), getActivity().getWindow().getDecorView(), null, new h(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        G3();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        this.f319276n = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        if (!this.f319274i) {
            F3();
        }
        if (xh1.m.g(getIntent())) {
            xh1.m.a(getActivity(), false);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        super.onStart();
        this.f319279q = false;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        super.onStop();
        if (this.f319279q) {
            G3();
        }
    }
}
