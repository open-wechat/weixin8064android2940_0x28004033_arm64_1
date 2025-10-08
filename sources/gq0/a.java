package gq0;

import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.CaptionView;
import zp0.n0;

/* loaded from: classes6.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptionView f255298d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(CaptionView captionView) {
        super(1);
        this.f255298d = captionView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        cq0.a aVar;
        qo0.a it = (qo0.a) obj;
        kotlin.jvm.internal.o.g(it, "it");
        CaptionView captionView = this.f255298d;
        if (CaptionView.a(captionView, it) && (aVar = captionView.f65249r) != null) {
            ((n0) aVar).a(it);
        }
        return oh5.f0.f319900a;
    }
}
