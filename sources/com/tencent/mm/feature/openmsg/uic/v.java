package com.tencent.mm.feature.openmsg.uic;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes6.dex */
public final class v extends ob3.a {

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f63431f = oh5.h.a(p.f63419d);

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f63432d;

    /* renamed from: e, reason: collision with root package name */
    public r60.j f63433e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f63432d = oh5.h.a(new u(this));
    }

    public static final void I3(v vVar, int i16) {
        ViewGroup.LayoutParams layoutParams = vVar.J3().b().getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = i16;
        vVar.J3().b().setLayoutParams(marginLayoutParams);
    }

    public final hl.a J3() {
        return (hl.a) ((oh5.n) this.f63432d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        ft4.f fVarD3 = D3();
        if (fVarD3 != null) {
            fVarD3.r(getActivity(), new t(this));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        r60.j jVar = this.f63433e;
        if (jVar != null) {
            jVar.f342744d.clear();
            jVar.f342742b = null;
        }
    }
}
