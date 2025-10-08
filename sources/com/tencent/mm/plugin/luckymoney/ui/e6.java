package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e6 extends f6 {

    /* renamed from: g, reason: collision with root package name */
    public final Context f138207g;

    public e6(Context context) {
        super(context);
        this.f138207g = context;
    }

    @Override // android.widget.Adapter
    public View getView(int i16, View view, ViewGroup viewGroup) {
        d6 d6Var;
        if (view == null) {
            view = this.f138261f.inflate(R.layout.bup, viewGroup, false);
            d6Var = new d6(this);
            d6Var.f138170a = (TextView) view.findViewById(R.id.j37);
            d6Var.f138171b = (TextView) view.findViewById(R.id.j38);
            d6Var.f138172c = (TextView) view.findViewById(R.id.f42179j31);
            d6Var.f138174e = (TextView) view.findViewById(R.id.f42180j32);
            d6Var.f138173d = (ImageView) view.findViewById(R.id.f42182j34);
            view.setTag(d6Var);
        } else {
            d6Var = (d6) view.getTag();
        }
        com.tencent.mm.plugin.luckymoney.model.b4 item = getItem(i16);
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(item.f136531v);
        Context context = this.f138207g;
        if (zK0) {
            com.tencent.mm.plugin.luckymoney.model.z4.E(context, d6Var.f138170a, item.f136516d);
        } else {
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = item.f136516d + item.f136531v;
            float textSize = d6Var.f138170a.getTextSize();
            ((w90.e) xVar).getClass();
            SpannableString spannableStringJ = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize);
            x90.x xVar2 = (x90.x) bv4.n0.c(x90.x.class);
            String str2 = item.f136516d;
            float textSize2 = d6Var.f138170a.getTextSize();
            ((w90.e) xVar2).getClass();
            SpannableString spannableStringJ2 = com.tencent.mm.pluginsdk.ui.span.a0.j(context, str2, textSize2);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannableStringJ);
            spannableStringBuilder.setSpan(new com.tencent.mm.plugin.wallet_core.ui.d7("#FA9D3B", new c6(this)), spannableStringJ2.length(), spannableStringJ.length(), 18);
            d6Var.f138170a.setText(spannableStringBuilder);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(item.f136532w)) {
            d6Var.f138174e.setVisibility(8);
        } else {
            d6Var.f138174e.setVisibility(0);
            d6Var.f138174e.setText(item.f136532w);
        }
        d6Var.f138171b.setText(item.f136519g);
        d6Var.f138172c.setText(context.getString(R.string.gna, com.tencent.mm.wallet_core.ui.r1.o(item.f136518f / 100.0d)));
        int i17 = item.f136520h;
        if (i17 == 1) {
            d6Var.f138173d.setImageResource(R.drawable.c_h);
            d6Var.f138173d.setVisibility(0);
        } else if (i17 == 2) {
            d6Var.f138173d.setImageResource(R.drawable.c__);
            d6Var.f138173d.setVisibility(0);
        } else if (i17 == 3) {
            d6Var.f138173d.setImageResource(R.raw.lucky_money_exclusive_hb);
            d6Var.f138173d.setVisibility(0);
        } else {
            d6Var.f138173d.setVisibility(8);
        }
        return view;
    }
}
