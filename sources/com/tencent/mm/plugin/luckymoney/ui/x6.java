package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class x6 extends f6 {

    /* renamed from: g, reason: collision with root package name */
    public final Context f139007g;

    public x6(Context context) {
        super(context);
        this.f139007g = null;
        this.f139007g = context;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        w6 w6Var;
        if (view == null) {
            view = this.f138261f.inflate(R.layout.bur, viewGroup, false);
            w6Var = new w6(this);
            w6Var.f138976a = (TextView) view.findViewById(R.id.j3b);
            w6Var.f138979d = (TextView) view.findViewById(R.id.j3_);
            w6Var.f138977b = (TextView) view.findViewById(R.id.j3a);
            w6Var.f138978c = (TextView) view.findViewById(R.id.j39);
            view.setTag(w6Var);
        } else {
            w6Var = (w6) view.getTag();
        }
        com.tencent.mm.plugin.luckymoney.model.b4 item = getItem(i16);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(item.f136531v);
        Context context = this.f139007g;
        if (zK0) {
            com.tencent.mm.plugin.luckymoney.model.z4.E(context, w6Var.f138976a, item.f136521i);
        } else {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = item.f136521i + item.f136531v;
            float textSize = w6Var.f138976a.getTextSize();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = item.f136521i;
            float textSize2 = w6Var.f138976a.getTextSize();
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringJ);
            spannableStringBuilder.setSpan(new com.tencent.mm.plugin.wallet_core.ui.d7("#FA9D3B", new u6(this)), spannableStringJ2.length(), spannableStringJ.length(), 18);
            w6Var.f138976a.setText(spannableStringBuilder);
        }
        w6Var.f138977b.setText(item.f136522m);
        w6Var.f138978c.setText(context.getString(R.string.gjc, com.tencent.mm.wallet_core.ui.r1.o(item.f136523n / 100.0d)));
        w6Var.f138978c.postDelayed(new v6(this, w6Var), 20L);
        String string = context.getString(R.string.gnt, Long.valueOf(item.f136525p), Long.valueOf(item.f136524o));
        if (item.f136526q == 5) {
            string = context.getString(R.string.gnu) + " " + string;
        }
        w6Var.f138979d.setText(string);
        return view;
    }
}
