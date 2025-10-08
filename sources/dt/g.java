package dt;

import android.content.Context;
import android.widget.ImageView;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ rs.b f215860d;

    /* renamed from: e */
    public final /* synthetic */ i f215861e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(rs.b bVar, i iVar) {
        super(2);
        this.f215860d = bVar;
        this.f215861e = iVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ImageView thumb = (ImageView) obj;
        kotlin.jvm.internal.o.g(thumb, "thumb");
        kotlin.jvm.internal.o.g((ImageView) obj2, "<anonymous parameter 1>");
        hs.c0 c0Var = (hs.c0) bv4.n0.c(hs.c0.class);
        Context context = thumb.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ls.k kVar = new ls.k("RecordDetailUrl", this.f215860d.f348870e, this.f215861e.f215885e.k());
        kVar.f299411e = false;
        ((gs.s) c0Var).Ca(context, kVar, thumb);
        return oh5.f0.f319900a;
    }
}
