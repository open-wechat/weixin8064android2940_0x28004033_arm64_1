package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.sg;

/* loaded from: classes3.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220680d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(td2.b bVar) {
        super(0);
        this.f220680d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220680d;
        View viewFindViewById = bVar.findViewById(R.id.f42002i95);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new sg((ViewGroup) viewFindViewById, bVar);
    }
}
