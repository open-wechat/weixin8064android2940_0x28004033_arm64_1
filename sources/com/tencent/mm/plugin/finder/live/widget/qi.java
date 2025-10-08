package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ld0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class qi extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f112920d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.live.plugin.i f112921e;

    /* renamed from: f, reason: collision with root package name */
    public final String f112922f;

    /* renamed from: g, reason: collision with root package name */
    public final int f112923g;

    /* renamed from: h, reason: collision with root package name */
    public final int f112924h;

    /* renamed from: i, reason: collision with root package name */
    public final View f112925i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f112926m;

    /* renamed from: n, reason: collision with root package name */
    public View f112927n;

    /* renamed from: o, reason: collision with root package name */
    public View.OnClickListener f112928o;

    /* renamed from: p, reason: collision with root package name */
    public View.OnClickListener f112929p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f112930q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f112931r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f112932s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f112933t;

    /* renamed from: u, reason: collision with root package name */
    public int f112934u;

    /* renamed from: v, reason: collision with root package name */
    public int f112935v;

    /* renamed from: w, reason: collision with root package name */
    public ObjectAnimator f112936w;

    /* renamed from: x, reason: collision with root package name */
    public ObjectAnimator f112937x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qi(Context context, ViewGroup parent, aj0.c statusMonitor, com.tencent.mm.plugin.finder.live.plugin.i basePlugin) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        kotlin.jvm.internal.o.g(basePlugin, "basePlugin");
        this.f112920d = parent;
        this.f112921e = basePlugin;
        this.f112922f = "Finder.FinderLiveGameJoinGuideBubbleWidget";
        this.f112923g = context.getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        this.f112924h = context.getResources().getDimensionPixelOffset(R.dimen.f36506cn);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ar7, (ViewGroup) this, true);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        this.f112925i = viewInflate;
        View viewFindViewById = viewInflate.findViewById(R.id.bzh);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f112930q = (TextView) viewInflate.findViewById(R.id.obc);
        this.f112931r = (TextView) viewInflate.findViewById(R.id.nrk);
        this.f112932s = (TextView) viewInflate.findViewById(R.id.kr8);
        this.f112933t = (TextView) viewInflate.findViewById(R.id.gro);
        viewInflate.setOnClickListener(new li(this));
        ((ImageView) viewFindViewById).setOnClickListener(new mi(this));
    }

    private final ViewGroup getEntranceRoot() {
        com.tencent.mm.plugin.finder.live.plugin.i iVarW0 = this.f112921e.W0(ld0.class);
        kotlin.jvm.internal.o.d(iVarW0);
        return ((ld0) iVarW0).E1();
    }

    public final void a() {
        StringBuilder sb6 = new StringBuilder("v\uff0cparent visibility:");
        ViewGroup viewGroup = this.f112920d;
        sb6.append(viewGroup.getVisibility());
        com.tencent.mm.sdk.platformtools.m2.j(this.f112922f, sb6.toString(), null);
        if (getVisibility() == 0) {
            if (this.f112937x == null) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewGroup, "alpha", 1.0f, 0.0f);
                this.f112937x = objectAnimatorOfFloat;
                if (objectAnimatorOfFloat != null) {
                    objectAnimatorOfFloat.addListener(new oi(this));
                }
            }
            ObjectAnimator objectAnimator = this.f112937x;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimator2 = this.f112937x;
            if (objectAnimator2 != null) {
                objectAnimator2.start();
            }
        }
    }

    public final boolean b() {
        ViewGroup viewGroup = this.f112926m;
        if (viewGroup != null && viewGroup.getVisibility() == 0) {
            View view = this.f112927n;
            if (view != null && view.getVisibility() == 0) {
                return true;
            }
        }
        return false;
    }

    public final Boolean c() {
        return Boolean.valueOf(getVisibility() == 0);
    }

    public final void d(String str, String str2, int i16) throws Resources.NotFoundException {
        if (TextUtils.isEmpty(str)) {
            TextView textView = this.f112931r;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = this.f112932s;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        TextView textView3 = this.f112931r;
        if (textView3 != null) {
            textView3.setText(str);
        }
        if (i16 <= 0) {
            TextView textView4 = this.f112932s;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
        } else {
            TextView textView5 = this.f112932s;
            if (textView5 != null) {
                textView5.setVisibility(0);
            }
            String string = getContext().getString(R.string.f47314cz3, Integer.valueOf(i16));
            kotlin.jvm.internal.o.f(string, "getString(...)");
            int I = wk5.n0.I(string, String.valueOf(i16), 0, false, 6, null);
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context context = getContext();
            String strSubstring = string.substring(0, I);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            String strSubstring2 = string.substring(I, string.length());
            kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
            Drawable drawableE = com.tencent.mm.ui.gk.e(getContext(), R.raw.coin_icon, getContext().getResources().getColor(R.color.Brand_100));
            drawableE.setBounds(0, 0, is4.a.f(getContext(), R.dimen.f36490c9), is4.a.f(getContext(), R.dimen.f36490c9));
            ((w90.e) xVar).getClass();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(com.tencent.mm.pluginsdk.ui.span.a0.b(context, strSubstring, strSubstring2, drawableE, true, false));
            TextView textView6 = this.f112932s;
            if (textView6 != null) {
                textView6.setText(spannableStringBuilder);
            }
        }
        TextView textView7 = this.f112931r;
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
        if (str2 != null) {
            if (str2.length() > 0) {
                TextView textView8 = this.f112931r;
                if (textView8 != null) {
                    textView8.setContentDescription(str2);
                }
                TextView textView9 = this.f112932s;
                if (textView9 == null) {
                    return;
                }
                textView9.setContentDescription(" ");
            }
        }
    }

    public final void e(String str, boolean z16) {
        TextView textView = this.f112930q;
        if (textView != null) {
            textView.setMaxLines(z16 ? 2 : 1);
        }
        if (TextUtils.isEmpty(str)) {
            TextView textView2 = this.f112930q;
            if (textView2 == null) {
                return;
            }
            textView2.setText("");
            return;
        }
        TextView textView3 = this.f112930q;
        if (textView3 == null) {
            return;
        }
        textView3.setText(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean f() {
        /*
            r8 = this;
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r8.f112921e
            java.lang.Class<zd2.v0> r1 = zd2.v0.class
            androidx.lifecycle.c1 r2 = r0.P0(r1)
            zd2.v0 r2 = (zd2.v0) r2
            androidx.lifecycle.j0 r2 = r2.f444260z2
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r2 = kotlin.jvm.internal.o.b(r2, r3)
            r3 = 0
            r4 = 1
            r5 = 0
            if (r2 != 0) goto L4b
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.v40> r2 = com.tencent.mm.plugin.finder.live.plugin.v40.class
            com.tencent.mm.plugin.finder.live.plugin.i r2 = r0.W0(r2)
            com.tencent.mm.plugin.finder.live.plugin.v40 r2 = (com.tencent.mm.plugin.finder.live.plugin.v40) r2
            if (r2 == 0) goto L2d
            int r2 = r2.u0()
            if (r2 != 0) goto L2d
            r2 = r4
            goto L2e
        L2d:
            r2 = r5
        L2e:
            if (r2 != 0) goto L4b
            java.lang.Class<y62.ct> r2 = y62.ct.class
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r2 = r0.T0(r2)
            y62.ct r2 = (y62.ct) r2
            if (r2 == 0) goto L3d
            v52.e5 r2 = r2.f430401p
            goto L3e
        L3d:
            r2 = r3
        L3e:
            boolean r6 = r2 instanceof com.tencent.mm.plugin.finder.live.plugin.v40
            if (r6 == 0) goto L45
            com.tencent.mm.plugin.finder.live.plugin.v40 r2 = (com.tencent.mm.plugin.finder.live.plugin.v40) r2
            goto L46
        L45:
            r2 = r3
        L46:
            if (r2 == 0) goto L49
            goto L4b
        L49:
            r2 = r5
            goto L4c
        L4b:
            r2 = r4
        L4c:
            java.lang.String r6 = r8.f112922f
            if (r2 == 0) goto L56
            java.lang.String r0 = "FinderLivePromoteBubblePlugin is showing, return "
            com.tencent.mm.sdk.platformtools.m2.j(r6, r0, r3)
            return r5
        L56:
            tb2.e r2 = r0.S0()
            androidx.lifecycle.c1 r1 = r2.a(r1)
            zd2.v0 r1 = (zd2.v0) r1
            boolean r1 = r1.Q
            if (r1 != 0) goto Lcc
            android.view.ViewGroup r1 = r8.getEntranceRoot()
            com.tencent.mm.plugin.finder.live.widget.ni r2 = new com.tencent.mm.plugin.finder.live.widget.ni
            r2.<init>(r8)
            r1.post(r2)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "showBubbleAnim\uff0cparent visibility:"
            r1.<init>(r2)
            android.view.ViewGroup r2 = r8.f112920d
            int r7 = r2.getVisibility()
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r6, r1, r3)
            java.lang.Class<com.tencent.mm.plugin.finder.live.plugin.mx> r1 = com.tencent.mm.plugin.finder.live.plugin.mx.class
            com.tencent.mm.plugin.finder.live.plugin.i r0 = r0.W0(r1)
            com.tencent.mm.plugin.finder.live.plugin.mx r0 = (com.tencent.mm.plugin.finder.live.plugin.mx) r0
            if (r0 == 0) goto L99
            int r0 = r0.u0()
            if (r0 != 0) goto L99
            r0 = r4
            goto L9a
        L99:
            r0 = r5
        L9a:
            if (r0 == 0) goto La2
            r0 = 8
            r8.setVisibility(r0)
            goto Lcd
        La2:
            int r0 = r8.getVisibility()
            if (r0 == 0) goto Lcd
            r8.setVisibility(r5)
            android.animation.ObjectAnimator r0 = r8.f112936w
            if (r0 != 0) goto Lbd
            r0 = 2
            float[] r0 = new float[r0]
            r0 = {x00ce: FILL_ARRAY_DATA , data: [0, 1065353216} // fill-array
            java.lang.String r1 = "alpha"
            android.animation.ObjectAnimator r0 = android.animation.ObjectAnimator.ofFloat(r2, r1, r0)
            r8.f112936w = r0
        Lbd:
            android.animation.ObjectAnimator r0 = r8.f112936w
            if (r0 == 0) goto Lc4
            r0.cancel()
        Lc4:
            android.animation.ObjectAnimator r0 = r8.f112936w
            if (r0 == 0) goto Lcd
            r0.start()
            goto Lcd
        Lcc:
            r4 = r5
        Lcd:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.qi.f():boolean");
    }

    public final void g() throws Resources.NotFoundException {
        View view = this.f112927n;
        ViewGroup viewGroup = this.f112926m;
        if (view == null || viewGroup == null) {
            return;
        }
        int[] iArr = new int[2];
        getEntranceRoot().getLocationOnScreen(iArr);
        if ((this.f112934u == iArr[0] && this.f112935v == iArr[1]) || getEntranceRoot().getVisibility() == 8) {
            return;
        }
        ViewParent parent = getEntranceRoot().getParent();
        kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        if (((ViewGroup) parent).getVisibility() == 8) {
            return;
        }
        this.f112934u = iArr[0];
        this.f112935v = iArr[1];
        int i16 = com.tencent.mm.ui.nk.b(getRootView().getContext()).x;
        com.tencent.mm.ui.nk.h(getContext());
        boolean z16 = getContext().getResources().getConfiguration().orientation == 2;
        int i17 = this.f112923g;
        int i18 = this.f112924h;
        if (z16) {
            int width = viewGroup.getWidth();
            if (width == 0) {
                width = getContext().getResources().getDimensionPixelOffset(R.dimen.f36502cj);
            }
            int width2 = (i16 - iArr[0]) - (getEntranceRoot().getWidth() / 2);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            int i19 = width2 - (width / 2);
            if (i19 - i18 > 0) {
                layoutParams2.rightMargin = i19 - i18;
            } else {
                layoutParams2.rightMargin = 0;
            }
            viewGroup.setLayoutParams(layoutParams2);
            int width3 = view.getWidth();
            if (width3 != 0) {
                i17 = width3;
            }
            ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.rightMargin = (width2 - (i17 / 2)) - i18;
            view.setLayoutParams(layoutParams4);
            return;
        }
        int width4 = viewGroup.getWidth();
        if (width4 == 0) {
            width4 = getContext().getResources().getDimensionPixelOffset(R.dimen.f37254xw);
        }
        int width5 = (i16 - iArr[0]) - (getEntranceRoot().getWidth() / 2);
        ViewGroup.LayoutParams layoutParams5 = viewGroup.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams5, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams6 = (LinearLayout.LayoutParams) layoutParams5;
        int i26 = width5 - (width4 / 2);
        if (i26 - i18 > 0) {
            layoutParams6.rightMargin = i26 - i18;
        } else {
            layoutParams6.rightMargin = 0;
        }
        viewGroup.setLayoutParams(layoutParams6);
        int width6 = view.getWidth();
        if (width6 != 0) {
            i17 = width6;
        }
        ViewGroup.LayoutParams layoutParams7 = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams7, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams8 = (LinearLayout.LayoutParams) layoutParams7;
        layoutParams8.rightMargin = (width5 - (i17 / 2)) - i18;
        view.setLayoutParams(layoutParams8);
    }

    public final com.tencent.mm.plugin.finder.live.plugin.i getBasePlugin() {
        return this.f112921e;
    }

    public final TextView getGiftTitleTV() {
        return this.f112933t;
    }

    public final View.OnClickListener getMCloseListener() {
        return this.f112929p;
    }

    public final View.OnClickListener getMListener() {
        return this.f112928o;
    }

    public final TextView getPaySubtitleTV() {
        return this.f112932s;
    }

    public final TextView getSubtitleTV() {
        return this.f112931r;
    }

    public final TextView getTitleTV() {
        return this.f112930q;
    }

    public final void setGiftTitle(String str) {
        TextView textView = this.f112933t;
        if (textView != null) {
            textView.setText(str);
        }
        if (TextUtils.isEmpty(str)) {
            TextView textView2 = this.f112933t;
            if (textView2 == null) {
                return;
            }
            textView2.setVisibility(8);
            return;
        }
        TextView textView3 = this.f112933t;
        if (textView3 == null) {
            return;
        }
        textView3.setVisibility(0);
    }

    public final void setGiftTitleTV(TextView textView) {
        this.f112933t = textView;
    }

    public final void setMCloseListener(View.OnClickListener onClickListener) {
        this.f112929p = onClickListener;
    }

    public final void setMListener(View.OnClickListener onClickListener) {
        this.f112928o = onClickListener;
    }

    public final void setPaySubtitleTV(TextView textView) {
        this.f112932s = textView;
    }

    public final void setSubtitleTV(TextView textView) {
        this.f112931r = textView;
    }

    public final void setTitleTV(TextView textView) {
        this.f112930q = textView;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        ViewGroup viewGroup = this.f112926m;
        if (viewGroup != null) {
            viewGroup.setVisibility(i16);
        }
        View view = this.f112927n;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveGameJoinGuideBubbleWidget", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveGameJoinGuideBubbleWidget", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
