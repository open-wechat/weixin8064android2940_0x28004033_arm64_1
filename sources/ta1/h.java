package ta1;

import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f362825a;

    /* renamed from: b, reason: collision with root package name */
    public String f362826b;

    /* renamed from: c, reason: collision with root package name */
    public String f362827c;

    /* renamed from: d, reason: collision with root package name */
    public int f362828d;

    /* renamed from: e, reason: collision with root package name */
    public final String f362829e;

    /* renamed from: f, reason: collision with root package name */
    public final String f362830f;

    /* renamed from: g, reason: collision with root package name */
    public final long f362831g;

    /* renamed from: h, reason: collision with root package name */
    public final long f362832h;

    /* renamed from: i, reason: collision with root package name */
    public String f362833i;

    public h(String type, String str, String str2, int i16, String str3, String str4, long j16, long j17, String str5, int i17, kotlin.jvm.internal.i iVar) {
        String name = (i17 & 2) != 0 ? "" : str;
        String path = (i17 & 4) != 0 ? "" : str2;
        int i18 = (i17 & 8) != 0 ? 0 : i16;
        String content = (i17 & 16) != 0 ? "" : str3;
        String talker = (i17 & 32) != 0 ? "" : str4;
        long j18 = (i17 & 64) != 0 ? 0L : j16;
        long j19 = (i17 & 128) == 0 ? j17 : 0L;
        String groupOpenID = (i17 & 256) == 0 ? str5 : "";
        o.g(type, "type");
        o.g(name, "name");
        o.g(path, "path");
        o.g(content, "content");
        o.g(talker, "talker");
        o.g(groupOpenID, "groupOpenID");
        this.f362825a = type;
        this.f362826b = name;
        this.f362827c = path;
        this.f362828d = i18;
        this.f362829e = content;
        this.f362830f = talker;
        this.f362831g = j18;
        this.f362832h = j19;
        this.f362833i = groupOpenID;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f362825a, hVar.f362825a) && o.b(this.f362826b, hVar.f362826b) && o.b(this.f362827c, hVar.f362827c) && this.f362828d == hVar.f362828d && o.b(this.f362829e, hVar.f362829e) && o.b(this.f362830f, hVar.f362830f) && this.f362831g == hVar.f362831g && this.f362832h == hVar.f362832h && o.b(this.f362833i, hVar.f362833i);
    }

    public int hashCode() {
        return (((((((((((((((this.f362825a.hashCode() * 31) + this.f362826b.hashCode()) * 31) + this.f362827c.hashCode()) * 31) + Integer.hashCode(this.f362828d)) * 31) + this.f362829e.hashCode()) * 31) + this.f362830f.hashCode()) * 31) + Long.hashCode(this.f362831g)) * 31) + Long.hashCode(this.f362832h)) * 31) + this.f362833i.hashCode();
    }

    public String toString() {
        return "AppBrandOpenMsgMaterial(type=" + this.f362825a + ", name=" + this.f362826b + ", path=" + this.f362827c + ", size=" + this.f362828d + ", content=" + this.f362829e + ", talker=" + this.f362830f + ", timeStamp=" + this.f362831g + ", messageId=" + this.f362832h + ", groupOpenID=" + this.f362833i + ')';
    }
}
