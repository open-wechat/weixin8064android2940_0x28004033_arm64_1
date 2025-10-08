package wk2;

import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i0 f393077d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(i0 i0Var) {
        super(0);
        this.f393077d = i0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup = (ViewGroup) this.f393077d.f392913b.findViewById(R.id.ckc);
        kotlin.jvm.internal.o.d(viewGroup);
        viewGroup.post(new h12.b(new h12.c(viewGroup, false)));
        return viewGroup;
    }
}
