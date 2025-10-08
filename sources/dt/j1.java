package dt;

import android.content.Context;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class j1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ rs.b f215875d;

    /* renamed from: e */
    public final /* synthetic */ l1 f215876e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j1(rs.b bVar, l1 l1Var) {
        super(1);
        this.f215875d = bVar;
        this.f215876e = l1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ImageView contentIv = (ImageView) obj;
        kotlin.jvm.internal.o.g(contentIv, "contentIv");
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        Context context = contentIv.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.h hVar = this.f215875d.f348870e;
        l1 l1Var = this.f215876e;
        ls.k kVar = new ls.k("RecordDetailVideo", hVar, l1Var.f215885e.k());
        kVar.f299410d = l1Var.f215885e.f348877d;
        ((gs.s) c0Var).Ca(context, kVar, contentIv);
        return oh5.f0.f319900a;
    }
}
