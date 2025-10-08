package j23;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class a implements h {
    @Override // j23.h
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public void b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(4);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/magicbrush/api/CommonViewOperationDelegateImpl", "onRequestHide", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/magicbrush/api/CommonViewOperationDelegateImpl", "onRequestHide", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("CommonViewOperationDelegateImpl", "onRequestHide", null);
    }

    @Override // j23.h
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/magicbrush/api/CommonViewOperationDelegateImpl", "onRequestShow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/magicbrush/api/CommonViewOperationDelegateImpl", "onRequestShow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m2.j("CommonViewOperationDelegateImpl", "onRequestShow", null);
    }
}
