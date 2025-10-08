package co2;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import bo2.q;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes2.dex */
public final class b extends i {

    /* renamed from: b */
    public final Context f25564b;

    /* renamed from: c */
    public final boolean f25565c;

    /* renamed from: d */
    public View f25566d;

    public b(Context context, boolean z16) {
        o.g(context, "context");
        this.f25564b = context;
        this.f25565c = z16;
    }

    @Override // co2.i
    public View a() {
        if (this.f25566d == null) {
            View view = new View(this.f25564b);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            view.setBackgroundColor(view.getContext().getResources().getColor(R.color.UN_BW_0_Alpha_0_5));
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "getView", "()Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setOnClickListener(new a(this));
            this.f25566d = view;
        }
        return this.f25566d;
    }

    @Override // co2.i
    public void g(q layout, float f16, String source) {
        View view;
        View view2;
        o.g(layout, "layout");
        o.g(source, "source");
        super.g(layout, f16, source);
        View view3 = this.f25566d;
        if (view3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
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
        View view4 = this.f25566d;
        if (view4 != null) {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(f17));
            Collections.reverse(arrayList2);
            ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view4.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view4, "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if ((f17 == 0.0f) && (view2 = this.f25566d) != null) {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(view2, arrayList3.toArray(), "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        a20 a20Var = a20.f118939a;
        if (!(((Number) ((o32.g) ((n) a20.Z7).getValue()).p()).intValue() == 1) || this.f25565c || (view = this.f25566d) == null) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList4.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList4);
        ie0.a.d(view, arrayList4.toArray(), "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList4.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/drawer/component/BackgroundMaskComponent", "onTranslationChange", "(Lcom/tencent/mm/plugin/finder/view/drawer/FinderCustomDrawer;FLjava/lang/String;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    public /* synthetic */ b(Context context, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        this(context, (i16 & 2) != 0 ? false : z16);
    }
}
