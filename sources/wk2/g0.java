package wk2;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f392885d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var) {
        super(0);
        this.f392885d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = (ViewGroup) this.f392885d.f392913b.findViewById(R.id.p3l);
        kotlin.jvm.internal.o.d(viewGroup);
        viewGroup.post(new h12.b(new h12.c(viewGroup, false)));
        return viewGroup;
    }
}
