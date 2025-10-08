package gq0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetTitleView;
import zp0.n0;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SetTitleView f255348d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(SetTitleView setTitleView) {
        super(1);
        this.f255348d = setTitleView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        qo0.a it = (qo0.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        cq0.e eVar = this.f255348d.f65255d;
        if (eVar != null) {
            ((n0) eVar).a(it);
        }
        return oh5.f0.f319900a;
    }
}
