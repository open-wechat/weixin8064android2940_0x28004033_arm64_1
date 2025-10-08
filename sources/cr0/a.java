package cr0;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f205465a;

    /* renamed from: b, reason: collision with root package name */
    public final d f205466b;

    /* renamed from: c, reason: collision with root package name */
    public final c f205467c;

    public a(b taskType, d dVar, c cVar) {
        o.g(taskType, "taskType");
        this.f205465a = taskType;
        this.f205466b = dVar;
        this.f205467c = cVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f205465a == aVar.f205465a && o.b(this.f205466b, aVar.f205466b) && o.b(this.f205467c, aVar.f205467c);
    }

    public int hashCode() {
        int iHashCode = this.f205465a.hashCode() * 31;
        d dVar = this.f205466b;
        int iHashCode2 = (iHashCode + (dVar == null ? 0 : dVar.hashCode())) * 31;
        c cVar = this.f205467c;
        return iHashCode2 + (cVar != null ? cVar.hashCode() : 0);
    }

    public String toString() {
        return "AIGCTaskInfo(taskType=" + this.f205465a + ", createTaskInfo=" + this.f205466b + ", queryTaskInfo=" + this.f205467c + ')';
    }
}
