package np0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.maas.material.MJMaterialInfo;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.TimbreDividerView;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes6.dex */
public final class z2 extends ro0.b {

    /* renamed from: h, reason: collision with root package name */
    public final ij0.i f313274h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(di5.p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        kotlin.jvm.internal.o.g(onItemClickListener, "onItemClickListener");
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f313274h = fVar.a();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        op0.c cVar = (op0.c) ph5.n0.Y(this.f347609d, i16);
        if (cVar != null) {
            MJMaterialInfo mJMaterialInfo = op0.c.f321272e;
            if (!kotlin.jvm.internal.o.b(cVar.f321275a, op0.c.f321274g)) {
                x2 x2Var = y2.f313266e;
                return 1;
            }
        }
        x2 x2Var2 = y2.f313266e;
        return 0;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        Object next;
        kotlin.jvm.internal.o.g(parent, "parent");
        y2.f313266e.getClass();
        Iterator it = ((ph5.h) y2.f313269h).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((y2) next).f313270d == i16) {
                break;
            }
        }
        y2 y2Var = (y2) next;
        if (y2Var == null) {
            y2Var = y2.f313267f;
        }
        int iOrdinal = y2Var.ordinal();
        if (iOrdinal == 0) {
            View viewInflate = ad.b(parent.getContext()).inflate(R.layout.djr, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new w2(this, viewInflate);
        }
        if (iOrdinal != 1) {
            throw new oh5.j();
        }
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new v2(this, new TimbreDividerView(context, null, 0, 6, null));
    }

    public final void x(int i16, lo0.i loadedState) {
        kotlin.jvm.internal.o.g(loadedState, "loadedState");
        ArrayList arrayList = this.f347609d;
        boolean z16 = false;
        if (i16 >= 0 && i16 < arrayList.size()) {
            z16 = true;
        }
        if (z16) {
            Object obj = arrayList.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            arrayList.set(i16, op0.c.a((op0.c) obj, null, null, loadedState, false, 11, null));
            notifyItemChanged(i16);
        }
    }
}
