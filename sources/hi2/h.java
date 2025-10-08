package hi2;

import com.tencent.mm.autogen.events.FeedDeleteEvent;
import dl.ea;

/* loaded from: classes2.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FeedDeleteEvent f261806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f261807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(FeedDeleteEvent feedDeleteEvent, o oVar) {
        super(0);
        this.f261806d = feedDeleteEvent;
        this.f261807e = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        FeedDeleteEvent feedDeleteEvent = this.f261806d;
        feedDeleteEvent.f51594g.getClass();
        ea eaVar = feedDeleteEvent.f51594g;
        long j16 = eaVar.f212690a;
        o oVar = this.f261807e;
        if (j16 != 0) {
            y.i2(oVar.f261852d, j16, false, 2, null);
        } else {
            d05.e.launch$default(oVar.f261852d, null, null, new l(oVar, eaVar.f212691b, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
