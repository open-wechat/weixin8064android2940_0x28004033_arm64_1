package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.fragment.FinderHomeTabFragment;
import com.tencent.mm.ui.vas.VASCommonFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class iu extends co2.i {

    /* renamed from: b, reason: collision with root package name */
    public final Context f126702b;

    /* renamed from: c, reason: collision with root package name */
    public View f126703c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ru f126704d;

    public iu(ru ruVar, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f126704d = ruVar;
        this.f126702b = context;
    }

    @Override // co2.i
    public View a() {
        if (this.f126703c == null) {
            View view = new View(this.f126702b);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            if (!this.f126704d.f127693n) {
                view.setBackgroundColor(view.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setOnClickListener(new hu(this));
            }
            this.f126703c = view;
        }
        return this.f126703c;
    }

    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) throws Resources.NotFoundException {
        float f17;
        View container;
        VASCommonFragment vASCommonFragment;
        View view;
        com.tencent.mm.plugin.finder.activity.poi.uic.m1 m1Var;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        ru ruVar = this.f126704d;
        VASCommonFragment vASCommonFragment2 = ruVar.f127688f;
        if (vASCommonFragment2 != null && (m1Var = (com.tencent.mm.plugin.finder.activity.poi.uic.m1) d05.z.f207384a.b(vASCommonFragment2).e(com.tencent.mm.plugin.finder.activity.poi.uic.m1.class)) != null) {
            int i16 = (int) f16;
            if (!m1Var.M3().isEmpty()) {
                FinderHomeTabFragment fragment = m1Var.getActiveFragment();
                kotlin.jvm.internal.o.g(fragment, "fragment");
                com.tencent.mm.plugin.finder.activity.poi.uic.f1 f1Var = (com.tencent.mm.plugin.finder.activity.poi.uic.f1) d05.z.f207384a.b(fragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.f1.class);
                if (f1Var != null) {
                    f1Var.G3().f101166n.setParentTranslation(i16);
                }
            }
        }
        int height = 0;
        if (ruVar.f127693n) {
            f17 = 0.0f;
        } else {
            View view2 = this.f126703c;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            float borderExpand = layout.getBorderExpand();
            float borderPeek = layout.getCanPeek() ? layout.getBorderPeek() : layout.getBorderClose();
            float f18 = (borderPeek - f16) / (borderPeek - borderExpand);
            if (f18 > 1.0f) {
                f18 = 1.0f;
            }
            if (0.0f >= f18) {
                f18 = 0.0f;
            }
            View view3 = this.f126703c;
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Float.valueOf(f18));
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            f17 = 0.0f;
            if ((f18 == 0.0f) && (view = this.f126703c) != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPoiDrawer$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        bo2.q qVar = ruVar.f127689g;
        float translation = qVar != null ? qVar.getTranslation() : f17;
        bo2.q qVar2 = ruVar.f127689g;
        if (translation < (qVar2 != null ? qVar2.getBorderPeek() : f17) && (vASCommonFragment = ruVar.f127688f) != null) {
            com.tencent.mm.plugin.finder.activity.poi.uic.m1 m1Var2 = (com.tencent.mm.plugin.finder.activity.poi.uic.m1) d05.z.f207384a.b(vASCommonFragment).e(com.tencent.mm.plugin.finder.activity.poi.uic.m1.class);
            if (m1Var2 != null) {
                m1Var2.A4();
            }
            com.tencent.mm.sdk.platformtools.m2.j(ruVar.f127694o, "onDrawerStartExpend", null);
        }
        di5.p pVar = ruVar.f127698s;
        if (pVar != null) {
            bo2.q qVar3 = ruVar.f127689g;
            Float fValueOf = Float.valueOf(qVar3 != null ? qVar3.getF124081f() : f17);
            bo2.q qVar4 = ruVar.f127689g;
            if (qVar4 != null && (container = qVar4.getContainer()) != null) {
                height = container.getHeight();
            }
            pVar.invoke(fValueOf, Float.valueOf(height - f16));
        }
    }
}
