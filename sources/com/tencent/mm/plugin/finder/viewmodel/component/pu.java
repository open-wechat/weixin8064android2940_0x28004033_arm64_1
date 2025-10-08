package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.drawable.ColorDrawable;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.vas.VASActivity;
import com.tencent.mm.ui.vas.VASCommonFragment;

/* loaded from: classes2.dex */
public final class pu extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ru f127446d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pu(ru ruVar) {
        super(1);
        this.f127446d = ruVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        VASActivity vASActivity;
        ru ruVar = this.f127446d;
        ruVar.a();
        VASCommonFragment vASCommonFragment = ruVar.f127688f;
        if (vASCommonFragment != null && (vASActivity = vASCommonFragment.f197740p) != null) {
            d05.z zVar = d05.z.f207384a;
            com.tencent.mm.plugin.finder.activity.poi.uic.n1 n1Var = (com.tencent.mm.plugin.finder.activity.poi.uic.n1) zVar.a(vASActivity).a(com.tencent.mm.plugin.finder.activity.poi.uic.n1.class);
            ColorDrawable colorDrawable = new ColorDrawable(com.tencent.mm.sdk.platformtools.a3.a(R.color.aaw));
            n1Var.getClass();
            n1Var.f11286m = colorDrawable;
            View viewFindViewById = n1Var.getActivity().findViewById(R.id.f40819dg3);
            if (viewFindViewById != null) {
                viewFindViewById.setBackground(colorDrawable);
            }
            androidx.lifecycle.c1 c1VarA = zVar.a(vASActivity).a(com.tencent.mm.plugin.finder.activity.poi.uic.u0.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            com.tencent.mm.plugin.finder.activity.poi.uic.u0 u0Var = (com.tencent.mm.plugin.finder.activity.poi.uic.u0) c1VarA;
            u0Var.f96296x = new ku(ruVar);
            u0Var.f96295w = new lu(ruVar);
            u0Var.A = new mu(ruVar);
            u0Var.f96297y = Boolean.valueOf(vASActivity.getIntent().getBooleanExtra("key_show_take_car_button", false));
            u0Var.f96298z = new nu(ruVar);
            u0Var.B = new ou(ruVar);
            bo2.q qVar = ruVar.f127689g;
            if (qVar != null) {
                qVar.u(true);
            }
            vASActivity.setBounceEnabled(false);
        }
        return oh5.f0.f319900a;
    }
}
