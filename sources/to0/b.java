package to0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;

/* loaded from: classes6.dex */
public final class b extends ro0.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(di5.p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        kotlin.jvm.internal.o.g(onItemClickListener, "onItemClickListener");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dv9, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new a(this, viewInflate);
    }
}
