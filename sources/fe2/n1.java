package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.h90;

/* loaded from: classes3.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228238d = l5Var;
        this.f228239e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        h90 h90Var = this.f228238d.f228163g;
        if (h90Var != null) {
            return h90Var;
        }
        td2.c cVar = this.f228239e;
        View viewFindViewById = cVar.findViewById(R.id.ig7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new h90((ViewGroup) viewFindViewById, cVar);
    }
}
