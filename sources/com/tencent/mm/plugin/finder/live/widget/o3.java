package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.a21;
import wq4.jp1;
import wq4.jx3;
import wq4.uz1;

/* loaded from: classes9.dex */
public final class o3 {

    /* renamed from: a, reason: collision with root package name */
    public final View f112665a;

    /* renamed from: b, reason: collision with root package name */
    public final el0 f112666b;

    /* renamed from: c, reason: collision with root package name */
    public final String f112667c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f112668d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f112669e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f112670f;

    /* renamed from: g, reason: collision with root package name */
    public final View f112671g;

    /* renamed from: h, reason: collision with root package name */
    public final View f112672h;

    /* renamed from: i, reason: collision with root package name */
    public final ViewGroup f112673i;

    /* renamed from: j, reason: collision with root package name */
    public pp2.k4 f112674j;

    public o3(View root, el0 plugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f112665a = root;
        this.f112666b = plugin;
        this.f112667c = "FinderLiveAfterReplayWidget";
        View viewFindViewById = root.findViewById(R.id.dzc);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f112668d = (ImageView) viewFindViewById;
        View viewFindViewById2 = root.findViewById(R.id.e0i);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f112669e = (TextView) viewFindViewById2;
        View viewFindViewById3 = root.findViewById(R.id.gsh);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f112670f = (TextView) viewFindViewById3;
        View viewFindViewById4 = root.findViewById(R.id.rlh);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f112671g = viewFindViewById4;
        View viewFindViewById5 = root.findViewById(R.id.rli);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f112672h = viewFindViewById5;
        View viewFindViewById6 = viewFindViewById5.findViewById(R.id.s2b);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f112673i = (ViewGroup) viewFindViewById6;
    }

    public static final void a(o3 o3Var, FinderObject finderObject) {
        o3Var.getClass();
        bv4.m mVarC = bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = o3Var.f112665a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        s00.x0.vf((s00.x0) mVarC, context, finderObject, true, null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object b(com.tencent.mm.plugin.finder.live.widget.o3 r24, com.tencent.mm.protocal.protobuf.FinderObject r25, kotlin.coroutines.Continuation r26) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.o3.b(com.tencent.mm.plugin.finder.live.widget.o3, com.tencent.mm.protocal.protobuf.FinderObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(com.tencent.mm.protocal.protobuf.FinderObject r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.tencent.mm.plugin.finder.live.widget.g3
            if (r0 == 0) goto L13
            r0 = r13
            com.tencent.mm.plugin.finder.live.widget.g3 r0 = (com.tencent.mm.plugin.finder.live.widget.g3) r0
            int r1 = r0.f111859g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f111859g = r1
            goto L18
        L13:
            com.tencent.mm.plugin.finder.live.widget.g3 r0 = new com.tencent.mm.plugin.finder.live.widget.g3
            r0.<init>(r11, r13)
        L18:
            r10 = r0
            java.lang.Object r13 = r10.f111857e
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f111859g
            r2 = 1
            if (r1 == 0) goto L34
            if (r1 != r2) goto L2c
            java.lang.Object r12 = r10.f111856d
            com.tencent.mm.plugin.finder.live.widget.o3 r12 = (com.tencent.mm.plugin.finder.live.widget.o3) r12
            kotlin.ResultKt.throwOnFailure(r13)
            goto L6d
        L2c:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L34:
            kotlin.ResultKt.throwOnFailure(r13)
            pp2.k4 r13 = r11.f112674j
            if (r13 != 0) goto L71
            java.lang.Class<pp2.f5> r13 = pp2.f5.class
            bv4.m r13 = bv4.n0.c(r13)
            pp2.f5 r13 = (pp2.f5) r13
            if (r13 == 0) goto L70
            long r3 = r12.getId()
            java.lang.String r12 = r12.getObjectNonceId()
            if (r12 != 0) goto L51
            java.lang.String r12 = ""
        L51:
            r5 = 25
            r6 = 600000(0x927c0, double:2.964394E-318)
            r8 = 0
            com.tencent.mm.plugin.finder.live.widget.h3 r9 = new com.tencent.mm.plugin.finder.live.widget.h3
            r9.<init>(r11)
            r10.f111856d = r11
            r10.f111859g = r2
            r1 = r13
            dz0.w6 r1 = (dz0.w6) r1
            r2 = r3
            r4 = r12
            java.lang.Object r13 = r1.mc(r2, r4, r5, r6, r8, r9, r10)
            if (r13 != r0) goto L6c
            return r0
        L6c:
            r12 = r11
        L6d:
            pp2.k4 r13 = (pp2.k4) r13
            goto L72
        L70:
            r13 = 0
        L71:
            r12 = r11
        L72:
            r12.f112674j = r13
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.o3.c(com.tencent.mm.protocal.protobuf.FinderObject, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void d() {
        pp2.k4 k4Var = this.f112674j;
        boolean z16 = false;
        if (k4Var != null && k4Var.isPlaying()) {
            z16 = true;
        }
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f112667c, "player " + this.f112674j + " paused", null);
            pp2.k4 k4Var2 = this.f112674j;
            if (k4Var2 != null) {
                k4Var2.pause();
            }
        }
    }

    public final void e(a21 a21Var) {
        jp1 jp1Var;
        uz1 uz1Var;
        Long lValueOf = null;
        jp1 jp1Var2 = a21Var != null ? (jp1) a21Var.getCustom(1) : null;
        if (jp1Var2 != null) {
            jp1Var = jp1Var2;
        } else {
            jx3 jx3Var = this.f112666b.X().f355592q;
            jp1Var = jx3Var != null ? (jp1) jx3Var.getCustom(1) : null;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (jp1Var != null && (uz1Var = (uz1) jp1Var.getCustom(44)) != null) {
            lValueOf = Long.valueOf(uz1Var.getLong(12));
        }
        h0Var.f292782d = lValueOf;
        if (jp1Var != null) {
            jp1Var.getInteger(31);
        }
        Long l16 = (Long) h0Var.f292782d;
        if ((l16 != null && l16.longValue() == 0) || h0Var.f292782d == null || this.f112665a.getVisibility() == 0) {
            return;
        }
        el0.D(this.f112666b, kotlinx.coroutines.p1.f293216c, null, new j3(h0Var, jp1Var2, this, a21Var, null), 2, null);
    }

    public final void f() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f112667c, "player " + this.f112674j + " release", null);
        pp2.k4 k4Var = this.f112674j;
        if (k4Var != null) {
            k4Var.c();
        }
        pp2.k4 k4Var2 = this.f112674j;
        if (k4Var2 != null) {
            k4Var2.b();
        }
    }

    public final void g() {
        pp2.k4 k4Var;
        if (this.f112672h.getVisibility() == 0) {
            pp2.k4 k4Var2 = this.f112674j;
            boolean z16 = false;
            if (k4Var2 != null && k4Var2.isPlaying()) {
                z16 = true;
            }
            if (z16 || (k4Var = this.f112674j) == null) {
                return;
            }
            k4Var.play();
        }
    }
}
