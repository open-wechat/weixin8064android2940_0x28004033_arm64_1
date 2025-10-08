package fp0;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.FilterDividerView;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import ph5.n0;

/* loaded from: classes6.dex */
public final class f extends ro0.b {

    /* renamed from: h, reason: collision with root package name */
    public final ij0.i f232530h;

    /* renamed from: i, reason: collision with root package name */
    public gp0.k f232531i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(di5.p onItemClickListener) {
        super(null, onItemClickListener, 0L, 5, null);
        kotlin.jvm.internal.o.g(onItemClickListener, "onItemClickListener");
        ij0.f fVar = new ij0.f();
        fVar.f270468b = true;
        fVar.f270467a = true;
        this.f232530h = fVar.a();
        gp0.k kVar = gp0.k.f255111f;
        this.f232531i = gp0.k.f255111f;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        Object objY = n0.Y(this.f347609d, i16);
        gp0.k kVar = gp0.k.f255111f;
        if (kotlin.jvm.internal.o.b(objY, gp0.k.f255112g)) {
            d dVar = e.f232526e;
            return 0;
        }
        d dVar2 = e.f232526e;
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        e eVar;
        kotlin.jvm.internal.o.g(parent, "parent");
        e.f232526e.getClass();
        e[] eVarArrValues = e.values();
        int length = eVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArrValues[i17];
            if (eVar.f232529d == i16) {
                break;
            }
            i17++;
        }
        if (eVar == null) {
            eVar = e.f232527f;
        }
        int iOrdinal = eVar.ordinal();
        if (iOrdinal == 0) {
            View viewInflate = ad.b(parent.getContext()).inflate(R.layout.dfj, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new c(this, viewInflate);
        }
        if (iOrdinal != 1) {
            throw new oh5.j();
        }
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new b(this, new FilterDividerView(context, null, 0, 6, null));
    }

    public final void x(gp0.k value) {
        kotlin.jvm.internal.o.g(value, "value");
        gp0.k kVar = gp0.k.f255111f;
        if (kotlin.jvm.internal.o.b(value, gp0.k.f255112g) || kotlin.jvm.internal.o.b(this.f232531i, value)) {
            return;
        }
        gp0.k kVar2 = this.f232531i;
        ArrayList arrayList = this.f347609d;
        int iIndexOf = arrayList.indexOf(kVar2);
        int iIndexOf2 = arrayList.indexOf(value);
        this.f232531i = value;
        notifyItemChanged(0);
        notifyItemChanged(iIndexOf);
        notifyItemChanged(iIndexOf2);
    }
}
