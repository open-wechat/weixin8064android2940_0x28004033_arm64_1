package aq0;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s extends ro0.b {

    /* renamed from: h */
    public final ij0.i f8720h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(di5.p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        kotlin.jvm.internal.o.g(onItemClickListener, "onItemClickListener");
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f8720h = fVar.a();
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dfm, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new r(this, viewInflate);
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
