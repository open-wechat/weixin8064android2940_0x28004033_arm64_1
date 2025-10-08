package cn2;

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import ki3.r2;

/* loaded from: classes7.dex */
public final class b0 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final View f25423d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f25424e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f25425f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f25426g;

    public b0(View view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f25423d = view;
        this.f25424e = status;
        this.f25425f = view.getContext();
        this.f25426g = oh5.h.a(new a0(this));
        view.setOnClickListener(this);
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/plugin/FinderSubRecordDeletePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ui3.z.p(this.f25424e, ui3.y.f373231p, null, 2, null);
        ((com.tencent.mm.ui.widget.dialog.g0) ((oh5.n) this.f25426g).getValue()).show();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/plugin/FinderSubRecordDeletePlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        View view = this.f25423d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/video/plugin/FinderSubRecordDeletePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/video/plugin/FinderSubRecordDeletePlugin", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
