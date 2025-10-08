package com.tencent.mm.plugin.finder.live.wish.view;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import rg0.j1;
import wk5.n0;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f113845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RoundedCornerFrameLayout f113846e;

    public c(w wVar, RoundedCornerFrameLayout roundedCornerFrameLayout) {
        this.f113845d = wVar;
        this.f113846e = roundedCornerFrameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVar = this.f113845d;
        View view = wVar.f113895l;
        if (view != null) {
            TextView textView = (TextView) view.findViewById(R.id.f3w);
            String string = textView.getContext().getString(R.string.f47468dk0);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            String string2 = textView.getContext().getString(R.string.djz, string);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            SpannableString spannableString = new SpannableString(string2);
            int I = n0.I(string2, string, 0, false, 6, null);
            if (I >= 0 && string.length() + I <= string2.length()) {
                spannableString.setSpan(new g(view, textView), I, string.length() + I, 33);
            }
            textView.setText(spannableString);
            textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            view.setOnTouchListener(h.f113854d);
        }
        View view2 = wVar.f113895l;
        if (view2 != null) {
            view2.post(new b(wVar, this.f113846e));
        }
        j1.u().d().x(y2.USERINFO_FINDER_LIVE_GIFT_WALL_OPENED_BOOLEAN_SYNC, Boolean.TRUE);
    }
}
