package p62;

import com.tencent.mm.R;
import wq4.rv1;
import wq4.xu4;

/* loaded from: classes3.dex */
public final class u9 implements e10.n {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gb f325167a;

    public u9(gb gbVar) {
        this.f325167a = gbVar;
    }

    @Override // e10.n
    public void a(boolean z16) {
        xu4 xu4Var;
        gb gbVar = this.f325167a;
        rv1 rv1Var = gbVar.I;
        boolean z17 = false;
        if (rv1Var != null && (xu4Var = (xu4) rv1Var.getCustom(10)) != null && xu4Var.getBoolean(0)) {
            z17 = true;
        }
        String string = z17 ? gbVar.getActivity().getString(R.string.e0k) : gbVar.getActivity().getString(R.string.e0j);
        kotlin.jvm.internal.o.d(string);
        tw4.u7.m(gbVar.getActivity(), string);
    }
}
