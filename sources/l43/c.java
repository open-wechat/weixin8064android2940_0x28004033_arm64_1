package l43;

import android.widget.EdgeEffect;
import com.tencent.mm.xcompat.recyclerview.widget.RecyclerView;
import com.tencent.mm.xcompat.recyclerview.widget.y0;

/* loaded from: classes12.dex */
public abstract class c extends y0 {
    @Override // com.tencent.mm.xcompat.recyclerview.widget.y0
    public EdgeEffect a(RecyclerView recyclerView, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        return new b(i16, this, recyclerView, recyclerView.getContext());
    }
}
