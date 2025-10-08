package androidx.lifecycle;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class n1 {
    public static y a(View view) {
        y yVar = (y) view.getTag(R.id.p28);
        if (yVar != null) {
            return yVar;
        }
        Object parent = view.getParent();
        while (yVar == null && (parent instanceof View)) {
            View view2 = (View) parent;
            yVar = (y) view2.getTag(R.id.p28);
            parent = view2.getParent();
        }
        return yVar;
    }
}
