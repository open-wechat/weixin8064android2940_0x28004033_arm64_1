package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.fy;

/* loaded from: classes3.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228268d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228269e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228268d = l5Var;
        this.f228269e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        fy fyVar = this.f228268d.f228178l;
        if (fyVar != null) {
            return fyVar;
        }
        td2.c cVar = this.f228269e;
        View viewFindViewById = cVar.findViewById(R.id.f42053ig4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new fy((ViewGroup) viewFindViewById, cVar);
    }
}
