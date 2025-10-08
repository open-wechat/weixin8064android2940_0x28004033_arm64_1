package ee2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.b f220748d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(td2.b bVar) {
        super(0);
        this.f220748d = bVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.b bVar = this.f220748d;
        View viewFindViewById = bVar.findViewById(R.id.ej7);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new com.tencent.mm.plugin.finder.live.plugin.w0((ViewGroup) viewFindViewById, bVar);
    }
}
