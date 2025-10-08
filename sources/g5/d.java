package g5;

import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f236083a;

    /* renamed from: b, reason: collision with root package name */
    public final String f236084b;

    /* renamed from: c, reason: collision with root package name */
    public final String f236085c;

    /* renamed from: d, reason: collision with root package name */
    public final List f236086d;

    /* renamed from: e, reason: collision with root package name */
    public final List f236087e;

    public d(String str, String str2, String str3, List list, List list2) {
        this.f236083a = str;
        this.f236084b = str2;
        this.f236085c = str3;
        this.f236086d = Collections.unmodifiableList(list);
        this.f236087e = Collections.unmodifiableList(list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f236083a.equals(dVar.f236083a) && this.f236084b.equals(dVar.f236084b) && this.f236085c.equals(dVar.f236085c) && this.f236086d.equals(dVar.f236086d)) {
            return this.f236087e.equals(dVar.f236087e);
        }
        return false;
    }

    public int hashCode() {
        return (((((((this.f236083a.hashCode() * 31) + this.f236084b.hashCode()) * 31) + this.f236085c.hashCode()) * 31) + this.f236086d.hashCode()) * 31) + this.f236087e.hashCode();
    }

    public String toString() {
        return "ForeignKey{referenceTable='" + this.f236083a + "', onDelete='" + this.f236084b + "', onUpdate='" + this.f236085c + "', columnNames=" + this.f236086d + ", referenceColumnNames=" + this.f236087e + '}';
    }
}
