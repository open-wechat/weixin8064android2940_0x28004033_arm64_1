package wr2;

import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class c extends b {
    @Override // wr2.b
    public int n() {
        return R.layout.bb9;
    }

    @Override // wr2.b
    public void o(s0 holder, yr2.c cVar, int i16, int i17, boolean z16, List list) {
        yr2.g item = (yr2.g) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        item.r(holder, i16, i17, z16, list);
    }

    @Override // wr2.b
    public void p(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
