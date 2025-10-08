package wr2;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;
import yr2.r;

/* loaded from: classes7.dex */
public final class h extends b {
    @Override // wr2.b
    public int n() {
        return R.layout.duh;
    }

    @Override // wr2.b
    public void o(s0 holder, yr2.c cVar, int i16, int i17, boolean z16, List list) {
        r item = (r) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        ((TextView) holder.n(R.id.odf)).setText(item.f438991i);
    }

    @Override // wr2.b
    public void p(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
