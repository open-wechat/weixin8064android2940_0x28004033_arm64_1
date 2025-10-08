package aq0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class q extends ro0.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(di5.p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        kotlin.jvm.internal.o.g(onItemClickListener, "onItemClickListener");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dfl, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new p(this, viewInflate);
    }

    public final void x(int i16, lo0.i loadedState) {
        kotlin.jvm.internal.o.g(loadedState, "loadedState");
        if (i16 >= 0) {
            ArrayList arrayList = this.f347609d;
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            arrayList.set(i16, dq0.d.a((dq0.d) obj, null, loadedState, false, null, 13, null));
            notifyItemChanged(i16);
        }
    }
}
