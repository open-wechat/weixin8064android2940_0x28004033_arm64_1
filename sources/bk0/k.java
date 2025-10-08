package bk0;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class k implements j23.h {
    @Override // j23.h
    public void a(Object obj) {
        View view = (View) obj;
        o.g(view, "view");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/magicbrush/plugin/coverview/base/CoverViewWrapper$getEmptyCoverViewDelegate$1$provideViewOperationDelegate$1", "onRequestShow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/magicbrush/plugin/coverview/base/CoverViewWrapper$getEmptyCoverViewDelegate$1$provideViewOperationDelegate$1", "onRequestShow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // j23.h
    public void b(Object obj) {
        View view = (View) obj;
        o.g(view, "view");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/magicbrush/plugin/coverview/base/CoverViewWrapper$getEmptyCoverViewDelegate$1$provideViewOperationDelegate$1", "onRequestHide", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/magicbrush/plugin/coverview/base/CoverViewWrapper$getEmptyCoverViewDelegate$1$provideViewOperationDelegate$1", "onRequestHide", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
