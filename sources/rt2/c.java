package rt2;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.ui.s2;

/* loaded from: classes10.dex */
public abstract class c extends ob3.a {

    /* renamed from: d */
    public final oh5.g f349421d;

    /* renamed from: e */
    public final oh5.g f349422e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f349421d = oh5.h.a(new a(this));
        this.f349422e = oh5.h.a(new b(this));
    }

    public final RecyclerView I3() {
        Object value = ((oh5.n) this.f349421d).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final GridLayoutManager J3() {
        return (GridLayoutManager) ((oh5.n) this.f349422e).getValue();
    }

    public void K3(s2 oldMode, s2 newMode) {
        kotlin.jvm.internal.o.g(oldMode, "oldMode");
        kotlin.jvm.internal.o.g(newMode, "newMode");
    }
}
