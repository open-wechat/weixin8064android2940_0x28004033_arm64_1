package ri5;

/* loaded from: classes14.dex */
public abstract class m {

    /* renamed from: a, reason: collision with root package name */
    public final sj5.c f346431a;

    /* renamed from: b, reason: collision with root package name */
    public final String f346432b;

    public m(sj5.c packageFqName, String classNamePrefix, boolean z16, sj5.b bVar) {
        kotlin.jvm.internal.o.g(packageFqName, "packageFqName");
        kotlin.jvm.internal.o.g(classNamePrefix, "classNamePrefix");
        this.f346431a = packageFqName;
        this.f346432b = classNamePrefix;
    }

    public final sj5.g a(int i16) {
        return sj5.g.k(this.f346432b + i16);
    }

    public String toString() {
        return this.f346431a + '.' + this.f346432b + 'N';
    }
}
