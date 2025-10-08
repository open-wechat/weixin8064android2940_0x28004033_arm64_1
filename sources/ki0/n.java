package ki0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f289637d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f289638e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f289639f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f289640g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, int i16, String str2, q qVar) {
        super(0);
        this.f289637d = str;
        this.f289638e = i16;
        this.f289639f = str2;
        this.f289640g = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("handleStartPublishMediaStreamResult, taskId: ");
        String str = this.f289637d;
        sb6.append(str);
        sb6.append(", code: ");
        int i16 = this.f289638e;
        sb6.append(i16);
        sb6.append(", message: ");
        String str2 = this.f289639f;
        sb6.append(str2);
        m2.j("FinderLivePublishMediaStream", sb6.toString(), null);
        q qVar = this.f289640g;
        if (qVar.f289655g != k.f289632e) {
            m2.e("FinderLivePublishMediaStream", "Invalid currentState: " + qVar.f289655g, null);
        } else {
            qVar.f289655g = k.f289631d;
            if (i16 != 0) {
                q.b(qVar, j.f289627d, str, i16, str2);
            }
            if (str == null || str.length() == 0) {
                qVar.f289656h++;
                m2.e("FinderLivePublishMediaStream", "taskId is empty, requestFailedCount: " + qVar.f289656h, null);
                String str3 = qVar.f289651c;
                if (!(str3 == null || str3.length() == 0)) {
                    m2.e("FinderLivePublishMediaStream", "publishMediaStreamTaskId is not null: " + qVar.f289651c, null);
                    qVar.f289651c = null;
                }
                q.c(qVar);
            } else {
                m2.j("FinderLivePublishMediaStream", "update taskId, lastPublishMediaStreamTaskId: " + qVar.f289652d, null);
                qVar.f289656h = 0;
                qVar.f289652d = null;
                qVar.f289651c = str;
                boolean z16 = i16 != 0;
                if (z16) {
                    qVar.f289658j = true;
                }
                q.a(qVar, z16);
            }
        }
        return f0.f319900a;
    }
}
