package gq0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetContentDescView;
import zp0.m0;
import zp0.n0;
import zp0.v0;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SetContentDescView f255341d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(SetContentDescView setContentDescView) {
        super(2);
        this.f255341d = setContentDescView;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((Number) obj).intValue();
        gp0.n data = (gp0.n) obj2;
        kotlin.jvm.internal.o.g(data, "data");
        cq0.b bVar = this.f255341d.f65250d;
        if (bVar != null) {
            MJID clipSegmentID = data.f255126a;
            kotlin.jvm.internal.o.g(clipSegmentID, "clipSegmentID");
            v0 v0Var = ((n0) bVar).f446611a;
            kotlinx.coroutines.l.d(v0Var.getMainScope(), null, null, new m0(v0Var, clipSegmentID, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
