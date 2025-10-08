package kb2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import pp2.xa;
import tw4.u7;
import wq4.k92;
import wq4.ns0;

/* loaded from: classes.dex */
public final class z implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f288154d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f288155e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ lb2.t f288156f;

    public z(b0 b0Var, ViewGroup viewGroup, lb2.t tVar) {
        this.f288154d = b0Var;
        this.f288155e = viewGroup;
        this.f288156f = tVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        k92 req = (k92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        int integer = ret.getInteger(1);
        ViewGroup viewGroup = this.f288155e;
        if (integer != 0) {
            u7.makeText(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.e7h), 0).show();
            m2.j("MicIntercomPlugin", "kicked member failed:" + ret.getInteger(1), null);
            return;
        }
        aj0.c.e(this.f288154d.f288100p, aj0.b.X1, null, 2, null);
        u7.makeText(viewGroup.getContext(), viewGroup.getContext().getResources().getString(R.string.e7g), 0).show();
        m2.j("MicIntercomPlugin", "kicked member succ" + this.f288156f.f297387a.f422786c, null);
    }
}
