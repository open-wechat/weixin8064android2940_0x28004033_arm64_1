package s65;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes14.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f352658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f352659e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(m0 m0Var, RecyclerView recyclerView) {
        super(0);
        this.f352658d = m0Var;
        this.f352659e = recyclerView;
    }

    @Override // di5.a
    public Object invoke() {
        RecyclerView recyclerView = this.f352659e;
        m0 m0Var = this.f352658d;
        if (m0Var == null) {
            kotlin.jvm.internal.o.g(recyclerView, "<this>");
            a1.f(new y0(null, recyclerView));
            Object tag = recyclerView.getTag(R.id.dkl);
            if (tag != null && (tag instanceof androidx.recyclerview.widget.t2)) {
                recyclerView.U0((androidx.recyclerview.widget.t2) tag);
            }
        } else {
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            boolean zD = m0Var.d();
            Object tag2 = recyclerView.getTag(R.id.dkl);
            if (tag2 != null && (tag2 instanceof androidx.recyclerview.widget.t2)) {
                recyclerView.U0((androidx.recyclerview.widget.t2) tag2);
            }
            v0 v0Var = new v0(f0Var);
            recyclerView.f(v0Var);
            recyclerView.setTag(R.id.dkl, v0Var);
            a1.f(new y0(new u0(m0Var, recyclerView, zD, f0Var), recyclerView));
        }
        return oh5.f0.f319900a;
    }
}
