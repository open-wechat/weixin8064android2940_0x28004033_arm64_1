package ls0;

import com.tencent.maas.camstudio.MJCamMusicDesc;
import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class s9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MJCamMusicDesc f299995d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(MJCamMusicDesc mJCamMusicDesc) {
        super(2);
        this.f299995d = mJCamMusicDesc;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camoSession.b(this.f299995d, new xa(cb6));
        return oh5.f0.f319900a;
    }
}
