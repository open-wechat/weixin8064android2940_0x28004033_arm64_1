package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.ni0;

/* loaded from: classes3.dex */
public final class d5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228070d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d5(td2.c cVar) {
        super(0);
        this.f228070d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228070d;
        View viewGenRootViewByStub = cVar.genRootViewByStub(R.id.fqj, cVar);
        kotlin.jvm.internal.o.e(viewGenRootViewByStub, "null cannot be cast to non-null type android.view.ViewGroup");
        return new ni0((ViewGroup) viewGenRootViewByStub, cVar);
    }
}
