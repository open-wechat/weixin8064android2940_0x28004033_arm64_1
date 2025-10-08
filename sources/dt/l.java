package dt;

import android.content.Context;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rs.b f215881d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m f215882e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(rs.b bVar, m mVar) {
        super(1);
        this.f215881d = bVar;
        this.f215882e = mVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ImageView it = (ImageView) obj;
        kotlin.jvm.internal.o.g(it, "it");
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        Context context = it.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.h hVar = this.f215881d.f348870e;
        m mVar = this.f215882e;
        ls.k kVar = new ls.k("RecordQuote", hVar, mVar.f215885e.k());
        kVar.f299410d = mVar.f215885e.f348877d;
        ((gs.s) c0Var).Ca(context, kVar, it);
        return oh5.f0.f319900a;
    }
}
