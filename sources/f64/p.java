package f64;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.ui.component.UIComponent;
import java.util.Stack;
import s44.z0;

/* loaded from: classes9.dex */
public final class p extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateBefore(Bundle bundle) {
        super.onCreateBefore(bundle);
        ((r) ((z0) n0.c(z0.class))).ma();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onPostDestroyed() {
        super.onPostDestroyed();
        Stack stack = ((r) ((z0) n0.c(z0.class))).f226135e;
        if (stack.empty()) {
            return;
        }
        stack.pop();
    }
}
