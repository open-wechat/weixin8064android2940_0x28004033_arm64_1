package jx1;

import android.text.TextUtils;
import wq4.q96;

/* loaded from: classes14.dex */
public abstract class g {
    public static boolean a(q96 q96Var, q96 q96Var2) {
        if (q96Var == null || q96Var2 == null || TextUtils.isEmpty(q96Var.f408147d) || TextUtils.isEmpty(q96Var2.f408147d)) {
            return false;
        }
        return q96Var.f408147d.equals(q96Var2.f408147d);
    }
}
