package ti2;

import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public class e extends r {

    /* renamed from: e */
    public static final d f364759e = new d(null);

    @Override // c75.r
    public int e() {
        return R.layout.dil;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        f item = (f) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
