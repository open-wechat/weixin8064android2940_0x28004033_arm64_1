package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f114897a;

    /* renamed from: b, reason: collision with root package name */
    public final ea.i f114898b;

    /* renamed from: c, reason: collision with root package name */
    public int f114899c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f114900d;

    public n0(p0 p0Var, Context context, ea.i tab, boolean z16) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f114897a = context;
        this.f114898b = tab;
        tab.f219935a = this;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c7_, (ViewGroup) tab.f219942h, false);
        tab.e(viewInflate);
        TextView textView = (TextView) viewInflate.findViewById(R.id.nuw);
        this.f114900d = textView;
        if (textView != null) {
            View view = tab.f219940f;
            kotlin.jvm.internal.o.d(view);
            textView.setTextColor(view.getContext().getResources().getColor(z16 ? R.color.BW_0_Alpha_0_5_Night_Mode : R.color.f35705jj));
        }
    }

    public final void a(boolean z16) {
        TextView textView = this.f114900d;
        if (textView != null) {
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                textView.getPaint().setFakeBoldText(false);
                textView.getPaint().setStrokeWidth(0.0f);
            }
        }
    }
}
