package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderDescPanelUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import org.json.JSONException;
import wq4.al2;
import wq4.n85;

/* loaded from: classes2.dex */
public final class ca implements com.tencent.mm.plugin.finder.view.v2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f97504a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97505b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ od f97506c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97507d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f97508e;

    public ca(View view, c75.s0 s0Var, od odVar, BaseFinderFeed baseFinderFeed, int i16) {
        this.f97504a = view;
        this.f97505b = s0Var;
        this.f97506c = odVar;
        this.f97507d = baseFinderFeed;
        this.f97508e = i16;
    }

    @Override // com.tencent.mm.plugin.finder.view.v2
    public final void onDismiss() throws JSONException {
        this.f97504a.setTag(Boolean.FALSE);
        c75.s0 s0Var = this.f97505b;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) s0Var.f20435i;
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        fk2.f3.xd((fk2.f3) mVarC, baseFinderFeed.getFeedObject().getId(), 2, 3L, "", al2VarJ3, 0L, null, null, 224, null);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        n85 n85Var = (n85) ((y80.e) eVar).da(context2, 14, n85.class);
        if (n85Var != null) {
            n85Var.f405500d = 1;
            n85Var.f405508o = (int) (SystemClock.elapsedRealtime() - n85Var.f405511r);
            n85Var.f405505i = 1;
        }
        rp4.a aVar = rp4.a.f347724a;
        Context context3 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        aVar.a(context3);
        com.tencent.mm.plugin.finder.assist.r7.f97043b = 0;
        fk2.n3.f230499b = 0L;
        Context context4 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context4 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        FinderDescPanelUIC finderDescPanelUIC = (FinderDescPanelUIC) zVar.a((AppCompatActivity) context4).e(FinderDescPanelUIC.class);
        if (finderDescPanelUIC != null) {
            finderDescPanelUIC.M3(s0Var);
        }
        fk2.n3 n3Var = fk2.n3.f230498a;
        od odVar = this.f97506c;
        MMActivity f115726d = odVar.f98484f.getF115726d();
        BaseFinderFeed baseFinderFeed2 = this.f97507d;
        n3Var.c(f115726d, "menu_outside", baseFinderFeed2.getItemId(), this.f97508e);
        n3Var.d(odVar.f98484f.getF115726d(), baseFinderFeed2.getItemId(), this.f97508e);
    }
}
