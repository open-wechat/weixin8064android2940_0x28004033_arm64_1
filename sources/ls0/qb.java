package ls0;

import com.tencent.maas.camstudio.MJCamPreviewSettings;
import com.tencent.maas.camstudio.MJCamoSession;

/* loaded from: classes15.dex */
public final class qb extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vb f299958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f299959e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJCamPreviewSettings f299960f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(vb vbVar, di5.l lVar, MJCamPreviewSettings mJCamPreviewSettings) {
        super(2);
        this.f299958d = vbVar;
        this.f299959e = lVar;
        this.f299960f = mJCamPreviewSettings;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        vb.M0(this.f299958d, this.f299959e);
        camoSession.p0(this.f299960f, new pb(cb6, camoSession));
        return oh5.f0.f319900a;
    }
}
