package m62;

import java.util.List;

/* loaded from: classes3.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final List f302877a;

    /* renamed from: b, reason: collision with root package name */
    public final String f302878b;

    public s(List liveList, String chatRoomId) {
        kotlin.jvm.internal.o.g(liveList, "liveList");
        kotlin.jvm.internal.o.g(chatRoomId, "chatRoomId");
        this.f302877a = liveList;
        this.f302878b = chatRoomId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return kotlin.jvm.internal.o.b(this.f302877a, sVar.f302877a) && kotlin.jvm.internal.o.b(this.f302878b, sVar.f302878b);
    }

    public int hashCode() {
        return (this.f302877a.hashCode() * 31) + this.f302878b.hashCode();
    }

    public String toString() {
        return "NewXmlFinderChatRoomLiveTipsbar(liveList=" + this.f302877a + ", chatRoomId=" + this.f302878b + ')';
    }
}
