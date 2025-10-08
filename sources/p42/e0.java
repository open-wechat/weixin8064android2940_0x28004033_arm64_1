package p42;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.extension.reddot.render.RenderView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import oe2.o1;
import oe2.p1;
import oe2.z3;

/* loaded from: classes9.dex */
public abstract class e0 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public o0 f324245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RenderView f324246e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(RenderView renderView, Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f324246e = renderView;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.zc5 a(p42.t r8) {
        /*
            r7 = this;
            java.lang.String r0 = "renderNodeType"
            kotlin.jvm.internal.o.g(r8, r0)
            p42.o0 r0 = r7.getSplit()
            java.util.ArrayList r0 = r0.f324321b
            java.util.Iterator r0 = r0.iterator()
        L10:
            boolean r1 = r0.hasNext()
            r2 = 0
            if (r1 == 0) goto Lc5
            java.lang.Object r1 = r0.next()
            p42.v r1 = (p42.v) r1
            int r3 = r8.ordinal()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L92
            if (r3 == r4) goto L63
            r6 = 2
            if (r3 != r6) goto L5d
            wq4.zc5 r3 = r1.f324349a
            wq4.xc5 r3 = r3.f415926e
            if (r3 == 0) goto L3e
            wq4.p50 r3 = r3.f414209f
            if (r3 == 0) goto L3e
            wq4.ua5 r3 = r3.f407096f
            if (r3 == 0) goto L3e
            wq4.wo3 r3 = r3.f411446e
            if (r3 == 0) goto L3e
            java.lang.String r2 = r3.f413578d
        L3e:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 == 0) goto Lc0
            wq4.zc5 r2 = r1.f324349a
            wq4.xc5 r2 = r2.f415926e
            if (r2 == 0) goto L55
            wq4.p50 r2 = r2.f414209f
            if (r2 == 0) goto L55
            wq4.ua5 r2 = r2.f407096f
            if (r2 == 0) goto L55
            int r2 = r2.f411445d
            goto L56
        L55:
            r2 = r5
        L56:
            if (r2 <= 0) goto L5a
            goto Lc0
        L5a:
            r4 = r5
            goto Lc0
        L5d:
            oh5.j r8 = new oh5.j
            r8.<init>()
            throw r8
        L63:
            wq4.zc5 r3 = r1.f324349a
            wq4.xc5 r3 = r3.f415926e
            if (r3 == 0) goto L77
            wq4.p50 r3 = r3.f414208e
            if (r3 == 0) goto L77
            wq4.ua5 r3 = r3.f407096f
            if (r3 == 0) goto L77
            wq4.wo3 r3 = r3.f411446e
            if (r3 == 0) goto L77
            java.lang.String r2 = r3.f413578d
        L77:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 == 0) goto Lc0
            wq4.zc5 r2 = r1.f324349a
            wq4.xc5 r2 = r2.f415926e
            if (r2 == 0) goto L8e
            wq4.p50 r2 = r2.f414208e
            if (r2 == 0) goto L8e
            wq4.ua5 r2 = r2.f407096f
            if (r2 == 0) goto L8e
            int r2 = r2.f411445d
            goto L8f
        L8e:
            r2 = r5
        L8f:
            if (r2 <= 0) goto L5a
            goto Lc0
        L92:
            wq4.zc5 r3 = r1.f324349a
            wq4.xc5 r3 = r3.f415926e
            if (r3 == 0) goto La6
            wq4.p50 r3 = r3.f414207d
            if (r3 == 0) goto La6
            wq4.ua5 r3 = r3.f407096f
            if (r3 == 0) goto La6
            wq4.wo3 r3 = r3.f411446e
            if (r3 == 0) goto La6
            java.lang.String r2 = r3.f413578d
        La6:
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.K0(r2)
            if (r2 == 0) goto Lc0
            wq4.zc5 r2 = r1.f324349a
            wq4.xc5 r2 = r2.f415926e
            if (r2 == 0) goto Lbd
            wq4.p50 r2 = r2.f414207d
            if (r2 == 0) goto Lbd
            wq4.ua5 r2 = r2.f407096f
            if (r2 == 0) goto Lbd
            int r2 = r2.f411445d
            goto Lbe
        Lbd:
            r2 = r5
        Lbe:
            if (r2 <= 0) goto L5a
        Lc0:
            if (r4 == 0) goto L10
            wq4.zc5 r8 = r1.f324349a
            return r8
        Lc5:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.e0.a(p42.t):wq4.zc5");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00c7 A[LOOP:0: B:27:0x00c5->B:28:0x00c7, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00e8 A[LOOP:1: B:31:0x00e8->B:58:0x01b4, LOOP_START, PHI: r4 r8 r11
  0x00e8: PHI (r4v8 int) = (r4v7 int), (r4v11 int) binds: [B:30:0x00e6, B:58:0x01b4] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r8v7 com.tencent.mm.smiley.q0[]) = (r8v6 com.tencent.mm.smiley.q0[]), (r8v14 com.tencent.mm.smiley.q0[]) binds: [B:30:0x00e6, B:58:0x01b4] A[DONT_GENERATE, DONT_INLINE]
  0x00e8: PHI (r11v3 java.lang.String) = (r11v0 java.lang.String), (r11v4 java.lang.String) binds: [B:30:0x00e6, B:58:0x01b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String b(p42.v r20, android.widget.TextView r21, wq4.p50 r22, p42.y r23, float r24) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.e0.b(p42.v, android.widget.TextView, wq4.p50, p42.y, float):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0021 A[PHI: r3
  0x0021: PHI (r3v2 java.lang.String) = (r3v1 java.lang.String), (r3v10 java.lang.String) binds: [B:16:0x001e, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int c(wq4.wc5 r3, int r4) {
        /*
            r2 = this;
            boolean r0 = com.tencent.mm.ui.oj.C()
            java.lang.String r1 = ""
            if (r0 == 0) goto L1a
            if (r3 == 0) goto L11
            java.lang.String r0 = r3.f413291e
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r1 = r0
            goto L22
        L11:
            if (r3 == 0) goto L16
            java.lang.String r3 = r3.f413290d
            goto L17
        L16:
            r3 = 0
        L17:
            if (r3 != 0) goto L21
            goto L22
        L1a:
            if (r3 == 0) goto L22
            java.lang.String r3 = r3.f413290d
            if (r3 != 0) goto L21
            goto L22
        L21:
            r1 = r3
        L22:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r3 != 0) goto L35
            r3 = 0
            java.lang.String r0 = "#"
            boolean r3 = wk5.i0.w(r1, r0, r3)
            if (r3 != 0) goto L35
            java.lang.String r1 = r0.concat(r1)
        L35:
            boolean r3 = com.tencent.mm.sdk.platformtools.x8.K0(r1)
            if (r3 == 0) goto L3c
            goto L54
        L3c:
            int r3 = android.graphics.Color.parseColor(r1)
            int r4 = android.graphics.Color.blue(r3)
            int r0 = android.graphics.Color.green(r3)
            int r1 = android.graphics.Color.red(r3)
            int r3 = android.graphics.Color.alpha(r3)
            int r4 = android.graphics.Color.argb(r4, r3, r1, r0)
        L54:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: p42.e0.c(wq4.wc5, int):int");
    }

    public final oh5.l d(int i16) {
        int iA = i16 == 1 ? -2 : (int) (s65.x.a(getContext(), 11.1f) * is4.a.q(getContext()));
        return new oh5.l(Integer.valueOf(iA), Integer.valueOf(iA));
    }

    public final void e(ImageView imageView, String url, int i16) {
        kotlin.jvm.internal.o.g(imageView, "imageView");
        kotlin.jvm.internal.o.g(url, "url");
        if (x8.K0(url)) {
            imageView.setImageResource(i16 == 1 ? R.drawable.b8i : R.raw.finder_live_icon);
            return;
        }
        s sVar = s.f324339a;
        p1 p1Var = p1.f319052a;
        gj0.c cVarB = p1Var.e().b(new z3(url, f40.f119622f), p1Var.h(o1.f319036r));
        RenderView renderView = this.f324246e;
        sVar.q(cVarB, renderView.g(), renderView.getCtrlInfo(), renderView.getShowInfo(), url);
        cVarB.c(imageView);
    }

    public final void f(ViewGroup container, View redDotView) {
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(redDotView, "redDotView");
        container.setClipToPadding(false);
        ViewGroup.LayoutParams layoutParams = redDotView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        if (layoutParams2.topMargin < 0) {
            container.setPadding(container.getPaddingLeft(), -layoutParams2.topMargin, container.getPaddingRight(), container.getPaddingBottom());
        }
        if (layoutParams2.getMarginStart() < 0) {
            container.setPadding(-layoutParams2.getMarginStart(), container.getPaddingTop(), container.getPaddingRight(), container.getPaddingBottom());
        }
        if (layoutParams2.getMarginEnd() < 0) {
            container.setPadding(container.getPaddingLeft(), container.getPaddingTop(), -layoutParams2.getMarginEnd(), container.getPaddingBottom());
        }
        if (layoutParams2.bottomMargin < 0) {
            container.setPadding(container.getPaddingLeft(), container.getPaddingTop(), container.getPaddingRight(), -layoutParams2.bottomMargin);
        }
    }

    public final void g(FrameLayout.LayoutParams layoutParam, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(layoutParam, "layoutParam");
        layoutParam.bottomMargin = 0;
        layoutParam.topMargin = 0;
        layoutParam.setMarginStart(0);
        layoutParam.setMarginEnd(0);
        if (i16 != 0) {
            if (i16 == 1) {
                layoutParam.gravity = 8388659;
                int i19 = i17 + i18;
                layoutParam.topMargin = i19;
                layoutParam.setMarginStart(i19);
                return;
            }
            if (i16 != 2) {
                if (i16 == 3) {
                    layoutParam.gravity = 8388691;
                    layoutParam.bottomMargin = i17 - i18;
                    layoutParam.setMarginStart(i17 + i18);
                    return;
                } else if (i16 == 4) {
                    layoutParam.gravity = 8388693;
                    layoutParam.bottomMargin = i17 - i18;
                    layoutParam.setMarginEnd(i17 + i18);
                    return;
                } else if (i16 == 6) {
                    layoutParam.gravity = 8388629;
                    layoutParam.setMarginEnd(i17 + i18);
                    return;
                } else {
                    if (i16 != 7) {
                        return;
                    }
                    layoutParam.gravity = 8388627;
                    layoutParam.setMarginStart(i17 + i18);
                    return;
                }
            }
        }
        layoutParam.gravity = 8388661;
        int i26 = i17 + i18;
        layoutParam.topMargin = i26;
        layoutParam.setMarginEnd(i26);
    }

    public final o0 getSplit() {
        o0 o0Var = this.f324245d;
        if (o0Var != null) {
            return o0Var;
        }
        kotlin.jvm.internal.o.o("split");
        throw null;
    }

    public final void setSplit(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<set-?>");
        this.f324245d = o0Var;
    }
}
