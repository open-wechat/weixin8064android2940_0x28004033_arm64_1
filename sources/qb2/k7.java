package qb2;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes2.dex */
public final class k7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f334565d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f334566e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f334567f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Intent f334568g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f334569h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k7(k4 k4Var, Context context, kotlin.jvm.internal.h0 h0Var, Intent intent, String str) {
        super(1);
        this.f334565d = k4Var;
        this.f334566e = context;
        this.f334567f = h0Var;
        this.f334568g = intent;
        this.f334569h = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            r12.booleanValue()
            qb2.k4 r12 = r11.f334565d
            com.tencent.mm.live.api.LiveConfig r12 = r12.d()
            r0 = 0
            java.lang.String r1 = "Finder.LiveJumpChecker"
            if (r12 == 0) goto Ld6
            long r2 = r12.f64540e
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            qb2.f8 r3 = qb2.f8.f334356a
            kotlin.jvm.internal.h0 r4 = r11.f334567f
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L50
            tb2.e r2 = tb2.e.f363001m
            if (r2 == 0) goto L3a
            java.lang.Class<zd2.x0> r7 = zd2.x0.class
            androidx.lifecycle.c1 r2 = r2.a(r7)
            zd2.x0 r2 = (zd2.x0) r2
            wq4.jp1 r2 = r2.f444317q
            if (r2 == 0) goto L3a
            long r7 = r12.f64540e
            long r9 = r2.getLong(r6)
            int r12 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r12 != 0) goto L3a
            r12 = r5
            goto L3b
        L3a:
            r12 = r6
        L3b:
            if (r12 == 0) goto L50
            android.content.Context r12 = r11.f334566e
            qb2.k4 r5 = r11.f334565d
            java.lang.Object r0 = r4.f292782d
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            android.content.Intent r8 = r11.f334568g
            java.lang.String r7 = ""
            r4 = r12
            r3.g(r4, r5, r6, r7, r8)
            goto Ldb
        L50:
            java.lang.Class<s00.x0> r12 = s00.x0.class
            bv4.m r2 = bv4.n0.c(r12)
            s00.x0 r2 = (s00.x0) r2
            com.tencent.mm.feature.finder.live.v4 r2 = (com.tencent.mm.feature.finder.live.v4) r2
            boolean r2 = r2.Ce()
            android.content.Context r7 = r11.f334566e
            if (r2 == 0) goto La6
            android.content.Intent r12 = r11.f334568g
            if (r12 == 0) goto L6f
            java.lang.String r2 = "KEY_PARAMS_POST_CREATE_LIVE"
            boolean r12 = r12.hasExtra(r2)
            if (r12 != r5) goto L6f
            goto L70
        L6f:
            r5 = r6
        L70:
            if (r5 == 0) goto L84
            android.content.Context r12 = r11.f334566e
            qb2.k4 r5 = r11.f334565d
            java.lang.Object r0 = r4.f292782d
            r6 = r0
            java.lang.String r6 = (java.lang.String) r6
            java.lang.String r7 = r11.f334569h
            android.content.Intent r8 = r11.f334568g
            r4 = r12
            r3.g(r4, r5, r6, r7, r8)
            goto Ldb
        L84:
            android.content.res.Resources r12 = r7.getResources()
            r2 = 2131761838(0x7f101aae, float:1.9154736E38)
            java.lang.String r12 = r12.getString(r2)
            android.widget.Toast r12 = tw4.u7.makeText(r7, r12, r6)
            r12.show()
            android.content.res.Resources r12 = r7.getResources()
            java.lang.String r12 = r12.getString(r2)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r12, r0)
            goto Ldb
        La6:
            bv4.m r12 = bv4.n0.c(r12)
            s00.x0 r12 = (s00.x0) r12
            com.tencent.mm.feature.finder.live.v4 r12 = (com.tencent.mm.feature.finder.live.v4) r12
            boolean r12 = r12.Xd()
            if (r12 == 0) goto Ldb
            android.content.res.Resources r12 = r7.getResources()
            r2 = 2131763455(0x7f1020ff, float:1.9158016E38)
            java.lang.String r12 = r12.getString(r2)
            android.widget.Toast r12 = tw4.u7.makeText(r7, r12, r6)
            r12.show()
            android.content.res.Resources r12 = r7.getResources()
            java.lang.String r12 = r12.getString(r2)
            java.lang.String r12 = java.lang.String.valueOf(r12)
            com.tencent.mm.sdk.platformtools.m2.j(r1, r12, r0)
            goto Ldb
        Ld6:
            java.lang.String r12 = "jumpAnchorLiveUI Fail! liveConfig == null !!!"
            com.tencent.mm.sdk.platformtools.m2.s(r1, r12, r0)
        Ldb:
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: qb2.k7.invoke(java.lang.Object):java.lang.Object");
    }
}
