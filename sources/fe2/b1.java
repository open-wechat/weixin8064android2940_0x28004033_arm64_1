package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.fh;

/* loaded from: classes3.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228030d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(td2.c cVar) {
        super(0);
        this.f228030d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228030d;
        View viewFindViewById = cVar.findViewById(R.id.fqe);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        return new fh((ViewGroup) viewFindViewById, cVar);
    }
}
