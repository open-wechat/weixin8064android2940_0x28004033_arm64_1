package ki0;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f289636d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar) {
        super(0);
        this.f289636d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        q qVar = this.f289636d;
        if (qVar.f289655g != k.f289631d) {
            m2.e("FinderLivePublishMediaStream", "currentState: " + qVar.f289655g, null);
        } else {
            if (qVar.f289654f != null) {
                m2.s("FinderLivePublishMediaStream", "Has nextDataWrap", null);
                qVar.f289653e = qVar.f289654f;
                qVar.f289654f = null;
            }
            if (qVar.f289653e == null) {
                m2.e("FinderLivePublishMediaStream", "currentDataWrap is null", null);
            } else {
                String str = qVar.f289651c;
                if (!(str == null || str.length() == 0)) {
                    qVar.f289658j = true;
                }
                m2.j("FinderLivePublishMediaStream", "Call realPublishMediaStream, forceRetryStartWhenUpdateFailed: " + qVar.f289658j, null);
                qVar.e();
            }
        }
        return f0.f319900a;
    }
}
