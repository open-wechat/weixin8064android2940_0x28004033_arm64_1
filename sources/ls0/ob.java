package ls0;

import com.tencent.maas.camstudio.MJCamPreviewSettings;
import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class ob extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb f299899d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJCamPreviewSettings f299900e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(vb vbVar, MJCamPreviewSettings mJCamPreviewSettings) {
        super(2);
        this.f299899d = vbVar;
        this.f299900e = mJCamPreviewSettings;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        vb.M0(this.f299899d, null);
        camoSession.p0(this.f299900e, new nb(cb6, camoSession));
        return oh5.f0.f319900a;
    }
}
