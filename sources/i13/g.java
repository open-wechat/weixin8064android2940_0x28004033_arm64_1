package i13;

import com.tencent.mm.plugin.luckymoney.model.z0;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes10.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f266205a = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f266206b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f266207c = new HashMap();

    public static z0 a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return (z0) ((HashMap) f266205a).get(str);
    }

    public static void b(String str, z0 z0Var) {
        ((HashMap) f266205a).put(str, z0Var);
    }
}
