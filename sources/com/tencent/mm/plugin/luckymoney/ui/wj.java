package com.tencent.mm.plugin.luckymoney.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import wq4.em3;
import wq4.fm3;

/* loaded from: classes10.dex */
public abstract class wj {
    public static void a(Context context, ViewGroup viewGroup, com.tencent.mm.plugin.luckymoney.model.b6 b6Var, tj tjVar) {
        if (b6Var == null) {
            return;
        }
        b(context, viewGroup, b6Var, tjVar, b6Var.f136539f);
    }

    public static void b(Context context, ViewGroup viewGroup, com.tencent.mm.plugin.luckymoney.model.b6 b6Var, tj tjVar, String str) {
        fm3 fm3Var;
        int i16;
        int i17;
        int i18;
        int i19;
        if (viewGroup == null || b6Var == null) {
            return;
        }
        if (b6Var.f136537d == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyOperationViewMgr", "operInfo enable:" + b6Var.f136537d, null);
            viewGroup.setVisibility(8);
            return;
        }
        if (!b6Var.f136539f.equalsIgnoreCase(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyOperationViewMgr", "not match type:" + b6Var.f136539f + ", " + str, null);
            viewGroup.setVisibility(8);
            return;
        }
        if (str.equalsIgnoreCase("Text") || str.equalsIgnoreCase("Native")) {
            vj vjVar = new vj();
            vjVar.f138927a = tjVar;
            if (com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f136538e)) {
                return;
            }
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.bv9, viewGroup, true);
            TextView textView = (TextView) viewInflate.findViewById(R.id.j71);
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.j70);
            if (com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f136542i)) {
                imageView.setVisibility(8);
            } else {
                com.tencent.mm.plugin.luckymoney.model.z4.u(imageView, b6Var.f136542i, null, false);
                imageView.setVisibility(0);
            }
            tj tjVar2 = vjVar.f138927a;
            if (tjVar2 == null || (i17 = tjVar2.f138844b) == Integer.MIN_VALUE) {
                textView.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.h2));
            } else {
                textView.setTextSize(0, i17);
            }
            textView.setGravity(17);
            textView.setText(b6Var.f136538e);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f136540g)) {
                textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.vo));
                textView.setOnClickListener(new uj(vjVar, b6Var, context));
            }
            tj tjVar3 = vjVar.f138927a;
            if (tjVar3 != null && (i16 = tjVar3.f138843a) != Integer.MIN_VALUE) {
                textView.setTextColor(i16);
            }
            viewGroup.setVisibility(0);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 14, 0, 0, 0, 1, Integer.valueOf(b6Var.f136541h));
            tj tjVar4 = vjVar.f138927a;
            if (tjVar4 != null) {
                tq4.tf.a(tjVar4.f138846d, 0);
                em3 em3Var = vjVar.f138927a.f138848f;
                if (em3Var == null || (fm3Var = em3Var.f398299g) == null || com.tencent.mm.sdk.platformtools.x8.K0(fm3Var.f399170g)) {
                    return;
                }
                i13.h.a(65, vjVar.f138927a.f138848f.f398299g.f399170g);
                return;
            }
            return;
        }
        if (str.equalsIgnoreCase("Pic")) {
            pj pjVar = new pj();
            pjVar.f138687a = tjVar;
            if (com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f136538e)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LuckyMoneyOperationViewMgr", "BannerPicOperationView attach iconUrl null", null);
                viewGroup.setVisibility(8);
                return;
            }
            ImageView imageView2 = new ImageView(context);
            imageView2.setScaleType(ImageView.ScaleType.FIT_XY);
            com.tencent.mm.plugin.luckymoney.model.z4.u(imageView2, b6Var.f136538e, null, false);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f136540g)) {
                imageView2.setOnClickListener(new oj(pjVar, b6Var, context));
            }
            imageView2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            viewGroup.addView(imageView2);
            viewGroup.setVisibility(0);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 14, 0, 0, 0, 1, Integer.valueOf(b6Var.f136541h));
            tj tjVar5 = pjVar.f138687a;
            if (tjVar5 != null) {
                tq4.tf.a(tjVar5.f138846d, 0);
                return;
            }
            return;
        }
        if (str.equalsIgnoreCase("Appid")) {
            sj sjVar = new sj();
            sjVar.f138811a = tjVar;
            if (com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f136538e)) {
                return;
            }
            TextView textView2 = new TextView(context);
            tj tjVar6 = sjVar.f138811a;
            if (tjVar6 == null || (i19 = tjVar6.f138843a) == Integer.MIN_VALUE) {
                textView2.setTextColor(context.getResources().getColor(R.color.a_w));
            } else {
                textView2.setTextColor(i19);
            }
            tj tjVar7 = sjVar.f138811a;
            if (tjVar7 == null || (i18 = tjVar7.f138844b) == Integer.MIN_VALUE) {
                textView2.setTextSize(0, context.getResources().getDimensionPixelSize(R.dimen.h2));
            } else {
                textView2.setTextSize(0, i18);
            }
            textView2.setGravity(17);
            textView2.setText(b6Var.f136538e);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(b6Var.f136540g)) {
                textView2.setOnClickListener(new rj(sjVar, b6Var, context));
            }
            viewGroup.addView(textView2, new ViewGroup.LayoutParams(-2, -2));
            viewGroup.setVisibility(0);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11701, 14, 0, 0, 0, 1, Integer.valueOf(b6Var.f136541h));
        }
    }
}
