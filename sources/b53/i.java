package b53;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final String f12679a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12680b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12681c;

    public i(String filePath, String fileId, String aesKey) {
        o.g(filePath, "filePath");
        o.g(fileId, "fileId");
        o.g(aesKey, "aesKey");
        this.f12679a = filePath;
        this.f12680b = fileId;
        this.f12681c = aesKey;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return o.b(this.f12679a, iVar.f12679a) && o.b(this.f12680b, iVar.f12680b) && o.b(this.f12681c, iVar.f12681c);
    }

    public int hashCode() {
        return (((this.f12679a.hashCode() * 31) + this.f12680b.hashCode()) * 31) + this.f12681c.hashCode();
    }

    public String toString() {
        return "TranslationParam(filePath=" + this.f12679a + ", fileId=" + this.f12680b + ", aesKey=" + this.f12681c + ')';
    }

    public /* synthetic */ i(String str, String str2, String str3, int i16, kotlin.jvm.internal.i iVar) {
        this((i16 & 1) != 0 ? "" : str, (i16 & 2) != 0 ? "" : str2, (i16 & 4) != 0 ? "" : str3);
    }
}
