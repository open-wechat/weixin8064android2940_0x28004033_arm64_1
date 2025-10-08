package sq4;

import com.github.henryye.nativeiv.bitmap.NativeBitmapStruct;
import java.util.HashMap;

/* loaded from: classes13.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final HashMap f357983a;

    /* renamed from: b, reason: collision with root package name */
    public static final zs2.a f357984b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f357985c;

    static {
        HashMap map = new HashMap();
        f357983a = map;
        f357984b = new zs2.a();
        HashMap map2 = new HashMap();
        f357985c = map2;
        Integer numValueOf = Integer.valueOf(NativeBitmapStruct.GLFormat.GL_RGB);
        b bVar = new b();
        synchronized (map) {
            if ((map.containsKey(numValueOf) ^ true ? map : null) != null) {
                map.put(numValueOf, bVar);
            }
        }
        b bVar2 = new b();
        synchronized (map2) {
            if ((map2.containsKey("/cgi-bin/micromsg-bin/findergetlivetips") ^ true ? map2 : null) != null) {
                map2.put("/cgi-bin/micromsg-bin/findergetlivetips", bVar2);
            }
        }
    }
}
