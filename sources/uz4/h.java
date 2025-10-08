package uz4;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f377216a;

    /* renamed from: b, reason: collision with root package name */
    public final String f377217b;

    /* renamed from: c, reason: collision with root package name */
    public final int f377218c;

    /* renamed from: d, reason: collision with root package name */
    public final String f377219d;

    /* renamed from: e, reason: collision with root package name */
    public final String f377220e;

    /* renamed from: f, reason: collision with root package name */
    public final String f377221f;

    /* renamed from: g, reason: collision with root package name */
    public final String f377222g;

    public h(String item_topic, String item_content, int i16, String ext_item_content, String ext_item_reason, String dynamic_recommend_reason, String str) {
        kotlin.jvm.internal.o.g(item_topic, "item_topic");
        kotlin.jvm.internal.o.g(item_content, "item_content");
        kotlin.jvm.internal.o.g(ext_item_content, "ext_item_content");
        kotlin.jvm.internal.o.g(ext_item_reason, "ext_item_reason");
        kotlin.jvm.internal.o.g(dynamic_recommend_reason, "dynamic_recommend_reason");
        this.f377216a = item_topic;
        this.f377217b = item_content;
        this.f377218c = i16;
        this.f377219d = ext_item_content;
        this.f377220e = ext_item_reason;
        this.f377221f = dynamic_recommend_reason;
        this.f377222g = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return kotlin.jvm.internal.o.b(this.f377216a, hVar.f377216a) && kotlin.jvm.internal.o.b(this.f377217b, hVar.f377217b) && this.f377218c == hVar.f377218c && kotlin.jvm.internal.o.b(this.f377219d, hVar.f377219d) && kotlin.jvm.internal.o.b(this.f377220e, hVar.f377220e) && kotlin.jvm.internal.o.b(this.f377221f, hVar.f377221f) && kotlin.jvm.internal.o.b(this.f377222g, hVar.f377222g);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f377216a.hashCode() * 31) + this.f377217b.hashCode()) * 31) + Integer.hashCode(this.f377218c)) * 31) + this.f377219d.hashCode()) * 31) + this.f377220e.hashCode()) * 31) + this.f377221f.hashCode()) * 31;
        String str = this.f377222g;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "InfoItem(item_topic=" + this.f377216a + ", item_content=" + this.f377217b + ", item_maxline=" + this.f377218c + ", ext_item_content=" + this.f377219d + ", ext_item_reason=" + this.f377220e + ", dynamic_recommend_reason=" + this.f377221f + ", reason_type=" + this.f377222g + ')';
    }

    public /* synthetic */ h(String str, String str2, int i16, String str3, String str4, String str5, String str6, int i17, kotlin.jvm.internal.i iVar) {
        this(str, str2, i16, str3, str4, str5, (i17 & 64) != 0 ? null : str6);
    }
}
