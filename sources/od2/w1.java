package od2;

import android.view.ViewGroup;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w1 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f318653d;

    public w1(tb2.e liveData) {
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f318653d = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318653d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (i16 != 0) {
            return i16 != 1 ? -1 : 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        v1 holder = (v1) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        com.tencent.mm.plugin.finder.live.view.j2 j2Var = holder.f318630d;
        j2Var.setLayoutParams(layoutParams);
        j2Var.e();
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        ArrayList arrayList = this.f318653d;
        if (i16 == 0) {
            Object obj = arrayList.get(0);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            return new v1((com.tencent.mm.plugin.finder.live.view.j2) obj);
        }
        Object obj2 = arrayList.get(1);
        kotlin.jvm.internal.o.f(obj2, "get(...)");
        return new v1((com.tencent.mm.plugin.finder.live.view.j2) obj2);
    }
}
