package com.tencent.mm.plugin.finder.profile.filter;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class d implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollectionFilterView f116437d;

    public d(FinderCollectionFilterView finderCollectionFilterView) {
        this.f116437d = finderCollectionFilterView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/filter/FinderCollectionFilterView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderCollectionFilterView.f116418h;
        FinderCollectionFilterView finderCollectionFilterView = this.f116437d;
        finderCollectionFilterView.getClass();
        m2.j("Finder.FinderCollectionFilterView", "handleMoreClick", null);
        Intent intent = new Intent();
        b bVar = finderCollectionFilterView.f116419d;
        if (bVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        intent.putExtra("finder_username", bVar.f116434c);
        b bVar2 = finderCollectionFilterView.f116419d;
        if (bVar2 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        com.tencent.mm.protobuf.g gVarA = bVar2.f116433b.a();
        intent.putExtra("KEY_LAST_BUFFER", gVarA != null ? gVarA.g() : null);
        b bVar3 = finderCollectionFilterView.f116419d;
        if (bVar3 == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        intent.putExtra("finder_collection_business_type", bVar3.f116433b.c());
        j0 j0Var = (j0) n0.c(j0.class);
        Context context = finderCollectionFilterView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        j0Var.Xd(context, intent);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/profile/filter/FinderCollectionFilterView$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
