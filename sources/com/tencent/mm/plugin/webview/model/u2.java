package com.tencent.mm.plugin.webview.model;

import android.content.Context;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;
import wq4.vi5;

/* loaded from: classes6.dex */
public final class u2 {

    /* renamed from: a */
    public final Context f173064a;

    /* renamed from: b */
    public final wd1.c0 f173065b;

    /* renamed from: c */
    public final wd1.o f173066c;

    /* renamed from: d */
    public a3 f173067d;

    /* renamed from: e */
    public vi5 f173068e;

    /* renamed from: f */
    public final ArrayList f173069f;

    /* renamed from: g */
    public boolean f173070g;

    /* renamed from: h */
    public int f173071h;

    /* renamed from: i */
    public int f173072i;

    /* renamed from: j */
    public String f173073j;

    /* renamed from: k */
    public String f173074k;

    /* renamed from: l */
    public final /* synthetic */ b3 f173075l;

    public u2(b3 b3Var, Context context, wd1.c0 container) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(container, "container");
        this.f173075l = b3Var;
        this.f173064a = context;
        this.f173065b = container;
        l2 l2Var = new l2(this);
        com.tencent.mm.plugin.appbrand.platform.window.activity.r0 r0Var = new com.tencent.mm.plugin.appbrand.platform.window.activity.r0();
        r0Var.y(r0Var.f82549d);
        this.f173066c = new wd1.o(context, r0Var, l2Var);
        this.f173069f = new ArrayList();
        this.f173073j = "";
        this.f173074k = "";
    }

    public final void a(vi5 vi5Var, wd1.o oVar, List list, boolean z16, int i16) {
        oVar.setSelectListItem(list);
        Context context = this.f173064a;
        if (!z16 && i16 > list.size()) {
            oVar.setFunctionButtonText(context.getResources().getString(R.string.l8a));
            oVar.setFunctionButtonTextColor(context.getResources().getColor(R.color.vo));
            oVar.setFunctionButtonOnClickListener(new k2(this, this.f173075l));
        } else {
            if (z16) {
                oVar.setFunctionButtonText("");
            } else {
                oVar.setFunctionButtonText(context.getResources().getString(R.string.l8a));
                oVar.setFunctionButtonTextColor(context.getResources().getColor(R.color.BW_0_Alpha_0_3));
            }
            oVar.setFunctionButtonOnClickListener(null);
        }
    }
}
