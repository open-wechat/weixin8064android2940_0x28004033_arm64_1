package ls0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.instamovie.MJRecordingSettings;

/* loaded from: classes15.dex */
public final class m9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299830d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJRecordingSettings f299831e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJAuditCaptureSettings f299832f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings) {
        super(2);
        this.f299830d = str;
        this.f299831e = mJRecordingSettings;
        this.f299832f = mJAuditCaptureSettings;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        di5.l cb6 = (di5.l) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        v8 v8Var = new v8(cb6);
        camSession.X(this.f299830d, this.f299831e, this.f299832f, v8Var);
        return oh5.f0.f319900a;
    }
}
