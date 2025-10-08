package cr0;

import com.tencent.maas.camstudio.MJAIGCSubmitResponse;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.jvm.internal.o;
import wq4.wu0;

/* loaded from: classes6.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final MJError f205474a;

    /* renamed from: b, reason: collision with root package name */
    public final MJAIGCSubmitResponse f205475b;

    /* renamed from: c, reason: collision with root package name */
    public final wu0 f205476c;

    public d(MJError mJError, MJAIGCSubmitResponse mJAIGCSubmitResponse, wu0 svrResp) {
        o.g(svrResp, "svrResp");
        this.f205474a = mJError;
        this.f205475b = mJAIGCSubmitResponse;
        this.f205476c = svrResp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f205474a, dVar.f205474a) && o.b(this.f205475b, dVar.f205475b) && o.b(this.f205476c, dVar.f205476c);
    }

    public int hashCode() {
        MJError mJError = this.f205474a;
        int iHashCode = (mJError == null ? 0 : mJError.hashCode()) * 31;
        MJAIGCSubmitResponse mJAIGCSubmitResponse = this.f205475b;
        return ((iHashCode + (mJAIGCSubmitResponse != null ? mJAIGCSubmitResponse.hashCode() : 0)) * 31) + this.f205476c.hashCode();
    }

    public String toString() {
        return "MJAIGCSubmitRespExt(error=" + this.f205474a + ", mjResp=" + this.f205475b + ", svrResp=" + this.f205476c + ')';
    }
}
