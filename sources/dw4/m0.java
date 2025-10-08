package dw4;

import android.view.View;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.gt;

/* loaded from: classes6.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final m0 f216902d = new m0();

    public m0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        Object tag = it.getTag();
        gt gtVar = tag instanceof gt ? (gt) tag : null;
        i8 i8Var = gtVar != null ? gtVar.f180291a : null;
        if (i8Var == null) {
            xc3.p view = xc3.p.f422371r;
            kotlin.jvm.internal.o.g(view, "view");
            return new xc3.q(view, 1);
        }
        if (i8Var.J0() == 0 && d3.E4(i8Var.V0())) {
            xc3.p view2 = xc3.p.f422367n;
            kotlin.jvm.internal.o.g(view2, "view");
            return new xc3.q(view2, 2);
        }
        xc3.p view3 = xc3.p.f422371r;
        kotlin.jvm.internal.o.g(view3, "view");
        return new xc3.q(view3, 1);
    }
}
