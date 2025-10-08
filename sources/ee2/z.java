package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.av;

/* loaded from: classes3.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220746d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(td2.b bVar) {
        super(0);
        this.f220746d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220746d;
        View viewFindViewById = bVar.findViewById(R.id.iaf);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new av((ViewGroup) viewFindViewById, bVar, null);
    }
}
