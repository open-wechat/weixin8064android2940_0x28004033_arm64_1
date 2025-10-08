package ko0;

import com.tencent.maas.speech.MJAsyncSpeechSubmitResponseInfo;

/* loaded from: classes12.dex */
public final class b implements s {

    /* renamed from: a, reason: collision with root package name */
    public final MJAsyncSpeechSubmitResponseInfo f291754a;

    /* renamed from: b, reason: collision with root package name */
    public final long f291755b;

    /* renamed from: c, reason: collision with root package name */
    public final float f291756c;

    public b(MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo, long j16, float f16) {
        this.f291754a = mJAsyncSpeechSubmitResponseInfo;
        this.f291755b = j16;
        this.f291756c = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.o.b(this.f291754a, bVar.f291754a) && this.f291755b == bVar.f291755b && Float.compare(this.f291756c, bVar.f291756c) == 0;
    }

    public int hashCode() {
        MJAsyncSpeechSubmitResponseInfo mJAsyncSpeechSubmitResponseInfo = this.f291754a;
        return ((((mJAsyncSpeechSubmitResponseInfo == null ? 0 : mJAsyncSpeechSubmitResponseInfo.hashCode()) * 31) + Long.hashCode(this.f291755b)) * 31) + Float.hashCode(this.f291756c);
    }

    public String toString() {
        return "ASRPartTaskResponse(response=" + this.f291754a + ", timeOffsetMs=" + this.f291755b + ", speed=" + this.f291756c + ')';
    }
}
