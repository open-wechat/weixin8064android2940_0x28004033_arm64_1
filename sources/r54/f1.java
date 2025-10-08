package r54;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public abstract class f1 {
    public static final void a(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        view.setTag(R.id.f43466o52, Integer.valueOf(view.getVisibility()));
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogicKt", "markAndGone", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogicKt", "markAndGone", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static final void b(View view) {
        kotlin.jvm.internal.o.g(view, "<this>");
        Object tag = view.getTag(R.id.f43466o52);
        if (tag instanceof Integer) {
            int iIntValue = ((Number) tag).intValue();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogicKt", "resumeVisibility", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/textstatus/logic/BaseStatusLoadLogicKt", "resumeVisibility", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
