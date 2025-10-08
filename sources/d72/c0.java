package d72;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final View f208507a;

    /* renamed from: b, reason: collision with root package name */
    public final l0 f208508b;

    /* renamed from: c, reason: collision with root package name */
    public int f208509c;

    /* renamed from: d, reason: collision with root package name */
    public int f208510d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f208511e;

    public c0(View view, l0 checkVisibleCallback) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(checkVisibleCallback, "checkVisibleCallback");
        this.f208507a = view;
        this.f208508b = checkVisibleCallback;
        this.f208509c = view.getVisibility();
    }

    public void a(int i16) {
        int i17 = this.f208510d;
        Pattern pattern = ah0.v.f3296a;
        int i18 = (~i16) & i17;
        this.f208510d = i18;
        if (this.f208511e && i18 == 0) {
            View view = this.f208507a;
            int i19 = this.f208509c;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i19));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "removeBarrier", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "removeBarrier", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.f208511e = false;
        }
    }

    public void b(int i16, int i17) {
        int i18 = this.f208510d;
        Pattern pattern = ah0.v.f3296a;
        this.f208510d = i17 | i18;
        View view = this.f208507a;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "setBarrier", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "setBarrier", "(II)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f208511e = true;
    }

    public void c(int i16) {
        this.f208509c = i16;
        if (!this.f208508b.k()) {
            View view = this.f208507a;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (this.f208511e) {
            return;
        }
        View view2 = this.f208507a;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/controller/base/VisibleBarrier", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
