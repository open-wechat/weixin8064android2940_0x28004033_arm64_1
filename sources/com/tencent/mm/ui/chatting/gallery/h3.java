package com.tencent.mm.ui.chatting.gallery;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.RedesignVideoPlayerSeekBarWithSeekbarAnimation;
import com.tencent.mm.ui.chatting.gallery.view.OperationLayerWrapper;
import com.tencent.mm.ui.nk;

/* loaded from: classes3.dex */
public final class h3 {

    /* renamed from: a, reason: collision with root package name */
    public final dp.c f188979a;

    /* renamed from: b, reason: collision with root package name */
    public final int f188980b;

    /* renamed from: c, reason: collision with root package name */
    public View f188981c;

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f188982d;

    /* renamed from: e, reason: collision with root package name */
    public u2 f188983e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f188984f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f188985g;

    /* renamed from: h, reason: collision with root package name */
    public t f188986h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f188987i;

    /* renamed from: j, reason: collision with root package name */
    public FrameLayout f188988j;

    public h3(dp.c binding, int i16, View container, di5.a currentVertical) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(binding, "binding");
        kotlin.jvm.internal.o.g(container, "container");
        kotlin.jvm.internal.o.g(currentVertical, "currentVertical");
        this.f188979a = binding;
        this.f188980b = i16;
        this.f188981c = container;
        this.f188982d = currentVertical;
        this.f188985g = oh5.h.a(v2.f189421d);
        h();
    }

    public final Animation a(int i16) {
        AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
        alphaAnimation.setDuration(i16);
        alphaAnimation.setFillAfter(true);
        alphaAnimation.setInterpolator(new AccelerateInterpolator(10.0f));
        return alphaAnimation;
    }

    public final Context b() {
        return this.f188981c.getContext();
    }

    public final boolean c() {
        return ((Boolean) ((oh5.n) this.f188985g).getValue()).booleanValue();
    }

    public final void d(boolean z16) {
        StringBuilder sb6 = new StringBuilder("hideLayer: ");
        u2 u2Var = this.f188983e;
        sb6.append(u2Var != null ? Integer.valueOf(u2Var.f189375a) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", sb6.toString(), null);
        boolean z17 = false;
        this.f188984f = false;
        dp.c cVar = this.f188979a;
        if (z16) {
            OperationLayerWrapper operationLayerWrapper = cVar.f215222g;
            operationLayerWrapper.clearAnimation();
            Animation animationA = a(150);
            animationA.setAnimationListener(new x2(operationLayerWrapper, this));
            operationLayerWrapper.startAnimation(animationA);
            u2 u2Var2 = this.f188983e;
            if (u2Var2 != null && u2Var2.f189377c) {
                z17 = true;
            }
            if (z17 || !c()) {
                FrameLayout frameLayout = cVar.f215217b;
                frameLayout.clearAnimation();
                frameLayout.startAnimation(a(150));
                return;
            }
            return;
        }
        OperationLayerWrapper operationLayerWrapper2 = cVar.f215222g;
        operationLayerWrapper2.clearAnimation();
        operationLayerWrapper2.setAlpha(0.0f);
        operationLayerWrapper2.setVisibility(4);
        operationLayerWrapper2.post(new y2(this));
        u2 u2Var3 = this.f188983e;
        if (u2Var3 != null && u2Var3.f189377c) {
            z17 = true;
        }
        if (z17 || !c()) {
            FrameLayout frameLayout2 = cVar.f215217b;
            frameLayout2.clearAnimation();
            frameLayout2.setAlpha(0.0f);
            frameLayout2.setVisibility(4);
        }
    }

    public final void e(String str) {
        dp.c cVar = this.f188979a;
        LinearLayout linearLayout = cVar.f215227l;
        linearLayout.setElevation(10.0f);
        linearLayout.setVisibility(0);
        linearLayout.setContentDescription(str);
        linearLayout.setOutlineProvider(new z2(this));
        Button button = cVar.f215228m;
        button.setGravity(16);
        TextPaint paint = button.getPaint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(0.8f);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Void f(boolean r4) {
        /*
            r3 = this;
            com.tencent.mm.ui.chatting.gallery.u2 r0 = r3.f188983e
            r1 = 0
            if (r0 == 0) goto Lb
            r2 = 1
            boolean r0 = r0.f189377c
            if (r0 != r2) goto Lb
            goto Lc
        Lb:
            r2 = r1
        Lc:
            r0 = 0
            if (r2 == 0) goto L22
            android.widget.FrameLayout r2 = r3.f188988j
            if (r2 == 0) goto L1c
            if (r4 == 0) goto L16
            goto L18
        L16:
            r1 = 8
        L18:
            r2.setVisibility(r1)
            goto L22
        L1c:
            java.lang.String r4 = "errorTipsOnSeekbarContainer"
            kotlin.jvm.internal.o.o(r4)
            throw r0
        L22:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.h3.f(boolean):java.lang.Void");
    }

    public final void g() throws Resources.NotFoundException {
        int iC = nk.c(b());
        int iH = nk.h(b());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", "setToHorizontal: nav: " + iC + ", status: " + iH, null);
        int iF = is4.a.f(b(), R.dimen.f36550dv);
        int iF2 = is4.a.f(b(), R.dimen.f36543dn);
        dp.c cVar = this.f188979a;
        RedesignVideoPlayerSeekBarWithSeekbarAnimation redesignVideoPlayerSeekBarWithSeekbarAnimation = cVar.f215237v;
        ViewGroup.LayoutParams layoutParams = redesignVideoPlayerSeekBarWithSeekbarAnimation.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iMax = Math.max(iC, iH);
        marginLayoutParams.setMarginStart(iMax);
        marginLayoutParams.setMarginEnd(iMax);
        redesignVideoPlayerSeekBarWithSeekbarAnimation.setLayoutParams(marginLayoutParams);
        int i16 = iF * 2;
        cVar.f215218c.setPadding(iF2, i16, iF2, i16);
        cVar.f215217b.setPadding(iF2, iF, iF2, iF);
    }

    public final void h() throws Resources.NotFoundException {
        int iE = nk.e(b());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", "setToVertical: nav " + iE, null);
        int iF = is4.a.f(b(), R.dimen.f36550dv);
        int i16 = iF * 2;
        dp.c cVar = this.f188979a;
        RedesignVideoPlayerSeekBarWithSeekbarAnimation redesignVideoPlayerSeekBarWithSeekbarAnimation = cVar.f215237v;
        ViewGroup.LayoutParams layoutParams = redesignVideoPlayerSeekBarWithSeekbarAnimation.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginStart(0);
        marginLayoutParams.setMarginEnd(0);
        redesignVideoPlayerSeekBarWithSeekbarAnimation.setLayoutParams(marginLayoutParams);
        cVar.f215218c.setPadding(0, i16, 0, iE + i16);
        cVar.f215217b.setPadding(i16, iF, i16, iF);
    }

    public final Void i(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", "setTransState: " + z16, null);
        dp.c cVar = this.f188979a;
        if (z16) {
            cVar.f215224i.setEnabled(false);
            cVar.f215238w.setAlpha(0.15f);
            cVar.f215236u.setVisibility(8);
        } else {
            cVar.f215224i.setEnabled(true);
            cVar.f215238w.setAlpha(1.0f);
            cVar.f215236u.setVisibility(0);
        }
        return null;
    }

    public final void j(boolean z16) {
        u2 u2Var = this.f188983e;
        boolean z17 = false;
        if (u2Var != null && u2Var.f189384j) {
            StringBuilder sb6 = new StringBuilder("showLayer skip: ");
            u2 u2Var2 = this.f188983e;
            sb6.append(u2Var2 != null ? Integer.valueOf(u2Var2.f189375a) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", sb6.toString(), null);
            return;
        }
        StringBuilder sb7 = new StringBuilder("showLayer: ");
        u2 u2Var3 = this.f188983e;
        sb7.append(u2Var3 != null ? Integer.valueOf(u2Var3.f189375a) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImageGalleryOPLayer", sb7.toString(), null);
        dp.c cVar = this.f188979a;
        if (z16) {
            OperationLayerWrapper operationLayerWrapper = cVar.f215222g;
            operationLayerWrapper.setVisibility(0);
            operationLayerWrapper.clearAnimation();
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
            alphaAnimation.setDuration(150);
            alphaAnimation.setFillAfter(true);
            operationLayerWrapper.startAnimation(alphaAnimation);
            u2 u2Var4 = this.f188983e;
            if (u2Var4 != null && u2Var4.f189377c) {
                z17 = true;
            }
            if (z17 || !c()) {
                FrameLayout frameLayout = cVar.f215217b;
                frameLayout.clearAnimation();
                AlphaAnimation alphaAnimation2 = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation2.setDuration(150);
                alphaAnimation2.setFillAfter(true);
                frameLayout.startAnimation(alphaAnimation2);
            }
        } else {
            OperationLayerWrapper operationLayerWrapper2 = cVar.f215222g;
            operationLayerWrapper2.clearAnimation();
            operationLayerWrapper2.setAlpha(1.0f);
            operationLayerWrapper2.setVisibility(0);
            u2 u2Var5 = this.f188983e;
            if ((u2Var5 != null && u2Var5.f189377c) || !c()) {
                FrameLayout frameLayout2 = cVar.f215217b;
                frameLayout2.clearAnimation();
                frameLayout2.setAlpha(1.0f);
                frameLayout2.setVisibility(0);
            }
        }
        this.f188984f = true;
    }

    public final Void k(Integer num, boolean z16) {
        u2 u2Var = this.f188983e;
        if (u2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ImageGalleryOPLayer", "upImageDownloadState: config is null", null);
            return null;
        }
        dp.c cVar = this.f188979a;
        if (num == null) {
            dp.a aVar = cVar.f215231p;
            aVar.f215203b.setVisibility(0);
            aVar.f215204c.setVisibility(8);
            return null;
        }
        if (!u2Var.f189377c) {
            TextView textView = cVar.f215231p.f215206e;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(num);
            sb6.append('%');
            textView.setText(sb6.toString());
            if (z16) {
                dp.a aVar2 = cVar.f215231p;
                aVar2.f215204c.setVisibility(8);
                LinearLayout linearLayout = aVar2.f215205d;
                linearLayout.setVisibility(0);
                Animation animationA = a(1000);
                animationA.setAnimationListener(new f3(this));
                linearLayout.startAnimation(animationA);
            } else {
                dp.a aVar3 = cVar.f215231p;
                aVar3.f215202a.setVisibility(0);
                aVar3.f215203b.setVisibility(8);
                aVar3.f215204c.setVisibility(0);
                aVar3.f215205d.setVisibility(8);
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Void l(java.lang.Integer r7, boolean r8) {
        /*
            r6 = this;
            com.tencent.mm.ui.chatting.gallery.u2 r0 = r6.f188983e
            r1 = 0
            if (r0 == 0) goto Lb
            r2 = 1
            boolean r0 = r0.f189377c
            if (r0 != r2) goto Lb
            goto Lc
        Lb:
            r2 = r1
        Lc:
            r0 = 0
            if (r2 == 0) goto L70
            r2 = 8
            dp.c r3 = r6.f188979a
            if (r7 != 0) goto L22
            dp.b r7 = r3.f215232q
            android.widget.Button r8 = r7.f215212c
            r8.setVisibility(r1)
            android.widget.RelativeLayout r7 = r7.f215215f
            r7.setVisibility(r2)
            return r0
        L22:
            dp.b r4 = r3.f215232q
            android.widget.TextView r4 = r4.f215214e
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r7)
            r7 = 37
            r5.append(r7)
            java.lang.String r7 = r5.toString()
            r4.setText(r7)
            if (r8 == 0) goto L5a
            dp.b r7 = r3.f215232q
            android.widget.RelativeLayout r8 = r7.f215215f
            r8.setVisibility(r2)
            android.widget.LinearLayout r7 = r7.f215213d
            r7.setVisibility(r1)
            r8 = 1000(0x3e8, float:1.401E-42)
            android.view.animation.Animation r8 = r6.a(r8)
            com.tencent.mm.ui.chatting.gallery.g3 r1 = new com.tencent.mm.ui.chatting.gallery.g3
            r1.<init>(r6)
            r8.setAnimationListener(r1)
            r7.startAnimation(r8)
            goto L70
        L5a:
            dp.b r7 = r3.f215232q
            android.widget.FrameLayout r8 = r7.f215210a
            r8.setVisibility(r1)
            android.widget.Button r8 = r7.f215212c
            r8.setVisibility(r2)
            android.widget.RelativeLayout r8 = r7.f215215f
            r8.setVisibility(r1)
            android.widget.LinearLayout r7 = r7.f215213d
            r7.setVisibility(r2)
        L70:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.h3.l(java.lang.Integer, boolean):java.lang.Void");
    }
}
