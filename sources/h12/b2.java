package h12;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d2 f257978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(d2 d2Var) {
        super(1);
        this.f257978d = d2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return this.f257978d.getContext().getString(R.string.eqr) + i12.b.f266201d.b(it, R.id.f40975e61);
    }
}
