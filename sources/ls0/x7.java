package ls0;

import com.tencent.maas.camstudio.MJCamSession;

/* loaded from: classes15.dex */
public final class x7 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final x7 f300165d = new x7();

    public x7() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.i(new v8(cb6));
        return oh5.f0.f319900a;
    }
}
