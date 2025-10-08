package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.thumbplayer.view.MMTPEffectVideoLayout;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.listview.PullDownListView;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class c2 extends e3 implements PullDownListView.IPullDownCallback {
    public long A1;

    /* renamed from: w1 */
    public boolean f163816w1;

    /* renamed from: x1 */
    public boolean f163817x1;

    /* renamed from: y1 */
    public boolean f163818y1;

    /* renamed from: z1 */
    public boolean f163819z1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(Context context, s44.f1 showParam) {
        super(context, showParam);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(showParam, "showParam");
        O(false);
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public void E() {
        boolean z16 = this.f163819z1;
        FrameLayout frameLayout = this.P;
        if (z16) {
            if (frameLayout != null) {
                frameLayout.setVisibility(0);
            }
        } else if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
        if (!this.f163817x1 || this.f163816w1) {
            super.E();
        }
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public void F() {
        if (!this.f163817x1 || this.f163816w1) {
            J();
            super.F();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void M() {
        /*
            r7 = this;
            r54.h1 r0 = r7.C
            r1 = r0
            r54.e1 r1 = (r54.e1) r1
            r54.m1 r1 = r1.m()
            r54.e1 r0 = (r54.e1) r0
            r54.m1 r0 = r0.m()
            int r0 = r0.ordinal()
            r2 = 0
            r3 = 1
            r4 = 0
            if (r0 == r3) goto Laf
            r5 = 2
            if (r0 == r5) goto L1d
            goto Lc4
        L1d:
            java.lang.String r0 = "context"
            android.content.Context r5 = r7.f163930n
            kotlin.jvm.internal.o.g(r5, r0)
            d05.z r0 = d05.z.f207384a
            boolean r6 = r5 instanceof androidx.appcompat.app.AppCompatActivity
            if (r6 == 0) goto La3
            androidx.appcompat.app.AppCompatActivity r5 = (androidx.appcompat.app.AppCompatActivity) r5
            d05.v r0 = r0.a(r5)
            java.lang.Class<com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC> r5 = com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC.class
            androidx.lifecycle.c1 r0 = r0.a(r5)
            java.lang.String r5 = "get(...)"
            kotlin.jvm.internal.o.f(r0, r5)
            com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC r0 = (com.tencent.mm.plugin.textstatus.ui.card.TextStatusCardFeedUIC) r0
            s44.n0 r5 = r0.C3()
            com.tencent.mm.plugin.textstatus.ui.t1 r0 = r0.B3()
            if (r0 == 0) goto L54
            java.util.ArrayList r0 = r0.getAdapterConvertData()
            if (r0 == 0) goto L54
            java.lang.Object r0 = ph5.n0.Y(r0, r2)
            c75.c r0 = (c75.c) r0
            goto L55
        L54:
            r0 = r4
        L55:
            boolean r6 = r0 instanceof x54.d
            if (r6 == 0) goto L5c
            x54.d r0 = (x54.d) r0
            goto L5d
        L5c:
            r0 = r4
        L5d:
            if (r0 == 0) goto L66
            b64.f r0 = r0.f420878d
            if (r0 == 0) goto L66
            java.lang.String r0 = r0.field_StatusID
            goto L67
        L66:
            r0 = r4
        L67:
            b64.f r6 = r7.A
            if (r6 == 0) goto L6e
            java.lang.String r6 = r6.field_StatusID
            goto L6f
        L6e:
            r6 = r4
        L6f:
            boolean r0 = kotlin.jvm.internal.o.b(r0, r6)
            if (r0 != 0) goto L86
            if (r5 == 0) goto L7c
            int r0 = r5.hashCode()
            goto L7d
        L7c:
            r0 = r2
        L7d:
            int r5 = r7.hashCode()
            if (r0 != r5) goto L84
            goto L86
        L84:
            r0 = r2
            goto L87
        L86:
            r0 = r3
        L87:
            java.util.Objects.toString(r1)
            p64.f r1 = p64.i.a()
            b64.f r5 = r7.A
            if (r5 == 0) goto L96
            e64.o0 r4 = ja0.i0.x(r5, r2, r3, r4)
        L96:
            r1.m(r4)
            if (r0 == 0) goto L9f
            r7.O(r2)
            goto Lc4
        L9f:
            r7.O(r3)
            goto Lc4
        La3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Check failed."
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Laf:
            java.util.Objects.toString(r1)
            p64.f r0 = p64.i.a()
            b64.f r1 = r7.A
            if (r1 == 0) goto Lbe
            e64.o0 r4 = ja0.i0.x(r1, r2, r3, r4)
        Lbe:
            r0.m(r4)
            r7.O(r3)
        Lc4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.c2.M():void");
    }

    public final void N(View view, float f16, float f17, float f18) {
        if (view != null) {
            if (f17 <= f16 && f16 <= 1.0f) {
                float f19 = f18 * f16;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(f19));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/ui/ProfileBackStatusCardView", "setViewAlphaByPercent", "(Landroid/view/View;FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/ProfileBackStatusCardView", "setViewAlphaByPercent", "(Landroid/view/View;FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                return;
            }
            if (f16 < f17) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/textstatus/ui/ProfileBackStatusCardView", "setViewAlphaByPercent", "(Landroid/view/View;FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/textstatus/ui/ProfileBackStatusCardView", "setViewAlphaByPercent", "(Landroid/view/View;FFF)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
    }

    public final void O(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "updateViewsAlpha: canShow=" + z16, null);
        if (z16) {
            i(1.0f, 0.0f, 0.0f);
        } else {
            i(0.0f, 0.0f, 0.0f);
        }
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void a(int i16) {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void c() {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void e(int i16) {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void g() {
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void h(int i16) {
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x0137  */
    @Override // com.tencent.mm.plugin.textstatus.ui.e3, s44.b1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(float r25, float r26, float r27) {
        /*
            Method dump skipped, instructions count: 483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.c2.i(float, float, float):void");
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3, s44.p0
    public void j(String username, b64.f fVar, e64.u0 u0Var) {
        kotlin.jvm.internal.o.g(username, "username");
        this.A = fVar;
        M();
        super.j(username, fVar, u0Var);
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostClose() {
        FrameLayout frameLayout;
        e64.p0 p0Var;
        long jC = nt0.kc.c() - this.A1;
        b64.f fVar = this.A;
        boolean z16 = fVar != null && fVar.L0();
        s44.f1 f1Var = this.f163922d;
        if (z16) {
            MMTPEffectVideoLayout mMTPEffectVideoLayout = this.M;
            oc ocVar = this.Y;
            ocVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLivePlayHandler", "onPostClose", null);
            ocVar.f164225d = false;
            FrameLayout frameLayout2 = this.B;
            if (frameLayout2 != null) {
                frameLayout2.setOnTouchListener(null);
                frameLayout2.setOnLongClickListener(null);
                ocVar.b(mMTPEffectVideoLayout, frameLayout2, false);
            }
        } else if (!f1Var.k(TPMediaCodecProfileLevel.HEVCHighTierLevel62)) {
            String str = this.f163932p;
            if (!(str == null || wk5.n0.K(str))) {
                D();
                o();
                K();
                G();
            }
        }
        y45.r rVar = this.f163940s1;
        if (rVar != null && (p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this.f163930n, 9, e64.p0.class)) != null) {
            if (f1Var.k(TPMediaCodecProfileLevel.HEVCHighTierLevel62)) {
                p0Var.f219297r = nt0.kc.c() - 0;
            } else {
                p0Var.f219297r += jC;
            }
            p0Var.f219298s = rVar.c();
        }
        y45.r rVar2 = this.f163940s1;
        if (rVar2 != null) {
            rVar2.f();
        }
        if (x() && this.f163818y1) {
            iv0.m.g();
        }
        s44.h0 h0VarK = ((r54.e1) this.C).k();
        if ((h0VarK != null && h0VarK.k()) && (frameLayout = this.P) != null) {
            frameLayout.setVisibility(8);
        }
        this.f163817x1 = false;
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPostOpen(boolean z16) {
        y45.r rVar;
        e64.p0 p0Var;
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "onPostOpen", null);
        boolean z17 = false;
        this.f163817x1 = false;
        this.f163816w1 = true;
        this.A1 = nt0.kc.c();
        if (x()) {
            boolean zC = iv0.m.c();
            this.f163818y1 = zC;
            if (zC) {
                iv0.m.f();
            }
        }
        b64.f fVar = this.A;
        if (fVar != null && fVar.L0()) {
            z17 = true;
        }
        if (z17) {
            oc ocVar = this.Y;
            ocVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextStatusLivePlayHandler", "onPostOpen", null);
            ocVar.f164225d = true;
        }
        F();
        y45.r rVar2 = this.f163940s1;
        if (rVar2 != null) {
            rVar2.g();
        }
        if (!this.f163922d.k(TPMediaCodecProfileLevel.HEVCHighTierLevel62) || (rVar = this.f163940s1) == null || (p0Var = (e64.p0) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).ya(this.f163930n, 9, e64.p0.class)) == null) {
            return;
        }
        p0Var.f219297r = nt0.kc.c() - 0;
        p0Var.f219298s = rVar.c();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreClose() {
        this.f163817x1 = true;
        y45.r rVar = this.f163940s1;
        if (rVar != null) {
            rVar.h();
        }
        J();
        Context context = this.f163930n;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((j64.m) zVar.a((AppCompatActivity) context).a(j64.m.class)).B3();
    }

    @Override // com.tencent.mm.ui.widget.listview.PullDownListView.IPullDownCallback
    public void onPreOpen() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, "onPreOpen: ", null);
        this.f163817x1 = true;
        this.f163816w1 = false;
        y45.r rVar = this.f163940s1;
        if (rVar != null) {
            rVar.i();
        }
        J();
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public void p(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        M();
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public void q(y45.r rVar) {
        Context context = this.f163930n;
        if (!(context instanceof MMFragmentActivity) || rVar == null) {
            return;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        rVar.U((MMFragmentActivity) context);
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public void r(y45.r rVar) {
        Context context = this.f163930n;
        if (!(context instanceof MMFragmentActivity) || rVar == null) {
            return;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMFragmentActivity");
        rVar.y4((MMFragmentActivity) context);
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public boolean s() {
        return this.f163922d.k(TPMediaCodecProfileLevel.HEVCHighTierLevel62);
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public int t() {
        int iOrdinal = this.C.m().ordinal();
        return (iOrdinal == 1 || iOrdinal == 2) ? 1 : 2;
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public boolean u(b64.f fVar) {
        boolean zU = super.u(fVar);
        StringBuilder sb6 = new StringBuilder("handleThirdBack: isShowLayoutThirdContainer=");
        sb6.append(zU);
        sb6.append(", ");
        y45.r rVar = this.f163940s1;
        sb6.append(rVar != null ? Integer.valueOf(rVar.hashCode()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(this.f163923e, sb6.toString(), null);
        this.f163819z1 = zU;
        return zU;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0062  */
    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean w() {
        /*
            r7 = this;
            boolean r0 = super.w()
            r1 = 0
            java.lang.String r2 = r7.f163923e
            r3 = 1
            if (r0 == 0) goto L11
            java.lang.String r0 = "isMute: super true"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            return r3
        L11:
            r54.h1 r0 = r7.C
            r54.e1 r0 = (r54.e1) r0
            r54.m1 r0 = r0.m()
            r54.m1 r4 = r54.m1.f342565f
            if (r0 != r4) goto L1e
            return r3
        L1e:
            r0 = 3
            java.lang.Object[] r0 = new java.lang.Object[r0]
            b64.f r4 = r7.A
            if (r4 == 0) goto L2c
            int r4 = r4.field_MediaType
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L2d
        L2c:
            r4 = r1
        L2d:
            r5 = 0
            r0[r5] = r4
            b64.f r4 = r7.A
            if (r4 == 0) goto L37
            java.lang.String r4 = r4.field_MediaUrl
            goto L38
        L37:
            r4 = r1
        L38:
            r0[r3] = r4
            java.lang.String r4 = r7.f163932p
            r6 = 2
            r0[r6] = r4
            java.lang.String r4 = "isNeedPlayVideo  mediaType:%s, field_MediaUrl:%s, username:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r0)
            b64.f r0 = r7.A
            if (r0 == 0) goto L4f
            int r4 = r0.field_MediaType
            if (r4 != r6) goto L4f
            r4 = r3
            goto L50
        L4f:
            r4 = r5
        L50:
            if (r4 != 0) goto L62
            if (r0 == 0) goto L5c
            boolean r0 = r0.L0()
            if (r0 != r3) goto L5c
            r0 = r3
            goto L5d
        L5c:
            r0 = r5
        L5d:
            if (r0 == 0) goto L60
            goto L62
        L60:
            r0 = r5
            goto L63
        L62:
            r0 = r3
        L63:
            if (r0 != 0) goto L66
            return r5
        L66:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "isMute: isInOpen="
            r0.<init>(r4)
            boolean r4 = r7.f163817x1
            r0.append(r4)
            java.lang.String r4 = ", isPostOpen="
            r0.append(r4)
            boolean r4 = r7.f163816w1
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r1)
            boolean r0 = r7.f163816w1
            if (r0 == 0) goto L8e
            boolean r0 = r7.f163817x1
            if (r0 == 0) goto L8d
            goto L8e
        L8d:
            r3 = r5
        L8e:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.ui.c2.w():boolean");
    }

    @Override // com.tencent.mm.plugin.textstatus.ui.e3
    public boolean x() {
        y45.r rVar = this.f163940s1;
        if (rVar != null && rVar.e()) {
            return true;
        }
        b64.f fVar = this.A;
        return fVar != null && fVar.field_MediaType == 2;
    }
}
