package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.lf0;

/* loaded from: classes3.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228379d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(td2.c cVar) {
        super(0);
        this.f228379d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228379d;
        View viewFindViewById = cVar.findViewById(R.id.fpe);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new lf0((ViewGroup) viewFindViewById, cVar);
    }
}
