package rc2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.view.TouchableLayout;
import wq4.kx1;
import x52.nl;

/* loaded from: classes.dex */
public final class r extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f344283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(f0 f0Var) {
        super(3);
        this.f344283d = f0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws Resources.NotFoundException {
        kx1 info = (kx1) obj;
        View view = (View) obj2;
        int iIntValue = ((Number) obj3).intValue();
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(view, "view");
        f0 f0Var = this.f344283d;
        if (!f0Var.f344197p0.contains(Integer.valueOf(info.getInteger(1))) || ((Boolean) nl.f420504m5.p()).booleanValue()) {
            o55.r rVar = new o55.r(view.getContext());
            rVar.g(view, iIntValue, 0L, new p(f0Var), new q(f0Var, info), TouchableLayout.f200170d, TouchableLayout.f200171e);
            rVar.m();
        }
        return oh5.f0.f319900a;
    }
}
