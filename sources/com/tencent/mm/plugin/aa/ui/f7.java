package com.tencent.mm.plugin.aa.ui;

import android.content.res.Resources;
import android.text.SpannableString;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class f7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f68452d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f68453e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ wq4.d0 f68454f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68455g;

    public f7(PaylistAAUI paylistAAUI, TextView textView, String str, wq4.d0 d0Var) {
        this.f68455g = paylistAAUI;
        this.f68452d = textView;
        this.f68453e = str;
        this.f68454f = d0Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        TextView textView = this.f68452d;
        if (textView.getMeasuredWidth() != 0) {
            StringBuilder sb6 = new StringBuilder("  ");
            PaylistAAUI paylistAAUI = this.f68455g;
            sb6.append(paylistAAUI.getString(R.string.hgw));
            String string = sb6.toString();
            String str = string + (" " + this.f68453e + " ");
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            AppCompatActivity context = paylistAAUI.getContext();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(context, str);
            int i16 = PaylistAAUI.S;
            paylistAAUI.g7(textView, spannableStringI, string, this.f68454f);
        }
    }
}
