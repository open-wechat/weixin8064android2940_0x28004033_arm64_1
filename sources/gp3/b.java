package gp3;

/* loaded from: classes14.dex */
public final class b extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.protobuf.i f255141d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f255142e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Integer f255143f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(com.tencent.mm.protobuf.i iVar, j jVar, Integer num) {
        super(1);
        this.f255141d = iVar;
        this.f255142e = jVar;
        this.f255143f = num;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q visitor = (q) obj;
        kotlin.jvm.internal.o.g(visitor, "visitor");
        Class cls = this.f255141d.f181697a.f181703e;
        kotlin.jvm.internal.o.d(cls);
        j jVar = (j) cls.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        jVar.set__parentVisitor(visitor);
        jVar.__firstEnter = false;
        j jVar2 = this.f255142e;
        jVar.__lazy = jVar2.__lazy;
        jVar.__parser = jVar2.__parser;
        jVar2.addElement(this.f255143f.intValue(), jVar);
        return jVar;
    }
}
