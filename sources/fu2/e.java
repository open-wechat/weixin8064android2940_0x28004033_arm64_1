package fu2;

import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f233652a;

    /* renamed from: b, reason: collision with root package name */
    public final String f233653b;

    /* renamed from: c, reason: collision with root package name */
    public final String f233654c;

    public e(String id6, String nickName, String avatar) {
        o.g(id6, "id");
        o.g(nickName, "nickName");
        o.g(avatar, "avatar");
        this.f233652a = id6;
        this.f233653b = nickName;
        this.f233654c = avatar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f233652a, eVar.f233652a) && o.b(this.f233653b, eVar.f233653b) && o.b(this.f233654c, eVar.f233654c);
    }

    public int hashCode() {
        return (((this.f233652a.hashCode() * 31) + this.f233653b.hashCode()) * 31) + this.f233654c.hashCode();
    }

    public String toString() {
        return "SimpleUserInfo(id=" + this.f233652a + ", nickName=" + this.f233653b + ", avatar=" + this.f233654c + ')';
    }
}
