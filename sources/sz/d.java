package sz;

import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (ty1.b.f368054b == null) {
            ty1.b.f368054b = new ty1.b();
        }
        ty1.b bVar = ty1.b.f368054b;
        bVar.getClass();
        ((rd5.t0) rd5.t0.f344539d).g(new ty1.a(bVar));
        return false;
    }
}
