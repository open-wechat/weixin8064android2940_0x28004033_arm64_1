package gc3;

import com.tencent.mm.sdk.platformtools.r4;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f237244a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f237245b = new HashMap();

    public final r4 a(String str) {
        r4 r4Var;
        HashMap map = f237245b;
        synchronized (map) {
            Object objI = map.get(str);
            if (objI == null) {
                objI = r4.I("NewLifeConfig." + str, 2, null);
                o.f(objI, "getMMKV(...)");
                map.put(str, objI);
            }
            r4Var = (r4) objI;
        }
        return r4Var;
    }
}
