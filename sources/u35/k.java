package u35;

import androidx.recyclerview.widget.b0;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class k extends b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f369724a;

    /* renamed from: b, reason: collision with root package name */
    public final List f369725b;

    public k(List oldList, List newList) {
        o.g(oldList, "oldList");
        o.g(newList, "newList");
        this.f369724a = oldList;
        this.f369725b = newList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        try {
            return ((a) this.f369724a.get(i16)).d((a) this.f369725b.get(i17));
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        a aVar = (a) this.f369724a.get(i16);
        a aVar2 = (a) this.f369725b.get(i17);
        return aVar.h() == aVar2.h() && aVar.getItemId() == aVar2.getItemId();
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f369725b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f369724a.size();
    }
}
