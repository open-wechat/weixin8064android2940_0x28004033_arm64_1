package ja2;

import android.os.Bundle;
import java.util.List;

/* loaded from: classes2.dex */
public final class v extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f278912a;

    /* renamed from: b, reason: collision with root package name */
    public final List f278913b;

    public v(List oldList, List newList) {
        kotlin.jvm.internal.o.g(oldList, "oldList");
        kotlin.jvm.internal.o.g(newList, "newList");
        this.f278912a = oldList;
        this.f278913b = newList;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        return kotlin.jvm.internal.o.b(this.f278912a.get(i16), this.f278913b.get(i17));
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        List list = this.f278912a;
        int iH = ((c75.c) list.get(i16)).h();
        List list2 = this.f278913b;
        return iH == ((c75.c) list2.get(i17)).h() && ((c75.c) list.get(i16)).getItemId() == ((c75.c) list2.get(i17)).getItemId();
    }

    @Override // androidx.recyclerview.widget.b0
    public Object c(int i16, int i17) {
        return new Bundle();
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f278913b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f278912a.size();
    }
}
