package dt;

import android.content.Context;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ rs.b f215844d;

    /* renamed from: e */
    public final /* synthetic */ d0 f215845e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(rs.b bVar, d0 d0Var) {
        super(1);
        this.f215844d = bVar;
        this.f215845e = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ImageView contentIv = (ImageView) obj;
        kotlin.jvm.internal.o.g(contentIv, "contentIv");
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        Context context = contentIv.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.h hVar = this.f215844d.f348870e;
        d0 d0Var = this.f215845e;
        ls.k kVar = new ls.k("RecordDetailImg", hVar, d0Var.f215885e.k());
        kVar.f299410d = d0Var.f215885e.f348877d;
        ((gs.s) c0Var).Ca(context, kVar, contentIv);
        return oh5.f0.f319900a;
    }
}
