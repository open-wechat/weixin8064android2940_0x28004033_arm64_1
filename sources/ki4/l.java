package ki4;

import com.tencent.mm.sdk.platformtools.d8;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class l extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f290432d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(Map map) {
        super(2);
        this.f290432d = map;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String key = (String) obj;
        JSONObject value = (JSONObject) obj2;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        int iA = d8.a(key);
        if (iA > 0) {
            this.f290432d.put(key, new m(iA, value));
        }
        return oh5.f0.f319900a;
    }
}
