package wf5;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f391792d;

    public f0(y yVar) {
        this.f391792d = yVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        y yVar = this.f391792d;
        View view2 = yVar.f391840g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/xweb/debug/XWebDebugView$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/xweb/debug/XWebDebugView$5", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        k kVar = yVar.f391837d;
        if (kVar != null) {
            ((n) kVar).f391804a.finish();
        }
    }
}
