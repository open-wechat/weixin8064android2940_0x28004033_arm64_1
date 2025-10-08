package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.transvoice.ui.SoundWaveView;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.tavkit.component.TAVPlayer;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class l3 {
    public gw0.d A;
    public final com.tencent.mm.sdk.platformtools.q3 B;
    public boolean C;
    public String D;
    public final ValueAnimator.AnimatorUpdateListener E;
    public final com.tencent.mm.sdk.platformtools.e4 F;

    /* renamed from: a, reason: collision with root package name */
    public final Context f174471a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f174472b;

    /* renamed from: c, reason: collision with root package name */
    public y2 f174473c;

    /* renamed from: d, reason: collision with root package name */
    public y2 f174474d;

    /* renamed from: e, reason: collision with root package name */
    public final int f174475e;

    /* renamed from: f, reason: collision with root package name */
    public final int f174476f;

    /* renamed from: g, reason: collision with root package name */
    public final ValueAnimator f174477g;

    /* renamed from: h, reason: collision with root package name */
    public final ValueAnimator f174478h;

    /* renamed from: i, reason: collision with root package name */
    public final ValueAnimator f174479i;

    /* renamed from: j, reason: collision with root package name */
    public final ValueAnimator f174480j;

    /* renamed from: k, reason: collision with root package name */
    public final ValueAnimator f174481k;

    /* renamed from: l, reason: collision with root package name */
    public tw4.d5 f174482l;

    /* renamed from: m, reason: collision with root package name */
    public View f174483m;

    /* renamed from: n, reason: collision with root package name */
    public SoundWaveView f174484n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f174485o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f174486p;

    /* renamed from: q, reason: collision with root package name */
    public ViewGroup f174487q;

    /* renamed from: r, reason: collision with root package name */
    public View f174488r;

    /* renamed from: s, reason: collision with root package name */
    public WeImageView f174489s;

    /* renamed from: t, reason: collision with root package name */
    public View f174490t;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f174491u;

    /* renamed from: v, reason: collision with root package name */
    public View f174492v;

    /* renamed from: w, reason: collision with root package name */
    public View f174493w;

    /* renamed from: x, reason: collision with root package name */
    public View f174494x;

    /* renamed from: y, reason: collision with root package name */
    public WeImageView f174495y;

    /* renamed from: z, reason: collision with root package name */
    public int f174496z;

    public l3(Context context, WeakReference uIWeakReference) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(uIWeakReference, "uIWeakReference");
        this.f174471a = context;
        this.f174472b = uIWeakReference;
        y2 y2Var = y2.f174667d;
        this.f174473c = y2Var;
        this.f174474d = y2Var;
        this.f174475e = lk.a(context, 0);
        this.f174476f = lk.a(context, 25);
        this.f174477g = ValueAnimator.ofInt(250, TAVPlayer.VIDEO_PLAYER_HEIGHT).setDuration(200L);
        this.f174478h = ValueAnimator.ofInt(40, 800).setDuration(200L);
        this.f174479i = ValueAnimator.ofInt(72, 0).setDuration(200L);
        this.f174480j = ValueAnimator.ofInt(22, 0).setDuration(200L);
        this.f174481k = ValueAnimator.ofInt(8, 0).setDuration(200L);
        this.B = new h3(this);
        this.D = "";
        this.E = new k3(this);
        this.F = new com.tencent.mm.sdk.platformtools.e4(new b3(this), true);
    }

    public static final void a(l3 l3Var) {
        if (l3Var.D.length() > 0) {
            l3Var.D = wk5.n0.q0(wk5.i0.r(wk5.i0.r(wk5.i0.r(wk5.i0.t(l3Var.D, "\u3002", " ", false, 4, null), "\\.", " ", false), "\uff0c", " ", false), ",", " ", false)).toString();
        }
    }

    public static final void b(l3 l3Var) {
        y2 y2Var = l3Var.f174474d;
        if (y2Var != l3Var.f174473c) {
            int iOrdinal = y2Var.ordinal();
            if (iOrdinal == 1) {
                l3Var.c();
            } else if (iOrdinal == 2) {
                l3Var.d();
            }
            int iOrdinal2 = l3Var.f174473c.ordinal();
            if (iOrdinal2 == 1) {
                View view = l3Var.f174490t;
                kotlin.jvm.internal.o.d(view);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "activeNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "activeNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                WeImageView weImageView = l3Var.f174489s;
                kotlin.jvm.internal.o.d(weImageView);
                Context context = l3Var.f174471a;
                weImageView.r(context.getResources().getColor(R.color.f35550f3), 0.9f);
                View view2 = l3Var.f174488r;
                kotlin.jvm.internal.o.d(view2);
                view2.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.asz));
                View view3 = l3Var.f174488r;
                kotlin.jvm.internal.o.d(view3);
                view3.animate().scaleX(1.2f).scaleY(1.2f).setDuration(100L).start();
                TextView textView = l3Var.f174485o;
                kotlin.jvm.internal.o.d(textView);
                textView.setVisibility(8);
                return;
            }
            if (iOrdinal2 != 2) {
                return;
            }
            View view4 = l3Var.f174492v;
            kotlin.jvm.internal.o.d(view4);
            view4.animate().translationY(0.0f).alpha(1.0f).setDuration(100L).withEndAction(new a3(l3Var)).start();
            View view5 = l3Var.f174493w;
            kotlin.jvm.internal.o.d(view5);
            view5.animate().translationY(0.0f).alpha(1.0f).setDuration(100L).start();
            View view6 = l3Var.f174494x;
            kotlin.jvm.internal.o.d(view6);
            view6.animate().translationY(0.0f).setDuration(100L).start();
            SoundWaveView soundWaveView = l3Var.f174484n;
            kotlin.jvm.internal.o.d(soundWaveView);
            soundWaveView.setVisibility(0);
            SoundWaveView soundWaveView2 = l3Var.f174484n;
            kotlin.jvm.internal.o.d(soundWaveView2);
            ViewGroup.LayoutParams layoutParams = soundWaveView2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).bottomMargin = 0;
            SoundWaveView soundWaveView3 = l3Var.f174484n;
            kotlin.jvm.internal.o.d(soundWaveView3);
            soundWaveView3.requestLayout();
            TextView textView2 = l3Var.f174485o;
            kotlin.jvm.internal.o.d(textView2);
            textView2.setVisibility(0);
        }
    }

    public final void c() {
        View view = this.f174490t;
        kotlin.jvm.internal.o.d(view);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "inactiveNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/webview/ui/tools/fts/FTSVoiceSearchHelper", "inactiveNewVoice2txtCancel", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        WeImageView weImageView = this.f174489s;
        kotlin.jvm.internal.o.d(weImageView);
        Context context = this.f174471a;
        weImageView.r(context.getResources().getColor(R.color.f35393an), 1.0f);
        View view2 = this.f174488r;
        kotlin.jvm.internal.o.d(view2);
        view2.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.cvu));
        View view3 = this.f174488r;
        kotlin.jvm.internal.o.d(view3);
        view3.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).withStartAction(new e3(this)).start();
    }

    public final void d() {
        View view = this.f174492v;
        kotlin.jvm.internal.o.d(view);
        ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
        int i16 = this.f174475e;
        viewPropertyAnimatorAnimate.translationY(i16).alpha(0.0f).setDuration(100L).withStartAction(new f3(this)).start();
        View view2 = this.f174493w;
        kotlin.jvm.internal.o.d(view2);
        view2.animate().translationY(i16).alpha(0.0f).setDuration(100L).start();
        View view3 = this.f174494x;
        kotlin.jvm.internal.o.d(view3);
        view3.animate().translationY(i16).setDuration(100L).start();
    }

    public final void e(Context context, View ftsVoiceBtnsLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(ftsVoiceBtnsLayout, "ftsVoiceBtnsLayout");
        ftsVoiceBtnsLayout.setOnTouchListener(new g3(ftsVoiceBtnsLayout, this, context));
        ValueAnimator.AnimatorUpdateListener animatorUpdateListener = this.E;
        this.f174477g.addUpdateListener(animatorUpdateListener);
        this.f174478h.addUpdateListener(animatorUpdateListener);
        this.f174479i.addUpdateListener(animatorUpdateListener);
        this.f174480j.addUpdateListener(animatorUpdateListener);
        this.f174481k.addUpdateListener(animatorUpdateListener);
    }
}
