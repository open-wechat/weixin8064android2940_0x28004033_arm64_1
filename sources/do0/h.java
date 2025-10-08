package do0;

import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final r6 f215135a;

    /* renamed from: b, reason: collision with root package name */
    public final String f215136b;

    public h(r6 subtitleFolder, String hexKey) {
        kotlin.jvm.internal.o.g(subtitleFolder, "subtitleFolder");
        kotlin.jvm.internal.o.g(hexKey, "hexKey");
        this.f215135a = subtitleFolder;
        this.f215136b = hexKey;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f215135a, hVar.f215135a) && kotlin.jvm.internal.o.b(this.f215136b, hVar.f215136b);
    }

    public int hashCode() {
        return (this.f215135a.hashCode() * 31) + this.f215136b.hashCode();
    }

    public String toString() {
        return "SubtitleUniqueHexKey(subtitleFolder=" + this.f215135a + ", hexKey=" + this.f215136b + ')';
    }
}
