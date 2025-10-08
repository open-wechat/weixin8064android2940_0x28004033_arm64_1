package fu2;

import java.util.List;
import kotlin.jvm.internal.o;
import oh5.l;

/* loaded from: classes9.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final List f233642a;

    /* renamed from: b, reason: collision with root package name */
    public final l f233643b;

    /* renamed from: c, reason: collision with root package name */
    public final l f233644c;

    /* renamed from: d, reason: collision with root package name */
    public final l f233645d;

    public b(List atAllList, l recentlyMentioned, l admins, l members) {
        o.g(atAllList, "atAllList");
        o.g(recentlyMentioned, "recentlyMentioned");
        o.g(admins, "admins");
        o.g(members, "members");
        this.f233642a = atAllList;
        this.f233643b = recentlyMentioned;
        this.f233644c = admins;
        this.f233645d = members;
    }

    public static b a(b bVar, List atAllList, l recentlyMentioned, l admins, l members, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            atAllList = bVar.f233642a;
        }
        if ((i16 & 2) != 0) {
            recentlyMentioned = bVar.f233643b;
        }
        if ((i16 & 4) != 0) {
            admins = bVar.f233644c;
        }
        if ((i16 & 8) != 0) {
            members = bVar.f233645d;
        }
        bVar.getClass();
        o.g(atAllList, "atAllList");
        o.g(recentlyMentioned, "recentlyMentioned");
        o.g(admins, "admins");
        o.g(members, "members");
        return new b(atAllList, recentlyMentioned, admins, members);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f233642a, bVar.f233642a) && o.b(this.f233643b, bVar.f233643b) && o.b(this.f233644c, bVar.f233644c) && o.b(this.f233645d, bVar.f233645d);
    }

    public int hashCode() {
        return (((((this.f233642a.hashCode() * 31) + this.f233643b.hashCode()) * 31) + this.f233644c.hashCode()) * 31) + this.f233645d.hashCode();
    }

    public String toString() {
        return "MentionUserResultWrapper(atAllList=" + this.f233642a + ", recentlyMentioned=" + this.f233643b + ", admins=" + this.f233644c + ", members=" + this.f233645d + ')';
    }
}
