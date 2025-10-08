package x94;

import android.view.View;
import androidx.recyclerview.widget.h3;

/* loaded from: classes14.dex */
public abstract class d {
    public static final m a(b bVar) {
        h3 h3VarV0;
        int childCount = bVar.l6().getChildCount();
        if (childCount == 0) {
            h3VarV0 = null;
        } else {
            int iK = bVar.l6().getClipToPadding() ? bVar.Y1().k() + (bVar.Y1().l() / 2) : bVar.Y1().f() / 2;
            int i16 = Integer.MAX_VALUE;
            View view = null;
            for (int i17 = 0; i17 < childCount; i17++) {
                View childAt = bVar.l6().getChildAt(i17);
                int iAbs = Math.abs((bVar.Y1().e(childAt) + (bVar.Y1().c(childAt) / 2)) - iK);
                if (iAbs < i16) {
                    view = childAt;
                    i16 = iAbs;
                }
            }
            h3VarV0 = bVar.getRecyclerView().v0(view);
        }
        if (h3VarV0 instanceof m) {
            return (m) h3VarV0;
        }
        return null;
    }

    public abstract void b(b bVar);

    public abstract void c(b bVar);

    public void d(b bVar, int i16) {
    }
}
