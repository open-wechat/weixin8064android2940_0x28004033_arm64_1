package n22;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.finder.activity.poi.flutter.FinderFlutterPOIActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class b extends co2.i {

    /* renamed from: b, reason: collision with root package name */
    public final Context f308258b;

    /* renamed from: c, reason: collision with root package name */
    public View f308259c;

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f308260d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderFlutterPOIActivity f308261e;

    public b(FinderFlutterPOIActivity finderFlutterPOIActivity, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f308261e = finderFlutterPOIActivity;
        this.f308258b = context;
        this.f308260d = new WeakReference(finderFlutterPOIActivity);
    }

    @Override // co2.i
    public View a() {
        if (this.f308259c == null) {
            View view = new View(this.f308258b);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (this.f308261e.f96089z) {
                view.setOnClickListener(new a(this));
            }
            this.f308259c = view;
        }
        return this.f308259c;
    }

    @Override // co2.i
    public void g(bo2.q layout, float f16, String source) {
        di5.p pVar;
        bo2.q qVar;
        View container;
        bo2.q qVar2;
        View view;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.g(layout, f16, source);
        WeakReference weakReference = this.f308260d;
        FinderFlutterPOIActivity finderFlutterPOIActivity = (FinderFlutterPOIActivity) weakReference.get();
        int height = 0;
        float f124081f = 0.0f;
        if (!(finderFlutterPOIActivity != null && finderFlutterPOIActivity.H)) {
            View view2 = this.f308259c;
            if (view2 != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            float borderExpand = layout.getBorderExpand();
            float borderPeek = layout.getCanPeek() ? layout.getBorderPeek() : layout.getBorderClose();
            float f17 = (borderPeek - f16) / (borderPeek - borderExpand);
            if (f17 > 1.0f) {
                f17 = 1.0f;
            }
            if (0.0f >= f17) {
                f17 = 0.0f;
            }
            if ((f17 == 0.0f) && (view = this.f308259c) != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/finder/activity/poi/flutter/FinderFlutterPOIActivity$BackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        FinderFlutterPOIActivity finderFlutterPOIActivity2 = (FinderFlutterPOIActivity) weakReference.get();
        if (finderFlutterPOIActivity2 == null || (pVar = finderFlutterPOIActivity2.K) == null) {
            return;
        }
        FinderFlutterPOIActivity finderFlutterPOIActivity3 = (FinderFlutterPOIActivity) weakReference.get();
        if (finderFlutterPOIActivity3 != null && (qVar2 = finderFlutterPOIActivity3.F) != null) {
            f124081f = qVar2.getF124081f();
        }
        Float fValueOf = Float.valueOf(f124081f);
        FinderFlutterPOIActivity finderFlutterPOIActivity4 = (FinderFlutterPOIActivity) weakReference.get();
        if (finderFlutterPOIActivity4 != null && (qVar = finderFlutterPOIActivity4.F) != null && (container = qVar.getContainer()) != null) {
            height = container.getHeight();
        }
        pVar.invoke(fValueOf, Float.valueOf(height - f16));
    }
}
