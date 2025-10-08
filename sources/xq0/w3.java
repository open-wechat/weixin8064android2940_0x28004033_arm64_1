package xq0;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public final class w3 extends gj3.c {

    /* renamed from: b */
    public final Context f426796b;

    /* renamed from: c */
    public View f426797c;

    /* renamed from: d */
    public final /* synthetic */ x3 f426798d;

    public w3(x3 x3Var, Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f426798d = x3Var;
        this.f426796b = context;
    }

    @Override // gj3.c
    public View a() {
        if (this.f426797c == null) {
            u3 u3Var = new u3(this.f426798d, this.f426796b);
            this.f426797c = u3Var;
            u3Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(u3Var, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            u3Var.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(u3Var, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            u3Var.setOnClickListener(new v3(this));
        }
        return this.f426797c;
    }

    @Override // gj3.c
    public void f(fj3.u layout, float f16, String source) {
        View view;
        kotlin.jvm.internal.o.g(layout, "layout");
        kotlin.jvm.internal.o.g(source, "source");
        super.f(layout, f16, source);
        View view2 = this.f426797c;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        float borderPeek = layout.getCanPeek() ? layout.getBorderPeek() : layout.getBorderExpand();
        float borderClose = layout.getBorderClose();
        float f17 = (borderClose - f16) / (borderClose - borderPeek);
        if (f17 > 1.0f) {
            f17 = 1.0f;
        }
        if (0.0f >= f17) {
            f17 = 0.0f;
        }
        View view3 = this.f426797c;
        if (view3 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(f17));
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (!(f17 == 0.0f) || (view = this.f426797c) == null) {
            return;
        }
        ArrayList arrayList3 = new ArrayList();
        ThreadLocal threadLocal3 = je0.c.f279565a;
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(view, arrayList3.toArray(), "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/mj_publisher/finder/shoot_composing/ShootComposingMusicPickerDrawerImpl$ShootComposingBackgroundComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/recordvideo/ui/drawer/MMCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
