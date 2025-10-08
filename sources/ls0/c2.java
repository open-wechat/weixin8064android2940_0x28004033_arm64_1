package ls0;

import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.instamovie.MJRecordingSettings;

/* loaded from: classes15.dex */
public final class c2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f2 f299484d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299485e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJRecordingSettings f299486f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ MJAuditCaptureSettings f299487g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(f2 f2Var, String str, MJRecordingSettings mJRecordingSettings, MJAuditCaptureSettings mJAuditCaptureSettings) {
        super(1);
        this.f299484d = f2Var;
        this.f299485e = str;
        this.f299486f = mJRecordingSettings;
        this.f299487g = mJAuditCaptureSettings;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        di5.l it = (di5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        MJCamSession mJCamSession = this.f299484d.f299566d;
        i1 i1Var = new i1(it);
        mJCamSession.X(this.f299485e, this.f299486f, this.f299487g, i1Var);
        return oh5.f0.f319900a;
    }
}
