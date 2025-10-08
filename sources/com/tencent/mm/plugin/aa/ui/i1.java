package com.tencent.mm.plugin.aa.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class i1 implements com.tencent.mm.ui.contact.item.c {

    /* renamed from: a */
    public final /* synthetic */ j1 f68486a;

    public i1(j1 j1Var) {
        this.f68486a = j1Var;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public View a(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.ac, viewGroup, false);
        g1 g1Var = this.f68486a.C;
        g1Var.f68458a = viewInflate.findViewById(R.id.mjb);
        g1Var.f68459b = viewInflate.findViewById(R.id.mjc);
        g1Var.f68464g = (CheckBox) viewInflate.findViewById(R.id.mie);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.a_4);
        g1Var.f68460c = imageView;
        imageView.setImportantForAccessibility(2);
        g1Var.f68461d = (TextView) viewInflate.findViewById(R.id.ovg);
        g1Var.f68462e = (TextView) viewInflate.findViewById(R.id.nr3);
        g1Var.f68463f = (TextView) viewInflate.findViewById(R.id.cut);
        viewInflate.setTag(g1Var);
        return viewInflate;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public boolean b(Context context, View view, com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.item.c
    public void c(Context context, com.tencent.mm.ui.contact.item.b bVar, com.tencent.mm.ui.contact.item.d dVar, boolean z16, boolean z17) {
        g1 g1Var = (g1) bVar;
        j1 j1Var = (j1) dVar;
        String str = j1Var.f193896y;
        if (str == null || str.length() <= 0) {
            g1Var.f68460c.setImageResource(R.drawable.bhm);
        } else {
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(g1Var.f68460c, j1Var.f193896y, 0.1f);
        }
        if (x8.J0(j1Var.f193895x)) {
            g1Var.f68461d.setVisibility(8);
        } else {
            g1Var.f68461d.setText(j1Var.f193895x);
            g1Var.f68461d.setVisibility(0);
            g1Var.f68461d.setSingleLine(false);
        }
        j1 j1Var2 = this.f68486a;
        if (j1Var2.f193914e) {
            if (z16) {
                g1Var.f68464g.setChecked(true);
                g1Var.f68464g.setEnabled(false);
                g1Var.f68464g.setBackgroundResource(oj.C() ? R.raw.checkbox_selected_grey_dark : R.raw.checkbox_selected_grey);
            } else if (j1.g(j1Var2, j1Var)) {
                g1Var.f68464g.setChecked(false);
                g1Var.f68464g.setEnabled(false);
            } else {
                g1Var.f68464g.setChecked(z17);
                g1Var.f68464g.setEnabled(true);
            }
            g1Var.f68464g.setVisibility(0);
        } else {
            g1Var.f68464g.setVisibility(8);
        }
        if (j1Var2.f193918i) {
            g1Var.f68458a.setBackgroundResource(R.drawable.q6);
        } else {
            g1Var.f68458a.setBackgroundResource(R.drawable.u);
        }
        g1Var.f68463f.post(new h1(this, g1Var, context));
        String str2 = j1Var2.f193915f;
        if (j1Var.A.L0() == 1) {
            g1Var.f68463f.setVisibility(0);
            g1Var.f68463f.setText(context.getString(R.string.o));
        } else if (x8.K0(str2)) {
            g1Var.f68463f.setVisibility(8);
        } else {
            g1Var.f68463f.setVisibility(0);
            g1Var.f68463f.setText(str2);
        }
        if (!j1.g(j1Var2, j1Var)) {
            g1Var.f68461d.setAlpha(1.0f);
            g1Var.f68463f.setAlpha(1.0f);
            g1Var.f68460c.setAlpha(1.0f);
            g1Var.f68462e.setVisibility(4);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactDataItem", "data.username\uff1a%s", j1Var.f193896y);
            return;
        }
        g1Var.f68461d.setAlpha(0.3f);
        g1Var.f68463f.setAlpha(0.3f);
        g1Var.f68460c.setAlpha(0.3f);
        String strA = vx0.g.a(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(j1Var.f193896y, true));
        g1Var.f68462e.setVisibility(0);
        g1Var.f68462e.setText(strA);
        g1Var.f68462e.setTextSize(12.0f);
        g1Var.f68462e.setTextColor(context.getResources().getColor(R.color.a0m));
        g1Var.f68462e.setAlpha(0.3f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactDataItem", "data.username\uff1a%s,subName:%s", j1Var.f193896y, strA);
    }
}
