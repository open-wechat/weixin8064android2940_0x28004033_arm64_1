package k83;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.ui.widget.MultitalkFrameView;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class j extends androidx.recyclerview.widget.h3 {
    public static final /* synthetic */ int C = 0;
    public final RelativeLayout A;
    public boolean B;

    /* renamed from: d, reason: collision with root package name */
    public MultitalkFrameView f287450d;

    /* renamed from: e, reason: collision with root package name */
    public View f287451e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f287452f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f287453g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f287454h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f287455i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f287456m;

    /* renamed from: n, reason: collision with root package name */
    public final View f287457n;

    /* renamed from: o, reason: collision with root package name */
    public final View f287458o;

    /* renamed from: p, reason: collision with root package name */
    public String f287459p;

    /* renamed from: q, reason: collision with root package name */
    public String f287460q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.sdk.platformtools.e4 f287461r;

    /* renamed from: s, reason: collision with root package name */
    public di5.l f287462s;

    /* renamed from: t, reason: collision with root package name */
    public final FrameLayout f287463t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f287464u;

    /* renamed from: v, reason: collision with root package name */
    public final View f287465v;

    /* renamed from: w, reason: collision with root package name */
    public final View f287466w;

    /* renamed from: x, reason: collision with root package name */
    public final View f287467x;

    /* renamed from: y, reason: collision with root package name */
    public int f287468y;

    /* renamed from: z, reason: collision with root package name */
    public final m83.g f287469z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a9u);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f287463t = (FrameLayout) viewFindViewById;
        this.f287464u = true;
        View viewFindViewById2 = itemView.findViewById(R.id.nyb);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f287465v = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.gz8);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f287466w = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.f41539gc4);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f287467x = viewFindViewById4;
        this.f287468y = -1;
        this.f287450d = (MultitalkFrameView) itemView.findViewById(R.id.nyi);
        this.f287451e = itemView.findViewById(R.id.jcb);
        View viewFindViewById5 = itemView.findViewById(R.id.p5h);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.ImageView");
        this.f287452f = (ImageView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.jxj);
        kotlin.jvm.internal.o.e(viewFindViewById6, "null cannot be cast to non-null type android.widget.ImageView");
        this.f287453g = (ImageView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.ntr);
        kotlin.jvm.internal.o.e(viewFindViewById7, "null cannot be cast to non-null type android.widget.TextView");
        View viewFindViewById8 = itemView.findViewById(R.id.im6);
        kotlin.jvm.internal.o.e(viewFindViewById8, "null cannot be cast to non-null type android.widget.ImageView");
        this.f287455i = (ImageView) viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.jwr);
        kotlin.jvm.internal.o.e(viewFindViewById9, "null cannot be cast to non-null type com.tencent.mm.ui.widget.imageview.WeImageView");
        this.f287454h = (WeImageView) viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.a_m);
        kotlin.jvm.internal.o.e(viewFindViewById10, "null cannot be cast to non-null type android.widget.TextView");
        this.f287456m = (TextView) viewFindViewById10;
        this.f287458o = itemView.findViewById(R.id.a_l);
        this.f287457n = itemView.findViewById(R.id.a_9);
        this.A = (RelativeLayout) itemView.findViewById(R.id.f43008mb4);
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f287469z = new m83.g(context);
    }

    public final void h() {
        int i16 = this.f287468y;
        if (i16 == 2 || i16 == 1) {
            i(true);
        }
        this.f287463t.removeAllViews();
        this.f287468y = -1;
    }

    public final void i(boolean z16) {
        if (z16 || this.f287468y != 2) {
            int i16 = this.f287468y;
            if (i16 == 1 || i16 == 2) {
                FrameLayout frameLayout = this.f287463t;
                if (frameLayout.getChildCount() != 1) {
                    return;
                }
                View childAt = frameLayout.getChildAt(0);
                kotlin.jvm.internal.o.f(childAt, "getChildAt(...)");
                ImageView imageView = (ImageView) childAt.findViewById(R.id.jw5);
                if ((imageView != null ? imageView.getBackground() : null) instanceof AnimationDrawable) {
                    Drawable background = imageView.getBackground();
                    kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                    ((AnimationDrawable) background).stop();
                }
                frameLayout.removeViewAt(0);
                this.f287468y = -1;
            }
        }
    }

    public final void j() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        View view = this.f287457n;
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(150L)) != null) {
            duration.setListener(new e(this));
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f287461r;
        if (e4Var != null) {
            e4Var.d();
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = this.f287461r;
        if (e4Var2 != null) {
            e4Var2.removeCallbacksAndMessages(null);
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var3 = this.f287461r;
        if (e4Var3 != null) {
            e4Var3.quitSafely();
        }
    }

    public final void k(View centerView, int i16, int i17, boolean z16) {
        Bitmap bitmapK;
        oh5.f0 f0Var;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        kotlin.jvm.internal.o.g(centerView, "centerView");
        ViewGroup.LayoutParams layoutParams = new FrameLayout.LayoutParams(i16, i17, 17);
        FrameLayout frameLayout = this.f287463t;
        if (!z16) {
            frameLayout.addView(centerView, layoutParams);
            return;
        }
        FrameLayout frameLayout2 = new FrameLayout(this.itemView.getContext());
        MultitalkFrameView multitalkFrameView = this.f287450d;
        boolean z17 = false;
        if (multitalkFrameView != null && (bitmapK = com.tencent.mm.sdk.platformtools.x.k(frameLayout.getWidth() / 4, frameLayout.getHeight() / 4, Bitmap.Config.ARGB_8888, false)) != null) {
            try {
                new Canvas(bitmapK).drawColor(-16777216);
                b5 elementPrev = multitalkFrameView.getElementPrev();
                if (!(elementPrev.f287316a != null)) {
                    elementPrev = null;
                }
                if (elementPrev != null) {
                    String str = this.f287459p;
                    kotlin.jvm.internal.o.d(str);
                    Bitmap bitmap = elementPrev.f287316a;
                    kotlin.jvm.internal.o.d(bitmap);
                    multitalkFrameView.a(str, bitmap, 0, 0);
                    f0Var = f0Var2;
                } else {
                    f0Var = null;
                }
                if (f0Var != null) {
                    BitmapDrawable bitmapDrawable = new BitmapDrawable(this.itemView.getResources(), com.tencent.mm.sdk.platformtools.x.S(bitmapK, 10));
                    bitmapDrawable.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.3f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.3f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f})));
                    frameLayout2.setBackground(bitmapDrawable);
                    z17 = true;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("AvatarLayoutHolder", e16.getMessage() + ' ' + f0Var2, null);
            }
        }
        if (!z17) {
            frameLayout2.setBackgroundColor(this.itemView.getResources().getColor(R.color.f36288zq));
        }
        frameLayout2.addView(centerView, layoutParams);
        frameLayout.addView(frameLayout2, new FrameLayout.LayoutParams(-1, -1));
    }

    public final void l(boolean z16, boolean z17) {
        int i16 = this.f287468y;
        if (i16 == 3) {
            return;
        }
        if (z16 && i16 == 2) {
            return;
        }
        if (z16 || i16 == -1) {
            Object systemService = this.itemView.getContext().getSystemService("layout_inflater");
            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.LayoutInflater");
            View viewInflate = ((LayoutInflater) systemService).inflate(R.layout.f45330c33, (ViewGroup) this.f287463t, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            View viewFindViewById = viewInflate.findViewById(R.id.jw5);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            ImageView imageView = (ImageView) viewFindViewById;
            if (!z16 || !z17) {
                ((TextView) viewInflate.findViewById(R.id.jw6)).setVisibility(8);
            }
            k(viewInflate, -2, -2, true);
            if (imageView.getBackground() instanceof AnimationDrawable) {
                Drawable background = imageView.getBackground();
                kotlin.jvm.internal.o.e(background, "null cannot be cast to non-null type android.graphics.drawable.AnimationDrawable");
                ((AnimationDrawable) background).start();
            }
            if (z16) {
                this.f287468y = 2;
            } else {
                this.f287468y = 1;
            }
        }
    }

    public final void n(int i16) {
        WeImageView weImageView = this.f287454h;
        if (weImageView != null) {
            weImageView.setImageDrawable(gk.e(this.itemView.getContext(), R.raw.icon_filled_mike_off, -65536));
        }
        if (weImageView != null) {
            weImageView.setIconColor(this.itemView.getContext().getResources().getColor(R.color.a2y));
        }
        MultitalkFrameView multitalkFrameView = this.f287450d;
        if (multitalkFrameView != null) {
            multitalkFrameView.setTag(R.id.nwx, Boolean.valueOf(i16 == 0));
        }
        ((RelativeLayout) this.itemView.findViewById(R.id.jwq)).setBackground(gk.e(this.itemView.getContext(), R.drawable.aqf, this.itemView.getContext().getResources().getColor(R.color.f35393an)));
        ((RelativeLayout) this.itemView.findViewById(R.id.jwq)).setVisibility(i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(int r18) {
        /*
            Method dump skipped, instructions count: 368
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.j.o(int):void");
    }

    public final void p(di5.l lVar, boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        TextView textView = this.f287456m;
        if (!(textView != null && textView.getVisibility() == 8)) {
            j();
            return;
        }
        this.f287462s = lVar;
        if (textView != null) {
            textView.setText(this.f287459p);
        }
        View view = this.f287457n;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/AvatarLayoutHolder", "showUserName", "(Lkotlin/jvm/functions/Function1;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/AvatarLayoutHolder", "showUserName", "(Lkotlin/jvm/functions/Function1;Z)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        View view2 = this.f287458o;
        if (view2 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/AvatarLayoutHolder", "showUserName", "(Lkotlin/jvm/functions/Function1;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/AvatarLayoutHolder", "showUserName", "(Lkotlin/jvm/functions/Function1;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (textView != null) {
            textView.setVisibility(0);
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var = this.f287461r;
        if (e4Var != null) {
            e4Var.d();
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var2 = this.f287461r;
        if (e4Var2 != null) {
            e4Var2.removeCallbacksAndMessages(null);
        }
        com.tencent.mm.sdk.platformtools.e4 e4Var3 = this.f287461r;
        if (e4Var3 != null) {
            e4Var3.quitSafely();
        }
        this.f287461r = new com.tencent.mm.sdk.platformtools.e4(new h(this), false);
        if (view != null && (viewPropertyAnimatorAnimate2 = view.animate()) != null) {
            viewPropertyAnimatorAnimate2.cancel();
        }
        if (view == null || (viewPropertyAnimatorAnimate = view.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(1.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(150L)) == null) {
            return;
        }
        duration.setListener(new i(this));
    }
}
