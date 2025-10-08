package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228076d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(td2.c cVar) {
        super(0);
        this.f228076d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228076d;
        View viewFindViewById = cVar.findViewById(R.id.ej8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new com.tencent.mm.plugin.finder.live.plugin.y0((ViewGroup) viewFindViewById, cVar);
    }
}
