package ti5;

import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class w0 extends j2 {

    /* renamed from: a, reason: collision with root package name */
    public final List f364925a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f364926b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(List underlyingPropertyNamesToTypes) {
        super(null);
        kotlin.jvm.internal.o.g(underlyingPropertyNamesToTypes, "underlyingPropertyNamesToTypes");
        this.f364925a = underlyingPropertyNamesToTypes;
        Map mapO = ph5.c1.o(underlyingPropertyNamesToTypes);
        if (!(mapO.size() == underlyingPropertyNamesToTypes.size())) {
            throw new IllegalArgumentException("Some properties have the same names".toString());
        }
        this.f364926b = mapO;
    }

    @Override // ti5.j2
    public boolean a(sj5.g name) {
        kotlin.jvm.internal.o.g(name, "name");
        return this.f364926b.containsKey(name);
    }

    @Override // ti5.j2
    public List b() {
        return this.f364925a;
    }

    public String toString() {
        return "MultiFieldValueClassRepresentation(underlyingPropertyNamesToTypes=" + this.f364925a + ')';
    }
}
