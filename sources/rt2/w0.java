package rt2;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ y0 f349539d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(y0 y0Var) {
        super(0);
        this.f349539d = y0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ArrayList arrayList = new ArrayList();
        y0 y0Var = this.f349539d;
        View viewFindViewById = y0Var.findViewById(R.id.pn);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById, 0, 2, null));
        View viewFindViewById2 = y0Var.findViewById(R.id.o0z);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById2, 0, 2, null));
        View viewFindViewById3 = y0Var.findViewById(R.id.o10);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById3, 0, 2, null));
        View viewFindViewById4 = y0Var.findViewById(R.id.kmg);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById4, 0, 2, null));
        View viewFindViewById5 = y0Var.findViewById(R.id.pq);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        arrayList.add(new u0(viewFindViewById5, 0, 2, null));
        return arrayList;
    }
}
