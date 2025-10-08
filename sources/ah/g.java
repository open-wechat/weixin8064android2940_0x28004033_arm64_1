package ah;

import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes11.dex */
public class g implements PopupMenu.OnMenuItemClickListener {

    /* renamed from: a */
    public final /* synthetic */ h f3224a;

    public g(h hVar) {
        this.f3224a = hVar;
    }

    @Override // android.widget.PopupMenu.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String string = menuItem.getTitle().toString();
        string.getClass();
        boolean zEquals = string.equals("Close");
        h hVar = this.f3224a;
        if (zEquals) {
            hVar.f3226e.f3240b.postDelayed(new f(this), 200L);
        } else if (string.equals("Expand")) {
            View viewFindViewById = hVar.f3226e.f3243e.findViewById(R.id.hyl);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById2 = hVar.f3226e.f3243e.findViewById(R.id.hmq);
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/matrix/batterycanary/shell/ui/TopThreadIndicator$4$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        return false;
    }
}
