package nx4;

import com.tencent.mm.storage.d3;

/* loaded from: classes7.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final String f315289a;

    /* renamed from: b, reason: collision with root package name */
    public final String f315290b;

    /* renamed from: c, reason: collision with root package name */
    public final d3 f315291c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f315292d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f315293e;

    public p(String talkerUserName, String str, d3 talker, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(talkerUserName, "talkerUserName");
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f315289a = talkerUserName;
        this.f315290b = str;
        this.f315291c = talker;
        this.f315292d = z16;
        this.f315293e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f315289a, pVar.f315289a) && kotlin.jvm.internal.o.b(this.f315290b, pVar.f315290b) && kotlin.jvm.internal.o.b(this.f315291c, pVar.f315291c) && this.f315292d == pVar.f315292d && this.f315293e == pVar.f315293e;
    }

    public int hashCode() {
        int iHashCode = this.f315289a.hashCode() * 31;
        String str = this.f315290b;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.f315291c.hashCode()) * 31) + Boolean.hashCode(this.f315292d)) * 31) + Boolean.hashCode(this.f315293e);
    }

    public String toString() {
        return "ChattingTalkerInfo(talkerUserName=" + this.f315289a + ", talkerNickName=" + this.f315290b + ", talker=" + this.f315291c + ", isGroupChat=" + this.f315292d + ", isAppBrandServiceChat=" + this.f315293e + ')';
    }
}
