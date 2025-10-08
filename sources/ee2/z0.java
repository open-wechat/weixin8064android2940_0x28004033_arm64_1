package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.q5;

/* loaded from: classes.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220747d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(td2.b bVar) {
        super(0);
        this.f220747d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220747d;
        View viewFindViewById = bVar.findViewById(R.id.exv);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new q5((ViewGroup) viewFindViewById, bVar);
    }
}
