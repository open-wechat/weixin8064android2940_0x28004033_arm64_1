package mg1;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import rn0.q;

/* loaded from: classes7.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final Map f304862a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f304863b;

    public c(String str) {
        this.f304862a = null;
        this.f304863b = true;
        Map mapW = q.w(str);
        this.f304862a = mapW;
        if (mapW == null) {
            this.f304863b = false;
            this.f304862a = new HashMap();
        }
    }

    public final int a(String str) {
        Map map = this.f304862a;
        if (map.containsKey(str)) {
            return x8.O((String) map.get(str), 0);
        }
        return 0;
    }
}
