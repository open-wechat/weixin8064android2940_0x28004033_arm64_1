package m4;

import android.view.View;
import androidx.drawerlayout.widget.DrawerLayout;
import g4.o1;
import g4.x0;
import h4.l;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public final class c extends g4.c {
    @Override // g4.c
    public void onInitializeAccessibilityNodeInfo(View view, l lVar) {
        super.onInitializeAccessibilityNodeInfo(view, lVar);
        int[] iArr = DrawerLayout.G;
        WeakHashMap weakHashMap = o1.f235921a;
        if ((x0.c(view) == 4 || x0.c(view) == 2) ? false : true) {
            return;
        }
        lVar.f258880b = -1;
        lVar.f258879a.setParent(null);
    }
}
