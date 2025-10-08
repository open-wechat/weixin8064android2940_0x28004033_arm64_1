package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220672d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(td2.b bVar) {
        super(0);
        this.f220672d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220672d;
        View viewFindViewById = bVar.findViewById(R.id.ej8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new com.tencent.mm.plugin.finder.live.plugin.y0((ViewGroup) viewFindViewById, bVar);
    }
}
