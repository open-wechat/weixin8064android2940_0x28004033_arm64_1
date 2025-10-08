package em4;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;

/* loaded from: classes6.dex */
public class d {

    /* renamed from: b */
    public static volatile d f222134b;

    /* renamed from: c */
    public static final Object f222135c = new Object();

    /* renamed from: a */
    public final ConcurrentHashMap f222136a = new ConcurrentHashMap();

    public static d a() {
        if (f222134b == null) {
            synchronized (f222135c) {
                if (f222134b == null) {
                    f222134b = new d();
                }
            }
        }
        return f222134b;
    }

    public boolean b() throws IOException {
        ConcurrentHashMap concurrentHashMap = this.f222136a;
        if (concurrentHashMap == null || concurrentHashMap.size() == 0) {
            return false;
        }
        Collection collectionValues = concurrentHashMap.values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add((c) it.next());
        }
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            c cVar = (c) it5.next();
            k kVar = cVar.f222122d;
            if (kVar.f222155j && concurrentHashMap.containsKey(kVar.f222146a)) {
                cVar.f222131p = true;
                try {
                    HttpURLConnection httpURLConnection = cVar.f222124f;
                    if (httpURLConnection != null) {
                        try {
                            httpURLConnection.getInputStream().close();
                        } catch (Exception e16) {
                            m2.e("MicroMsg.Wepkg.WePkgDownloadTask", e16.getMessage(), null);
                        }
                        cVar.f222124f.disconnect();
                    }
                    Future future = cVar.f222123e;
                    if (future != null) {
                        future.cancel(false);
                    }
                } catch (Exception e17) {
                    m2.j("MicroMsg.Wepkg.WePkgDownloadTask", "stop, " + e17.getMessage(), null);
                }
                concurrentHashMap.remove(cVar.f222122d.f222146a);
            }
        }
        arrayList.clear();
        return true;
    }
}
