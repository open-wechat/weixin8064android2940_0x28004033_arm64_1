package fe2;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.cb;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228297d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(l5 l5Var) {
        super(0);
        this.f228297d = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        l5 l5Var = this.f228297d;
        td2.c cVar = l5Var.f389183c;
        if (cVar == null) {
            return null;
        }
        cb cbVar = new cb((ViewGroup) l5Var.e(R.id.eqv, cVar), cVar);
        l5Var.D0 = true;
        cbVar.K0(8);
        cbVar.y0();
        return cbVar;
    }
}
