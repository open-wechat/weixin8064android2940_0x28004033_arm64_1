package g10;

import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.uz;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class n implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k30.g f234960d;

    public n(k30.g gVar) {
        this.f234960d = gVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        k30.h hVar = (k30.h) obj;
        m2.j("MicroMsg.ForwardImgUIC", "forwardMsgInfo " + hVar.f285962a, null);
        k30.i iVar = k30.i.f285966d;
        k30.i iVar2 = hVar.f285962a;
        if (iVar2 == iVar) {
            UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
            long j16 = hVar.f285964c;
            uz uzVar = updateForwardMsgIdEvent.f52257g;
            uzVar.f214304a = j16;
            uzVar.f214305b = 0;
            uzVar.f214306c = this.f234960d.f285956d;
            updateForwardMsgIdEvent.e();
        } else if (iVar2 == k30.i.f285971i) {
            zs4.b.g(m.f234959d);
        }
        return oh5.f0.f319900a;
    }
}
