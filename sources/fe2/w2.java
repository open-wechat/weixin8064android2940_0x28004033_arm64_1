package fe2;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.kn;

/* loaded from: classes3.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ td2.c f228369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l5 f228370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(td2.c cVar, l5 l5Var) {
        super(0);
        this.f228369d = cVar;
        this.f228370e = l5Var;
    }

    @Override // di5.a
    public Object invoke() {
        td2.c cVar = this.f228369d;
        View viewFindViewById = cVar.findViewById(R.id.f39);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        td2.c cVar2 = this.f228369d;
        ld2.j1 j1Var = ((zd2.v0) this.f228370e.c(zd2.v0.class)).f444149g;
        View viewFindViewById2 = cVar.findViewById(R.id.f38);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        return new kn((ViewGroup) viewFindViewById, cVar2, j1Var, (ViewGroup) viewFindViewById2, true);
    }
}
