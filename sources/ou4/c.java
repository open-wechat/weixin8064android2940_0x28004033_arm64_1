package ou4;

import androidx.recyclerview.widget.b0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.cw3;
import wq4.dw3;
import wq4.fw3;

/* loaded from: classes10.dex */
public final class c extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f322548a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f322549b;

    public c(List list, List list2) {
        this.f322548a = list;
        this.f322549b = list2;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        dw3 oldItem = ((d) this.f322548a.get(i16)).f322550a;
        dw3 newItem = ((d) this.f322549b.get(i17)).f322550a;
        o.g(oldItem, "oldItem");
        o.g(newItem, "newItem");
        if (x8.K0(oldItem.f397704d)) {
            return o.b(oldItem, newItem);
        }
        if (x8.D0(oldItem.f397704d, newItem.f397704d)) {
            cw3 cw3Var = oldItem.f397705e;
            String str = cw3Var != null ? cw3Var.f396834d : null;
            cw3 cw3Var2 = newItem.f397705e;
            if (x8.D0(str, cw3Var2 != null ? cw3Var2.f396834d : null)) {
                fw3 fw3Var = oldItem.f397708h;
                String str2 = fw3Var != null ? fw3Var.f399448d : null;
                fw3 fw3Var2 = newItem.f397708h;
                if (x8.D0(str2, fw3Var2 != null ? fw3Var2.f399448d : null)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        return o.b(((d) this.f322548a.get(i16)).f322550a.f397704d, ((d) this.f322549b.get(i17)).f322550a.f397704d);
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f322549b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f322548a.size();
    }
}
