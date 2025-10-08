package lu;

import com.tencent.mm.sdk.platformtools.z;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.q;

/* loaded from: classes.dex */
public final class b extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final b f300527d = new b();

    public b() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = z.f182616a;
        if (vs4.c.a()) {
            linkedHashMap.put("isDebug", "1");
        }
        return linkedHashMap;
    }
}
