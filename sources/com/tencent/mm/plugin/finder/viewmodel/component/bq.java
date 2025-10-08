package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import wq4.al2;

/* loaded from: classes2.dex */
public final class bq extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f125884d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bq(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125884d = "FinderLiveFeedReportLiftUIC";
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f125884d, "[FinderLiveFeedReportLiftUIC] onStop", null);
        dz0.qa qaVar = (dz0.qa) bv4.n0.c(dz0.qa.class);
        AppCompatActivity context = getActivity();
        pp2.k9 k9VarWc = ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).Wc(getActivity());
        al2 al2VarJ3 = k9VarWc != null ? ((jz) k9VarWc).J3() : null;
        ((f12.a1) qaVar).getClass();
        kotlin.jvm.internal.o.g(context, "context");
        qb2.x5.f335102a.e(context, null, al2VarJ3, true);
    }
}
