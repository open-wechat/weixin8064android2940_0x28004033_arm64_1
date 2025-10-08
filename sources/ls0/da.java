package ls0;

import com.tencent.maas.camstudio.MJCamSpatialDesc;
import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class da extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJCamSpatialDesc f299529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(MJCamSpatialDesc mJCamSpatialDesc) {
        super(2);
        this.f299529d = mJCamSpatialDesc;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camoSession.m(this.f299529d, new xa(cb6));
        return oh5.f0.f319900a;
    }
}
