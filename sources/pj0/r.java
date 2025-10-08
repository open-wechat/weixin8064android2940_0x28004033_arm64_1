package pj0;

/* loaded from: classes2.dex */
public class r extends d {

    /* renamed from: f, reason: collision with root package name */
    public final di5.l f327761f;

    /* renamed from: g, reason: collision with root package name */
    public final String f327762g;

    /* renamed from: h, reason: collision with root package name */
    public int f327763h;

    public r(di5.l task, String id6) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(id6, "id");
        this.f327761f = task;
        this.f327762g = id6;
        this.f327763h = -1;
    }

    @Override // pj0.d
    public void a() {
        this.f327761f.invoke(this);
    }

    @Override // pj0.d
    public String d() {
        return this.f327762g;
    }

    public void e() {
    }

    public String toString() {
        return "{token=" + this.f327763h + " id=" + this.f327762g + '}';
    }

    public /* synthetic */ r(di5.l lVar, String str, int i16, kotlin.jvm.internal.i iVar) {
        if ((i16 & 2) != 0) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(System.nanoTime());
            sb6.append('}');
            str = sb6.toString();
        }
        this(lVar, str);
    }
}
