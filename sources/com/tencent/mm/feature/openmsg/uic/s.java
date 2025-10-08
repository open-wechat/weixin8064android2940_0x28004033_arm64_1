package com.tencent.mm.feature.openmsg.uic;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialCollection;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import java.util.ArrayList;
import ra1.w0;

/* loaded from: classes6.dex */
public final class s implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f63425d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v f63426e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppBrandOpenMaterialCollection f63427f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ s60.b f63428g;

    public s(ArrayList arrayList, v vVar, AppBrandOpenMaterialCollection appBrandOpenMaterialCollection, s60.b bVar) {
        this.f63425d = arrayList;
        this.f63426e = vVar;
        this.f63427f = appBrandOpenMaterialCollection;
        this.f63428g = bVar;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        w0 w0Var;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = ((o) this.f63425d.get(i16 - ((c75.n0) adapter).X())).f63418d;
        v vVar = this.f63426e;
        r60.j jVar = vVar.f63433e;
        if (jVar != null && (w0Var = jVar.f342741a) != null) {
            ((va1.f) w0Var).f(appBrandOpenMaterialDetailModel);
        }
        ft4.f fVarD3 = vVar.D3();
        if (fVarD3 != null) {
            AppBrandOpenMaterialCollection appBrandOpenMaterialCollection = this.f63427f;
            kotlin.jvm.internal.o.d(appBrandOpenMaterialCollection);
            s60.b bVar = this.f63428g;
            fVarD3.v(new s60.a(appBrandOpenMaterialDetailModel, appBrandOpenMaterialCollection, bVar.f352129c, bVar.f352130d));
        }
    }
}
