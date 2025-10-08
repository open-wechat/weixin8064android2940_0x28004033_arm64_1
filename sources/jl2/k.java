package jl2;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.tencent.mm.app.x;
import com.tencent.mm.ui.widget.picker.b0;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.o;
import tw4.u7;

/* loaded from: classes6.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ Context f280883d;

    public k(Context context) {
        this.f280883d = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Activity activity;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/tools/FinderRedDotMockHelper$show$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m mVar = m.f280885a;
        Context context = this.f280883d;
        o.f(context, "$context");
        WeakReference weakReferenceK = x.k();
        if (weakReferenceK == null || (activity = (Activity) weakReferenceK.get()) == null) {
            WeakReference weakReferenceJ = x.INSTANCE.j();
            activity = weakReferenceJ != null ? (Activity) weakReferenceJ.get() : null;
        }
        if (activity == null) {
            u7.makeText(context, "\u9876\u90e8activity\u662f\u7a7a\u7684", 0).show();
        } else {
            b0 b0Var = new b0(activity, m.f280889e, m.f280890f);
            b0Var.i(0);
            b0Var.f198850t = new l(b0Var);
            b0Var.l();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/tools/FinderRedDotMockHelper$show$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
