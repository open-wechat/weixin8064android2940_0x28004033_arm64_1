package ls0;

import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class r7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r7(String str) {
        super(2);
        this.f299969d = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.e(this.f299969d, new v8(cb6));
        return oh5.f0.f319900a;
    }
}
