package md;

import android.util.SparseArray;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import fg.h;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public class g {

    /* renamed from: l */
    public static final SparseArray f303882l = new SparseArray();

    /* renamed from: f */
    public h f303888f;

    /* renamed from: a */
    public int f303883a = 0;

    /* renamed from: b */
    public long f303884b = 0;

    /* renamed from: c */
    public long f303885c = 0;

    /* renamed from: d */
    public String f303886d = "";

    /* renamed from: e */
    public boolean f303887e = false;

    /* renamed from: g */
    public int f303889g = -1;

    /* renamed from: h */
    public float f303890h = -1.0f;

    /* renamed from: i */
    public final CopyOnWriteArrayList f303891i = new CopyOnWriteArrayList();

    /* renamed from: j */
    public final f f303892j = new f(null);

    /* renamed from: k */
    public final v0 f303893k = new c(this);

    public static g a(String str) {
        g gVar;
        int iHashCode = str.hashCode();
        SparseArray sparseArray = f303882l;
        synchronized (sparseArray) {
            gVar = (g) sparseArray.get(iHashCode);
            if (gVar == null) {
                gVar = new g();
                sparseArray.put(iHashCode, gVar);
            }
        }
        return gVar;
    }

    public static void b(String str) {
        g gVar;
        int iHashCode = str.hashCode();
        SparseArray sparseArray = f303882l;
        synchronized (sparseArray) {
            int iIndexOfKey = sparseArray.indexOfKey(iHashCode);
            if (iIndexOfKey >= 0) {
                gVar = (g) sparseArray.valueAt(iIndexOfKey);
                sparseArray.removeAt(iIndexOfKey);
            } else {
                gVar = null;
            }
        }
        if (gVar != null) {
            m2.j("MicroMsg.MBNiReporter", "hy: release!", null);
            x0.e(gVar.f303886d, gVar.f303893k);
        }
    }
}
