package e85;

import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes10.dex */
public final class d extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f219798d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f219799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(String str, int i16) {
        super(0);
        this.f219798d = str;
        this.f219799e = i16;
    }

    @Override // di5.a
    public Object invoke() {
        String name = "GLHandlerThread-" + this.f219798d + '-' + this.f219799e;
        o.g(name, "name");
        m85.b bVar = m85.a.f303587a;
        if (bVar != null) {
            return bVar.a(name, -4);
        }
        o.o("impl");
        throw null;
    }
}
