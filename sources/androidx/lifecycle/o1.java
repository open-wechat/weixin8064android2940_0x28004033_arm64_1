package androidx.lifecycle;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class o1 {
    public static m1 a(View view) {
        m1 m1Var = (m1) view.getTag(R.id.p2_);
        if (m1Var != null) {
            return m1Var;
        }
        Object parent = view.getParent();
        while (m1Var == null && (parent instanceof View)) {
            View view2 = (View) parent;
            m1Var = (m1) view2.getTag(R.id.p2_);
            parent = view2.getParent();
        }
        return m1Var;
    }
}
