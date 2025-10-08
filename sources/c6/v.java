package c6;

import t5.q0;

/* loaded from: classes11.dex */
public class v {

    /* renamed from: a, reason: collision with root package name */
    public String f19739a;

    /* renamed from: b, reason: collision with root package name */
    public q0 f19740b;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (this.f19740b != vVar.f19740b) {
            return false;
        }
        return this.f19739a.equals(vVar.f19739a);
    }

    public int hashCode() {
        return (this.f19739a.hashCode() * 31) + this.f19740b.hashCode();
    }
}
