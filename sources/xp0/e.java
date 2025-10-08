package xp0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.FancyTextView;
import di5.p;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import zp0.n0;

/* loaded from: classes6.dex */
public final class e extends q implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FancyTextView f425780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(FancyTextView fancyTextView) {
        super(2);
        this.f425780d = fancyTextView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        vp0.a data = (vp0.a) obj2;
        o.g(data, "data");
        cq0.c cVar = this.f425780d.f65229d;
        if (cVar != null) {
            yp0.h hVar = ((n0) cVar).f446611a.H;
            hVar.getClass();
            kotlinx.coroutines.l.d(hVar.f438292b, null, null, new yp0.e(data, hVar, vp0.b.f385288e, null), 3, null);
        }
        return f0.f319900a;
    }
}
