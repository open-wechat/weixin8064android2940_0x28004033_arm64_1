package te2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.vd;
import wq4.aj1;

/* loaded from: classes6.dex */
public final class f2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f363928d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f363929e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(o2 o2Var, int i16) {
        super(1);
        this.f363928d = o2Var;
        this.f363929e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        aj1 innerErrPage = (aj1) obj;
        kotlin.jvm.internal.o.g(innerErrPage, "innerErrPage");
        o2 o2Var = this.f363928d;
        if (o2Var.N == null) {
            View viewFindViewById = o2Var.f363995d.findViewById(R.id.f8d);
            kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
            o2Var.N = new vd(viewFindViewById, null, null, null, 14, null);
        }
        vd vdVar = o2Var.N;
        if (vdVar != null) {
            vdVar.c(7, innerErrPage, this.f363929e, new e2(o2Var));
        }
        return oh5.f0.f319900a;
    }
}
