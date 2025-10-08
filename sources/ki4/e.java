package ki4;

import java.util.List;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f290369d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f290370e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, List list) {
        super(2);
        this.f290369d = kVar;
        this.f290370e = list;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String key = (String) obj;
        JSONObject value = (JSONObject) obj2;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        if (kotlin.jvm.internal.o.b(ii4.a.d(value, "nickname"), this.f290369d.f290412f)) {
            this.f290370e.add(key);
        }
        return oh5.f0.f319900a;
    }
}
