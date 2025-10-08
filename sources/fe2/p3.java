package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.rg0;

/* loaded from: classes3.dex */
public final class p3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228272d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p3(l5 l5Var) {
        super(0);
        this.f228272d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228272d;
        td2.c cVar = l5Var.f389183c;
        if (cVar == null) {
            return null;
        }
        rg0 rg0Var = new rg0((ViewGroup) l5Var.e(R.id.fpy, cVar), cVar);
        l5Var.J0 = true;
        rg0Var.K0(8);
        rg0Var.y0();
        return rg0Var;
    }
}
