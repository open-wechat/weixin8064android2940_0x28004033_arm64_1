package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.view.drawer.FinderDraggableLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderHorizontalVideoDrawerUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderSpeedControlUIC;
import com.tencent.mm.plugin.finder.viewmodel.component.b60;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class p9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f98547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ od f98548e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p9(c75.s0 s0Var, od odVar) {
        super(0);
        this.f98547d = s0Var;
        this.f98548e = odVar;
    }

    @Override // di5.a
    public Object invoke() throws JSONException, Resources.NotFoundException {
        d05.u uVar = d05.u.f207372a;
        c75.s0 s0Var = this.f98547d;
        Context context = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        FinderHorizontalVideoDrawerUIC finderHorizontalVideoDrawerUIC = (FinderHorizontalVideoDrawerUIC) uVar.b(context).e(FinderHorizontalVideoDrawerUIC.class);
        if (finderHorizontalVideoDrawerUIC != null && finderHorizontalVideoDrawerUIC.f125553g) {
            FinderDraggableLayout.p(finderHorizontalVideoDrawerUIC.D3(), 0, false, null, false, null, 31, null);
            finderHorizontalVideoDrawerUIC.f125553g = false;
        }
        Context context2 = s0Var.f20431e;
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        if (((FinderSpeedControlUIC) uVar.b(context2).a(FinderSpeedControlUIC.class)).f125642y) {
            this.f98548e.H(s0Var);
        }
        ((FinderSpeedControlUIC) uVar.b(context2).a(FinderSpeedControlUIC.class)).E3(s0Var);
        b60 b60Var = (b60) uVar.b(context2).a(b60.class);
        b60Var.getClass();
        if (rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_SPEED_GUIDE_INT, 0) <= 3 && b60Var.f125819e) {
            b60Var.f125819e = false;
        }
        return oh5.f0.f319900a;
    }
}
