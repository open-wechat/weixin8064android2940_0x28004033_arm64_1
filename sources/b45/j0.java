package b45;

import com.tencent.mm.autogen.events.UpdateForwardMsgIdEvent;
import dl.uz;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f12144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f12145e;

    public j0(String str, String str2) {
        this.f12144d = str;
        this.f12145e = str2;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        k30.h hVar = (k30.h) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImgUpload.ImgRetransmitLogic", this.f12144d + " resultType:" + hVar.f285962a + " localId:" + hVar.f285964c, null);
        k30.i iVar = k30.i.f285966d;
        k30.i iVar2 = hVar.f285962a;
        if (iVar2 == iVar) {
            UpdateForwardMsgIdEvent updateForwardMsgIdEvent = new UpdateForwardMsgIdEvent();
            long j16 = hVar.f285964c;
            uz uzVar = updateForwardMsgIdEvent.f52257g;
            uzVar.f214304a = j16;
            uzVar.f214305b = 0;
            uzVar.f214306c = this.f12145e;
            updateForwardMsgIdEvent.e();
        } else if (iVar2 == k30.i.f285971i) {
            zs4.b.g(i0.f12131d);
        }
        return oh5.f0.f319900a;
    }
}
