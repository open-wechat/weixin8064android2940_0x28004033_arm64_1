package xd2;

import java.util.LinkedList;

/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f422782a;

    /* renamed from: b, reason: collision with root package name */
    public String f422783b;

    public y(LinkedList chatroomList, String str, int i16, kotlin.jvm.internal.i iVar) {
        chatroomList = (i16 & 1) != 0 ? new LinkedList() : chatroomList;
        str = (i16 & 2) != 0 ? null : str;
        kotlin.jvm.internal.o.g(chatroomList, "chatroomList");
        this.f422782a = chatroomList;
        this.f422783b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return kotlin.jvm.internal.o.b(this.f422782a, yVar.f422782a) && kotlin.jvm.internal.o.b(this.f422783b, yVar.f422783b);
    }

    public int hashCode() {
        int iHashCode = this.f422782a.hashCode() * 31;
        String str = this.f422783b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LuckyMoneyLiveData(chatroomList=" + this.f422782a + ", clientBuff=" + this.f422783b + ')';
    }
}
