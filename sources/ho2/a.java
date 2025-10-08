package ho2;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f263766a;

    /* renamed from: b, reason: collision with root package name */
    public final String f263767b;

    /* renamed from: c, reason: collision with root package name */
    public final String f263768c;

    public a(String content, String highLightInContent, String url) {
        o.g(content, "content");
        o.g(highLightInContent, "highLightInContent");
        o.g(url, "url");
        this.f263766a = content;
        this.f263767b = highLightInContent;
        this.f263768c = url;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f263766a, aVar.f263766a) && o.b(this.f263767b, aVar.f263767b) && o.b(this.f263768c, aVar.f263768c);
    }

    public int hashCode() {
        return (((this.f263766a.hashCode() * 31) + this.f263767b.hashCode()) * 31) + this.f263768c.hashCode();
    }

    public String toString() {
        return "LawData(content=" + this.f263766a + ", highLightInContent=" + this.f263767b + ", url=" + this.f263768c + ')';
    }

    public /* synthetic */ a(String str, String str2, String str3, int i16, i iVar) {
        this(str, (i16 & 2) != 0 ? "" : str2, (i16 & 4) != 0 ? "" : str3);
    }
}
