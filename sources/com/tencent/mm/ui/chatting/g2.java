package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes6.dex */
public class g2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ h2 f188547d;

    public g2(h2 h2Var) {
        this.f188547d = h2Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        h2 h2Var = this.f188547d;
        Drawable drawable = h2Var.f189581c.getContext().getResources().getDrawable(R.drawable.b8i);
        drawable.setBounds(0, 0, lk.a(h2Var.f189581c.getContext(), 8), lk.a(h2Var.f189581c.getContext(), 8));
        y45.n nVar = new y45.n(drawable, 1);
        SpannableString spannableString = new SpannableString("@");
        spannableString.setSpan(nVar, 0, 1, 33);
        com.tencent.mm.sdk.platformtools.m2.j("ChatCustomFooter", "setReddotText\uff1a%s", h2Var.f189580b.f17830d);
        TextView textView = h2Var.f189579a;
        StringBuilder sb6 = new StringBuilder();
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = h2Var.f189581c.getContext();
        String str = h2Var.f189580b.f17829c;
        ((w90.e) xVar).getClass();
        sb6.append((Object) com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
        sb6.append(" ");
        textView.setText(TextUtils.concat(sb6.toString(), spannableString));
    }
}
