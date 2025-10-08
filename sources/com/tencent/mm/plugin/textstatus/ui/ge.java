package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes9.dex */
public final class ge {

    /* renamed from: a, reason: collision with root package name */
    public final ea.i f164005a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f164006b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f164007c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f164008d;

    /* renamed from: e, reason: collision with root package name */
    public ce f164009e;

    public ge(ea.i tab) {
        kotlin.jvm.internal.o.g(tab, "tab");
        this.f164005a = tab;
        this.f164006b = oh5.h.a(new ee(this));
        this.f164007c = oh5.h.a(new de(this));
        this.f164008d = oh5.h.a(new fe(this));
        tab.d(R.layout.d0g);
        tab.f219935a = this;
    }

    public final void a(boolean z16) {
        TextView textView = (TextView) ((oh5.n) this.f164006b).getValue();
        if (textView != null) {
            if (z16) {
                oj.o0(textView.getPaint(), 0.8f);
            } else {
                textView.getPaint().setFakeBoldText(false);
                textView.getPaint().setStrokeWidth(0.0f);
            }
        }
    }

    public final void b(int i16) {
        TextView textView = (TextView) ((oh5.n) this.f164006b).getValue();
        if (textView != null) {
            View view = this.f164005a.f219940f;
            kotlin.jvm.internal.o.d(view);
            textView.setTextColor(view.getContext().getResources().getColor(i16));
        }
    }
}
