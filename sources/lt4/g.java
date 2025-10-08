package lt4;

/* loaded from: classes4.dex */
public final class g extends a {

    /* renamed from: e, reason: collision with root package name */
    public final String f300482e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String name, String dataType, String tableName, String referTo, String function) {
        super(name, dataType, tableName, referTo);
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(dataType, "dataType");
        kotlin.jvm.internal.o.g(tableName, "tableName");
        kotlin.jvm.internal.o.g(referTo, "referTo");
        kotlin.jvm.internal.o.g(function, "function");
        this.f300482e = function;
    }

    @Override // lt4.a
    public String z() {
        return this.f300482e + '(' + super.z() + ')';
    }
}
