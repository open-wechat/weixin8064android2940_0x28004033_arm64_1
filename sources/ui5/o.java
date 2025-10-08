package ui5;

import java.util.Map;
import kk5.o0;
import ti5.x1;

/* loaded from: classes14.dex */
public final class o implements c {

    /* renamed from: a, reason: collision with root package name */
    public final qi5.o f373306a;

    /* renamed from: b, reason: collision with root package name */
    public final sj5.c f373307b;

    /* renamed from: c, reason: collision with root package name */
    public final Map f373308c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f373309d;

    public o(qi5.o builtIns, sj5.c fqName, Map allValueArguments, boolean z16) {
        kotlin.jvm.internal.o.g(builtIns, "builtIns");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        kotlin.jvm.internal.o.g(allValueArguments, "allValueArguments");
        this.f373306a = builtIns;
        this.f373307b = fqName;
        this.f373308c = allValueArguments;
        this.f373309d = oh5.h.b(oh5.i.f319904e, new n(this));
    }

    @Override // ui5.c
    public sj5.c a() {
        return this.f373307b;
    }

    @Override // ui5.c
    public Map c() {
        return this.f373308c;
    }

    @Override // ui5.c
    public x1 getSource() {
        return x1.f364928a;
    }

    @Override // ui5.c
    public o0 getType() {
        Object value = this.f373309d.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (o0) value;
    }
}
