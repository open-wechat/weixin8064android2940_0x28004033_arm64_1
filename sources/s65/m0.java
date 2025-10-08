package s65;

import android.view.View;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class m0 {
    public boolean a(androidx.recyclerview.widget.h3 h3Var) {
        return true;
    }

    public float b(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return 0.0f;
    }

    public long c(androidx.recyclerview.widget.h3 h3Var) {
        return (h3Var != null ? h3Var.itemView : null) != null ? r3.hashCode() : 0;
    }

    public abstract boolean d();

    public abstract void e(View view, List list);
}
