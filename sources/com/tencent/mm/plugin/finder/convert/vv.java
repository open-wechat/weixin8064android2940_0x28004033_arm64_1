package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes2.dex */
public final class vv extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.e78;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        sf2.o6 item = (sf2.o6) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.t5b);
        TextView textView2 = (TextView) holder.n(R.id.t5c);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        sf2.n6 n6Var = item.f355511d;
        textView.setText(n6Var.f355487a);
        kotlin.jvm.internal.o.d(textView2);
        com.tencent.mm.ui.sj.a(textView2);
        int i18 = n6Var.f355494h;
        int i19 = 0;
        while (i18 > 0) {
            i18 /= 10;
            i19++;
        }
        String str = n6Var.f355488b;
        if (i19 > 0 && str.length() >= i19) {
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            Object obj = u3.j.f369215a;
            int iA = u3.f.a(context, R.color.f35342m);
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(iA), 0, i19, 33);
            str = spannableString;
        }
        textView2.setText(str);
    }
}
