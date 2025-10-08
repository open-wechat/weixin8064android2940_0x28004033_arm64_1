package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.iv;

/* loaded from: classes3.dex */
public final class a2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228019d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(td2.c cVar) {
        super(0);
        this.f228019d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228019d;
        View viewFindViewById = cVar.findViewById(R.id.f8v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new iv((ViewGroup) viewFindViewById, cVar);
    }
}
