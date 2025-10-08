package dt;

import android.content.Context;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ rs.b f215858d;

    /* renamed from: e */
    public final /* synthetic */ i1 f215859e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(rs.b bVar, i1 i1Var) {
        super(1);
        this.f215858d = bVar;
        this.f215859e = i1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ImageView it = (ImageView) obj;
        kotlin.jvm.internal.o.g(it, "it");
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        Context context = it.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ls.k kVar = new ls.k("RecordDetailUrl", this.f215858d.f348870e, this.f215859e.f215885e.k());
        kVar.f299411e = false;
        ((gs.s) c0Var).Ca(context, kVar, it);
        return oh5.f0.f319900a;
    }
}
