package mb3;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.component.UIComponent;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes.dex */
public final class b extends UIComponent {

    /* renamed from: d */
    public final g f303759d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
        this.f303759d = h.a(new a(this));
    }

    public final LifecycleScope B3() {
        return (LifecycleScope) ((n) this.f303759d).getValue();
    }
}
