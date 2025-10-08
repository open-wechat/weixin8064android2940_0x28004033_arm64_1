package com.tencent.mm.ui.contact.item;

import android.content.Context;
import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f194018d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u f194019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f194020f;

    public x(z zVar, s sVar, u uVar, Context context) {
        this.f194018d = sVar;
        this.f194019e = uVar;
        this.f194020f = context;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.lang.CharSequence] */
    @Override // java.lang.Runnable
    public void run() {
        CharSequence charSequenceEllipsize;
        String strEllipsize;
        u uVar = this.f194019e;
        s sVar = this.f194018d;
        Context context = this.f194020f;
        try {
            int measuredWidth = ((ViewGroup) sVar.f194002c.getParent()).getMeasuredWidth();
            if (measuredWidth == 0) {
                return;
            }
            String str = "@" + uVar.D;
            int iH = is4.a.h(context, R.dimen.f36443b3);
            TextView textView = new TextView(context);
            float f16 = iH;
            textView.getPaint().setTextSize(f16);
            float fMeasureText = textView.getPaint().measureText(" " + str);
            textView.getPaint().setTextSize(sVar.f194002c.getTextSize());
            double d16 = (double) measuredWidth;
            if (fMeasureText >= 0.6d * d16) {
                charSequenceEllipsize = TextUtils.ellipsize(uVar.f193895x, textView.getPaint(), (float) (d16 * 0.4d), TextUtils.TruncateAt.END);
                float fMeasureText2 = textView.getPaint().measureText(charSequenceEllipsize.toString());
                textView.getPaint().setTextSize(f16);
                strEllipsize = TextUtils.ellipsize(str, textView.getPaint(), (measuredWidth - fMeasureText2) - 20.0f, TextUtils.TruncateAt.END);
            } else {
                charSequenceEllipsize = TextUtils.ellipsize(uVar.f193895x, textView.getPaint(), measuredWidth - fMeasureText, TextUtils.TruncateAt.END);
                strEllipsize = str;
            }
            ((w90.e) ((x90.x) bv4.n0.c(x90.x.class))).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, ((Object) charSequenceEllipsize) + " " + ((Object) strEllipsize));
            ColorStateList colorStateListE = is4.a.e(context, R.color.f35367a7);
            spannableStringI.setSpan(new TextAppearanceSpan(null, 0, iH, colorStateListE, colorStateListE), charSequenceEllipsize.length() + 1, charSequenceEllipsize.length() + 1 + strEllipsize.length(), 33);
            spannableStringI.setSpan(new mu4.a(iH), charSequenceEllipsize.length() + 1, charSequenceEllipsize.length() + 1 + strEllipsize.length(), 33);
            e3.a(spannableStringI, sVar.f194002c);
        } catch (Exception e16) {
            m2.e("MicroMsg.ContactDataItemDelegate", "fillingViewItem Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
