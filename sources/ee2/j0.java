package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.fy;

/* loaded from: classes3.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ td2.b f220638e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(r2 r2Var, td2.b bVar) {
        super(0);
        this.f220637d = r2Var;
        this.f220638e = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        fy fyVar = this.f220637d.D;
        if (fyVar != null) {
            return fyVar;
        }
        td2.b bVar = this.f220638e;
        View viewFindViewById = bVar.findViewById(R.id.f42053ig4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new fy((ViewGroup) viewFindViewById, bVar);
    }
}
