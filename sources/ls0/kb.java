package ls0;

import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.moviecomposing.segments.GeographicInfo;

/* loaded from: classes15.dex */
public final class kb extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GeographicInfo f299773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(GeographicInfo geographicInfo) {
        super(2);
        this.f299773d = geographicInfo;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camoSession.i0(this.f299773d, new xa(cb6));
        return oh5.f0.f319900a;
    }
}
