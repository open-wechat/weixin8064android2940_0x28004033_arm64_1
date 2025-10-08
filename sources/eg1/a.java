package eg1;

import com.tencent.mm.sdk.platformtools.r7;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f221187a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f221188b;

    public a(String str) {
        this.f221187a = null;
        this.f221188b = true;
        Map mapA = r7.a(str);
        this.f221187a = mapA;
        if (mapA == null) {
            this.f221188b = false;
            this.f221187a = new HashMap();
        }
    }

    public final int a(String str) {
        Map map = this.f221187a;
        if (((HashMap) map).containsKey(str)) {
            return x8.O((String) ((HashMap) map).get(str), 0);
        }
        return 0;
    }
}
