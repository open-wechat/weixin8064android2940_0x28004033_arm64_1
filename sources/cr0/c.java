package cr0;

import com.tencent.maas.camstudio.MJAIGCQueryResponse;
import com.tencent.maas.instamovie.base.MJError;
import kotlin.jvm.internal.o;
import wq4.ez0;

/* loaded from: classes6.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final MJError f205471a;

    /* renamed from: b, reason: collision with root package name */
    public final MJAIGCQueryResponse f205472b;

    /* renamed from: c, reason: collision with root package name */
    public final ez0 f205473c;

    public c(MJError mJError, MJAIGCQueryResponse mJAIGCQueryResponse, ez0 ez0Var) {
        this.f205471a = mJError;
        this.f205472b = mJAIGCQueryResponse;
        this.f205473c = ez0Var;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return o.b(this.f205471a, cVar.f205471a) && o.b(this.f205472b, cVar.f205472b) && o.b(this.f205473c, cVar.f205473c);
    }

    public int hashCode() {
        MJError mJError = this.f205471a;
        int iHashCode = (mJError == null ? 0 : mJError.hashCode()) * 31;
        MJAIGCQueryResponse mJAIGCQueryResponse = this.f205472b;
        int iHashCode2 = (iHashCode + (mJAIGCQueryResponse == null ? 0 : mJAIGCQueryResponse.hashCode())) * 31;
        ez0 ez0Var = this.f205473c;
        return iHashCode2 + (ez0Var != null ? ez0Var.hashCode() : 0);
    }

    public String toString() {
        return "MJAIGCQueryRespExt(error=" + this.f205471a + ", mjResp=" + this.f205472b + ", svrResp=" + this.f205473c + ')';
    }
}
