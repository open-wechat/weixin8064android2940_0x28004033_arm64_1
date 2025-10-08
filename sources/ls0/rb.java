package ls0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.camstudio.MJCamoSession;
import com.tencent.maas.instamovie.MJRecordingSettings;

/* loaded from: classes15.dex */
public final class rb extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJRecordingSettings f299975e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJAuditCaptureSettings f299976f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rb(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings) {
        super(2);
        this.f299974d = str;
        this.f299975e = mJRecordingSettings;
        this.f299976f = mJAuditCaptureSettings;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamoSession camoSession = (MJCamoSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camoSession, "camoSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        xa xaVar = new xa(cb6);
        camoSession.q0(this.f299974d, this.f299975e, this.f299976f, xaVar);
        return oh5.f0.f319900a;
    }
}
