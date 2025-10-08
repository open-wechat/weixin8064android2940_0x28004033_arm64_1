package be3;

import com.tencent.youtu.YTBizPalmRegister;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f14747a;

    /* renamed from: b, reason: collision with root package name */
    public final YTBizPalmRegister.ImageDataResult f14748b;

    /* renamed from: c, reason: collision with root package name */
    public final YTBizPalmRegister.ImageDataResult f14749c;

    public h(String str, YTBizPalmRegister.ImageDataResult imageDataResult, YTBizPalmRegister.ImageDataResult imageDataResult2) {
        this.f14747a = str;
        this.f14748b = imageDataResult;
        this.f14749c = imageDataResult2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f14747a, hVar.f14747a) && kotlin.jvm.internal.o.b(this.f14748b, hVar.f14748b) && kotlin.jvm.internal.o.b(this.f14749c, hVar.f14749c);
    }

    public int hashCode() {
        String str = this.f14747a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        YTBizPalmRegister.ImageDataResult imageDataResult = this.f14748b;
        int iHashCode2 = (iHashCode + (imageDataResult == null ? 0 : imageDataResult.hashCode())) * 31;
        YTBizPalmRegister.ImageDataResult imageDataResult2 = this.f14749c;
        return iHashCode2 + (imageDataResult2 != null ? imageDataResult2.hashCode() : 0);
    }

    public String toString() {
        return "YTRegisterResult(jsonResult=" + this.f14747a + ", registerImg=" + this.f14748b + ", liveNessImg=" + this.f14749c + ')';
    }
}
