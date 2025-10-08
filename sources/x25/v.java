package x25;

import com.tencent.mm.plugin.mvvmlist.MvvmList;

/* loaded from: classes.dex */
public final class v extends ft4.b {

    /* renamed from: b */
    public final s25.j f419650b;

    /* renamed from: c */
    public final MvvmList f419651c;

    public v(s25.j item, MvvmList mvvmList) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f419650b = item;
        this.f419651c = mvvmList;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        return kotlin.jvm.internal.o.b(this.f419650b, vVar.f419650b) && kotlin.jvm.internal.o.b(this.f419651c, vVar.f419651c);
    }

    public int hashCode() {
        int iHashCode = this.f419650b.hashCode() * 31;
        MvvmList mvvmList = this.f419651c;
        return iHashCode + (mvvmList == null ? 0 : mvvmList.hashCode());
    }

    public String toString() {
        return "SearchMoreClickAction(item=" + this.f419650b + ", searchMvvmList=" + this.f419651c + ')';
    }
}
