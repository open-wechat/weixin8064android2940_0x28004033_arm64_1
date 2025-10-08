package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class e3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f109899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vi0.i f109900e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderLiveCameraOptBeautyPowerfulDetailsViewV2 f109901f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f109902g;

    public e3(l3 l3Var, vi0.i iVar, FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2, int i16) {
        this.f109899d = l3Var;
        this.f109900e = iVar;
        this.f109901f = finderLiveCameraOptBeautyPowerfulDetailsViewV2;
        this.f109902g = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        View view2 = this.f109899d.f110088i;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        vi0.d.f381963a.d(vi0.b.f381950e, this.f109900e.f382008f);
        FinderLiveCameraOptBeautyPowerfulDetailsViewV2 finderLiveCameraOptBeautyPowerfulDetailsViewV2 = this.f109901f;
        finderLiveCameraOptBeautyPowerfulDetailsViewV2.setSelectedEffect((vi0.i) ph5.n0.Y(finderLiveCameraOptBeautyPowerfulDetailsViewV2.getEffectItems(), this.f109902g));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveCameraOptBeautyPowerfulDetailsViewV2$BeautyAdapter$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
