package ls0;

import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;

/* loaded from: classes15.dex */
public final class h9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GeographicInfo f299670d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(GeographicInfo geographicInfo) {
        super(2);
        this.f299670d = geographicInfo;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.P(this.f299670d, new v8(cb6));
        return oh5.f0.f319900a;
    }
}
