package qe2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.widget.vd;
import wq4.aj1;

/* loaded from: classes.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f336255d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(a2 a2Var) {
        super(1);
        this.f336255d = a2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        aj1 it = (aj1) obj;
        kotlin.jvm.internal.o.g(it, "it");
        View viewFindViewById = this.f336255d.getRootView().findViewById(R.id.exd);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        new vd(viewFindViewById, null, null, null, 14, null).c(7, it, 0, r1.f336247d);
        return oh5.f0.f319900a;
    }
}
