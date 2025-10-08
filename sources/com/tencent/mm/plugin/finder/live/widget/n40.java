package com.tencent.mm.plugin.finder.live.widget;

import android.animation.ValueAnimator;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n40 {

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f112583a;

    /* renamed from: b, reason: collision with root package name */
    public final String f112584b;

    /* renamed from: c, reason: collision with root package name */
    public View f112585c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f112586d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f112587e;

    /* renamed from: f, reason: collision with root package name */
    public ValueAnimator f112588f;

    public n40(ViewGroup root) {
        kotlin.jvm.internal.o.g(root, "root");
        this.f112583a = root;
        this.f112584b = "FinderLiveWarnningCountWidget";
    }

    public final void a(int i16) {
        if (!(1 <= i16 && i16 < 4)) {
            b();
            return;
        }
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.d8z);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        if (this.f112585c == null) {
            ViewGroup viewGroup = this.f112583a;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.b1w, viewGroup, false);
            this.f112585c = viewInflate;
            this.f112586d = viewInflate != null ? (TextView) viewInflate.findViewById(R.id.cjv) : null;
            View view = this.f112585c;
            this.f112587e = view != null ? (TextView) view.findViewById(R.id.f42873lq3) : null;
            View view2 = this.f112585c;
            if (view2 != null) {
                view2.setBackgroundColor(-16777216);
            }
            if (viewGroup.indexOfChild(this.f112585c) == -1) {
                viewGroup.addView(this.f112585c);
            }
        }
        View view3 = this.f112585c;
        if (!(view3 != null && view3.getVisibility() == 0)) {
            ValueAnimator valueAnimator = this.f112588f;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 0.6f);
            valueAnimatorOfFloat.setDuration(i16 * 1000);
            valueAnimatorOfFloat.addUpdateListener(new l40(this));
            valueAnimatorOfFloat.addListener(new m40(this));
            this.f112588f = valueAnimatorOfFloat;
            valueAnimatorOfFloat.start();
            StringBuilder sb6 = new StringBuilder("start alpha anim:duration$");
            ValueAnimator valueAnimator2 = this.f112588f;
            sb6.append(valueAnimator2 != null ? Long.valueOf(valueAnimator2.getDuration()) : null);
            com.tencent.mm.sdk.platformtools.m2.j(this.f112584b, sb6.toString(), null);
        }
        View view4 = this.f112585c;
        if (view4 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view4, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveWarnningCountWidget", "show", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view4.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/widget/FinderLiveWarnningCountWidget", "show", "(ILjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = this.f112586d;
        if (textView != null) {
            textView.setText(String.valueOf(i16));
        }
        TextView textView2 = this.f112587e;
        if (textView2 == null) {
            return;
        }
        textView2.setText(string);
    }

    public final void b() {
        View view = this.f112585c;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/FinderLiveWarnningCountWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/widget/FinderLiveWarnningCountWidget", "hide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ValueAnimator valueAnimator = this.f112588f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
    }
}
