package qd2;

import c75.s0;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class c extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f335571e;

    public c(di5.a onAddRole) {
        kotlin.jvm.internal.o.g(onAddRole, "onAddRole");
        this.f335571e = onAddRole;
    }

    @Override // c75.r
    public int e() {
        return R.layout.dnr;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.itemView.setOnClickListener(new b(this));
    }
}
