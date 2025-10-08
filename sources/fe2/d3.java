package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.v10;

/* loaded from: classes.dex */
public final class d3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228067d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(td2.c cVar) {
        super(0);
        this.f228067d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228067d;
        View viewFindViewById = cVar.findViewById(R.id.fff);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new v10((ViewGroup) viewFindViewById, cVar);
    }
}
