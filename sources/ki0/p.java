package ki0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f289645d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f289647f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f289648g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, int i16, String str2, q qVar) {
        super(0);
        this.f289645d = str;
        this.f289646e = i16;
        this.f289647f = str2;
        this.f289648g = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("handleUpdatePublishMediaStreamResult, taskId: ");
        String str = this.f289645d;
        sb6.append(str);
        sb6.append(", code: ");
        int i16 = this.f289646e;
        sb6.append(i16);
        sb6.append(", message: ");
        String str2 = this.f289647f;
        sb6.append(str2);
        m2.j("FinderLivePublishMediaStream", sb6.toString(), null);
        q qVar = this.f289648g;
        if (qVar.f289655g != k.f289633f) {
            m2.e("FinderLivePublishMediaStream", "Invalid currentState: " + qVar.f289655g, null);
        } else {
            qVar.f289655g = k.f289631d;
            String str3 = qVar.f289651c;
            if (str3 == null || str3.length() == 0) {
                m2.e("FinderLivePublishMediaStream", "publishMediaStreamTaskId is empty", null);
            } else {
                if (str == null || str.length() == 0) {
                    m2.e("FinderLivePublishMediaStream", "taskId is empty, publishMediaStreamTaskId: " + qVar.f289651c, null);
                } else if (!kotlin.jvm.internal.o.b(qVar.f289651c, str)) {
                    m2.e("FinderLivePublishMediaStream", "taskId not same, publishMediaStreamTaskId: " + qVar.f289651c, null);
                } else if (i16 == 0) {
                    m2.j("FinderLivePublishMediaStream", "Reset requestFailedCount, forceRetryStartWhenUpdateFailed: " + qVar.f289658j, null);
                    qVar.f289656h = 0;
                    qVar.f289658j = false;
                    q.a(qVar, false);
                } else {
                    q.b(qVar, j.f289628e, str, i16, str2);
                    qVar.f289656h++;
                    m2.j("FinderLivePublishMediaStream", "requestFailedCount: " + qVar.f289656h + ", forceRetryStartWhenUpdateFailed: " + qVar.f289658j, null);
                    if (qVar.f289656h > 2 || qVar.f289658j) {
                        qVar.f289656h = 0;
                        qVar.f289658j = false;
                        qVar.f289652d = qVar.f289651c;
                        qVar.f289651c = null;
                        q.c(qVar);
                    } else {
                        if (qVar.f289657i) {
                            m2.e("FinderLivePublishMediaStream", "shouldPublishMediaStreamAfterDelay is true", null);
                        }
                        qVar.d();
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
