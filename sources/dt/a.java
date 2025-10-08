package dt;

import android.content.Context;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rs.b f215842d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f215843e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(rs.b bVar, b bVar2) {
        super(1);
        this.f215842d = bVar;
        this.f215843e = bVar2;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ImageView contentIv = (ImageView) obj;
        kotlin.jvm.internal.o.g(contentIv, "contentIv");
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        Context context = contentIv.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        xn4.h hVar = this.f215842d.f348870e;
        b bVar = this.f215843e;
        ls.k kVar = new ls.k("RecordDetailAppBrandFakeNative", hVar, bVar.f215885e.k());
        kVar.f299410d = bVar.f215885e.f348877d;
        ((gs.s) c0Var).Ca(context, kVar, contentIv);
        return oh5.f0.f319900a;
    }
}
