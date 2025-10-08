package ls0;

import com.tencent.maas.camerafun.MJRecordingFinishInfo;
import com.tencent.maas.camstudio.MJCamSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class n9 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f299868d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n9(boolean z16) {
        super(2);
        this.f299868d = z16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJCamSession camSession = (MJCamSession) obj;
        final di5.p cb6 = (di5.p) obj2;
        kotlin.jvm.internal.o.g(camSession, "camSession");
        kotlin.jvm.internal.o.g(cb6, "cb");
        camSession.Y(this.f299868d, new com.tencent.maas.camstudio.h0(cb6) { // from class: ls0.w8

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ di5.p f300133a;

            {
                kotlin.jvm.internal.o.g(cb6, "function");
                this.f300133a = cb6;
            }

            @Override // com.tencent.maas.camstudio.h0
            public final /* synthetic */ void a(MJRecordingFinishInfo mJRecordingFinishInfo, MJError mJError) {
                this.f300133a.invoke(mJRecordingFinishInfo, mJError);
            }
        });
        return oh5.f0.f319900a;
    }
}
