package ko0;

import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;

/* loaded from: classes12.dex */
public final class q implements s {

    /* renamed from: a, reason: collision with root package name */
    public final String f291806a;

    /* renamed from: b, reason: collision with root package name */
    public final String f291807b;

    /* renamed from: c, reason: collision with root package name */
    public final String f291808c;

    /* renamed from: d, reason: collision with root package name */
    public final MJAsyncSpeechSubmitResponseInfo f291809d;

    /* renamed from: e, reason: collision with root package name */
    public final Object f291810e;

    public q(String text, String roleID, String roleName, MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo, Object obj) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        kotlin.jvm.internal.o.g(roleName, "roleName");
        this.f291806a = text;
        this.f291807b = roleID;
        this.f291808c = roleName;
        this.f291809d = mJAsyncSpeechSubmitResponseInfo;
        this.f291810e = obj;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f291806a, qVar.f291806a) && kotlin.jvm.internal.o.b(this.f291807b, qVar.f291807b) && kotlin.jvm.internal.o.b(this.f291808c, qVar.f291808c) && kotlin.jvm.internal.o.b(this.f291809d, qVar.f291809d) && kotlin.jvm.internal.o.b(this.f291810e, qVar.f291810e);
    }

    public int hashCode() {
        int iHashCode = ((((this.f291806a.hashCode() * 31) + this.f291807b.hashCode()) * 31) + this.f291808c.hashCode()) * 31;
        MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo = this.f291809d;
        int iHashCode2 = (iHashCode + (mJAsyncSpeechSubmitResponseInfo == null ? 0 : mJAsyncSpeechSubmitResponseInfo.hashCode())) * 31;
        Object obj = this.f291810e;
        return iHashCode2 + (obj != null ? obj.hashCode() : 0);
    }

    public String toString() {
        return "TTSTaskResponse(text=" + this.f291806a + ", roleID=" + this.f291807b + ", roleName=" + this.f291808c + ", response=" + this.f291809d + ", identity=" + this.f291810e + ')';
    }
}
