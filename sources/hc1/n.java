package hc1;

/* loaded from: classes6.dex */
public final class n extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f260512d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str) {
        super(1);
        this.f260512d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.appbrand.task.j it = (com.tencent.mm.plugin.appbrand.task.j) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return Boolean.valueOf(kotlin.jvm.internal.o.b(it.i(), this.f260512d));
    }
}
