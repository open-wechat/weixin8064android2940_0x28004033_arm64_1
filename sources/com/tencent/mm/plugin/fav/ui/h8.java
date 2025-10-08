package com.tencent.mm.plugin.fav.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class h8 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ p8 f95497d;

    /* renamed from: e */
    public final /* synthetic */ a02.a f95498e;

    /* renamed from: f */
    public final /* synthetic */ int f95499f;

    /* renamed from: g */
    public final /* synthetic */ int f95500g;

    public h8(p8 p8Var, a02.a aVar, int i16, int i17) {
        this.f95497d = p8Var;
        this.f95498e = aVar;
        this.f95499f = i16;
        this.f95500g = i17;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        u7 u7Var = this.f95497d.f95658i;
        if (u7Var != null) {
            int i16 = this.f95499f;
            int i17 = this.f95500g;
            kotlin.jvm.internal.o.d(view);
            f7 f7Var = (f7) u7Var;
            a02.a tagInfo = this.f95498e;
            kotlin.jvm.internal.o.g(tagInfo, "tagInfo");
            if (!vz1.o1.E()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavTopFilter", "[onLongClick] use new tag = false", null);
            } else if (tagInfo.field_id != -1) {
                String str = tagInfo.field_name;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopFilter", "[onLongClick] long click tag content, content = " + str, null);
                    o55.r rVar = new o55.r(f7Var.f95253a.f95674a, view);
                    rVar.C = true;
                    q7 q7Var = f7Var.f95253a;
                    rVar.f316751y = new b7(1, q7Var, 2);
                    rVar.f316750x = new e7(1, q7Var, str, rVar, 2, i16, i17);
                    int[] iArr = new int[2];
                    view.getLocationInWindow(iArr);
                    int i18 = iArr[0];
                    int i19 = iArr[1];
                    int measuredHeight = view.getMeasuredHeight();
                    int measuredWidth = view.getMeasuredWidth();
                    if (measuredHeight == 0 || measuredWidth == 0) {
                        view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                        view.getMeasuredHeight();
                        measuredWidth = view.getMeasuredWidth();
                    }
                    rVar.n((measuredWidth / 2) + i18, i19);
                }
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/fav/ui/FavTopMenuAdapter$onBindViewHolder$5", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
