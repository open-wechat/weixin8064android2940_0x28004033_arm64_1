package ko0;

import com.tencent.mm.vfs.r6;

/* loaded from: classes12.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f291795a;

    /* renamed from: b, reason: collision with root package name */
    public final fo0.a f291796b;

    /* renamed from: c, reason: collision with root package name */
    public final r6 f291797c;

    public n(int i16, fo0.a encodeType, r6 audioPartFile) {
        kotlin.jvm.internal.o.g(encodeType, "encodeType");
        kotlin.jvm.internal.o.g(audioPartFile, "audioPartFile");
        this.f291795a = i16;
        this.f291796b = encodeType;
        this.f291797c = audioPartFile;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f291795a == nVar.f291795a && this.f291796b == nVar.f291796b && kotlin.jvm.internal.o.b(this.f291797c, nVar.f291797c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f291795a) * 31) + this.f291796b.hashCode()) * 31) + this.f291797c.hashCode();
    }

    public String toString() {
        return "PartRequestAudioParams(audioDurationMs=" + this.f291795a + ", encodeType=" + this.f291796b + ", audioPartFile=" + this.f291797c + ')';
    }
}
