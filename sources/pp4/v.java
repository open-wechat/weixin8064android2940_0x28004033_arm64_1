package pp4;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.permission.PermissionActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ PermissionActivity f329730d;

    public v(PermissionActivity permissionActivity) {
        this.f329730d = permissionActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewFindViewById = this.f329730d.findViewById(R.id.agc);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(0.0f));
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/permission/PermissionActivity$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/permission/PermissionActivity$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/pluginsdk/permission/PermissionActivity$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/permission/PermissionActivity$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.animate().alpha(1.0f).setDuration(300L).setListener(null);
        }
    }
}
