package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.tx;

/* loaded from: classes3.dex */
public final class q1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.c f228286e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q1(l5 l5Var, td2.c cVar) {
        super(0);
        this.f228285d = l5Var;
        this.f228286e = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        tx txVar = this.f228285d.f228175k;
        if (txVar != null) {
            return txVar;
        }
        td2.c cVar = this.f228286e;
        View viewFindViewById = cVar.findViewById(R.id.euw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new tx((ViewGroup) viewFindViewById, cVar);
    }
}
