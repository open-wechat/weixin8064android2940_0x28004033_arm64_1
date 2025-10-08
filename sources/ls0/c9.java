package ls0;

import com.tencent.maas.camstudio.MJCamFilterDesc;
import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class c9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJCamFilterDesc f299507d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9(MJCamFilterDesc mJCamFilterDesc) {
        super(2);
        this.f299507d = mJCamFilterDesc;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.L(this.f299507d, new v8(cb6));
        return oh5.f0.f319900a;
    }
}
