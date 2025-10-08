package com.tencent.mm.ui.chatting;

import android.os.Handler;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.view.View;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes7.dex */
public final class eb {

    /* renamed from: a, reason: collision with root package name */
    public final View f188504a;

    /* renamed from: b, reason: collision with root package name */
    public final ScrollView f188505b;

    /* renamed from: e, reason: collision with root package name */
    public int f188508e;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f188510g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f188511h;

    /* renamed from: i, reason: collision with root package name */
    public final long f188512i;

    /* renamed from: j, reason: collision with root package name */
    public final di5.a f188513j;

    /* renamed from: c, reason: collision with root package name */
    public final Handler f188506c = new Handler(Looper.getMainLooper());

    /* renamed from: d, reason: collision with root package name */
    public boolean f188507d = true;

    /* renamed from: f, reason: collision with root package name */
    public int f188509f = 1;

    public eb(bb bbVar, kotlin.jvm.internal.i iVar) {
        this.f188504a = bbVar.f186858a;
        this.f188505b = bbVar.f186859b;
        this.f188510g = bbVar.f186860c;
        this.f188511h = bbVar.f186861d;
        this.f188512i = bbVar.f186862e;
        this.f188513j = bbVar.f186863f;
    }

    public final SpannableString a(SpannableString spannableString, int i16) {
        ScrollView scrollView;
        int i17;
        int i18;
        kotlin.jvm.internal.o.g(spannableString, "spannableString");
        int i19 = this.f188508e;
        View view = this.f188504a;
        spannableString.setSpan(new ab(view, i16, this.f188508e, this.f188509f + 1), r55.u.f(view, r55.u.d(view, i19)), Math.min(this.f188509f + 1, spannableString.length()), 17);
        boolean z16 = this.f188511h;
        if (z16) {
            Handler handler = this.f188506c;
            handler.removeCallbacksAndMessages(null);
            this.f188507d = true;
            if (z16) {
                handler.postDelayed(new db(this), this.f188512i);
            }
        }
        boolean z17 = this.f188510g;
        if (z17 && (scrollView = this.f188505b) != null && z17 && (i17 = this.f188508e) != -1 && (i18 = this.f188509f) != -1) {
            TextView textView = view instanceof TextView ? (TextView) view : null;
            if (textView != null) {
                textView.post(new cb(textView, scrollView, i17, i18));
            }
        }
        return spannableString;
    }

    public final void b() {
        if (this.f188507d) {
            this.f188507d = false;
            View view = this.f188504a;
            CharSequence charSequenceM = r55.u.m(view);
            Spannable spannable = charSequenceM instanceof Spannable ? (Spannable) charSequenceM : null;
            if (spannable != null) {
                Object[] spans = spannable.getSpans(0, spannable.length(), ab.class);
                kotlin.jvm.internal.o.f(spans, "getSpans(...)");
                for (Object obj : spans) {
                    spannable.removeSpan((ab) obj);
                }
                Spannable spannable2 = spannable;
                TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
                if (view instanceof NeatTextView) {
                    ((NeatTextView) view).c(spannable2, bufferType, null);
                } else if (view instanceof TextView) {
                    ((TextView) view).setText(spannable2, bufferType);
                }
            }
            di5.a aVar = this.f188513j;
            if (aVar != null) {
                aVar.invoke();
            }
        }
    }
}
