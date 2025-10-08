package oi5;

import java.io.IOException;
import java.util.Map;

/* loaded from: classes7.dex */
public final class g extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Class f320114d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f320115e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(Class cls, Map map) {
        super(0);
        this.f320114d = cls;
        this.f320115e = map;
    }

    @Override // di5.a
    public Object invoke() throws IOException {
        StringBuilder sb6 = new StringBuilder();
        sb6.append('@');
        sb6.append(this.f320114d.getCanonicalName());
        ph5.n0.d0(this.f320115e.entrySet(), sb6, ", ", "(", ")", 0, null, f.f320113d, 48, null);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
