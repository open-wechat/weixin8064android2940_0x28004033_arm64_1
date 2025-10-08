package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.pluginsdk.ui.span.a0;
import com.tencent.mm.sdk.platformtools.m2;
import o10.d0;
import x90.x;

/* loaded from: classes.dex */
public final class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f134854d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f134855e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f134856f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f134857g;

    public b(a aVar, d dVar, Context context, d dVar2) {
        this.f134854d = aVar;
        this.f134855e = dVar;
        this.f134856f = context;
        this.f134857g = dVar2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.CharSequence, java.lang.Object] */
    @Override // java.lang.Runnable
    public final void run() {
        CharSequence charSequenceEllipsize;
        String str;
        d dVar = this.f134855e;
        a aVar = this.f134854d;
        Context context = this.f134856f;
        try {
            TextView textView = aVar.f134849p;
            kotlin.jvm.internal.o.d(textView);
            ViewParent parent = textView.getParent();
            kotlin.jvm.internal.o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            int measuredWidth = ((ViewGroup) parent).getMeasuredWidth();
            if (measuredWidth == 0) {
                return;
            }
            String str2 = "@" + dVar.f134864i;
            int iH = is4.a.h(context, R.dimen.f36443b3);
            TextView textView2 = new TextView(context);
            float f16 = iH;
            textView2.getPaint().setTextSize(f16);
            float fMeasureText = textView2.getPaint().measureText(" " + str2);
            TextPaint paint = textView2.getPaint();
            TextView textView3 = aVar.f134849p;
            kotlin.jvm.internal.o.d(textView3);
            paint.setTextSize(textView3.getTextSize());
            double d16 = measuredWidth;
            if (fMeasureText >= 0.6d * d16) {
                charSequenceEllipsize = TextUtils.ellipsize(dVar.f134862g, textView2.getPaint(), (float) (d16 * 0.4d), TextUtils.TruncateAt.END);
                kotlin.jvm.internal.o.f(charSequenceEllipsize, "ellipsize(...)");
                float fMeasureText2 = textView2.getPaint().measureText(charSequenceEllipsize.toString());
                textView2.getPaint().setTextSize(f16);
                ?? Ellipsize = TextUtils.ellipsize(str2, textView2.getPaint(), (measuredWidth - fMeasureText2) - 20, TextUtils.TruncateAt.END);
                kotlin.jvm.internal.o.f(Ellipsize, "ellipsize(...)");
                str = Ellipsize;
            } else {
                charSequenceEllipsize = TextUtils.ellipsize(dVar.f134862g, textView2.getPaint(), measuredWidth - fMeasureText, TextUtils.TruncateAt.END);
                kotlin.jvm.internal.o.f(charSequenceEllipsize, "ellipsize(...)");
                str = str2;
            }
            x xVar = (x) n0.c(x.class);
            StringBuilder sb6 = new StringBuilder();
            sb6.append((Object) charSequenceEllipsize);
            sb6.append(' ');
            sb6.append((Object) str);
            String string = sb6.toString();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = a0.i(context, string);
            ColorStateList colorStateListE = is4.a.e(context, R.color.a0k);
            spannableStringI.setSpan(new TextAppearanceSpan(null, 0, iH, colorStateListE, colorStateListE), charSequenceEllipsize.length() + 1, charSequenceEllipsize.length() + 1 + str.length(), 33);
            spannableStringI.setSpan(new mu4.a(iH), charSequenceEllipsize.length() + 1, charSequenceEllipsize.length() + 1 + str.length(), 33);
            q10.t tVar = (q10.t) n0.c(q10.t.class);
            TextView textView4 = aVar.f134849p;
            ((d0) tVar).getClass();
            e3.a(spannableStringI, textView4);
        } catch (Exception e16) {
            this.f134857g.getClass();
            m2.e("MicroMsg.ContactDataItem", "fillingViewItem Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
