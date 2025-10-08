package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.tx;

/* loaded from: classes3.dex */
public final class u0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220729e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(r2 r2Var, td2.b bVar) {
        super(0);
        this.f220728d = r2Var;
        this.f220729e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        tx txVar = this.f220728d.C;
        if (txVar != null) {
            return txVar;
        }
        td2.b bVar = this.f220729e;
        View viewFindViewById = bVar.findViewById(R.id.euw);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new tx((ViewGroup) viewFindViewById, bVar);
    }
}
