package lb5;

import android.os.SystemClock;
import android.text.TextUtils;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import kb5.f;
import l.e;
import l.n;
import l.p;
import l.t;
import l.w;

/* loaded from: classes11.dex */
public final class b implements p {

    /* renamed from: a, reason: collision with root package name */
    public final e f297391a = new e("Local", 3);

    @Override // l.p
    public e a() {
        return this.f297391a;
    }

    @Override // l.p
    public f b(w wVar) throws UnknownHostException {
        String[] strArr;
        if (wVar == null) {
            throw new IllegalArgumentException("lookupParams".concat(" can not be null"));
        }
        a aVar = new a();
        aVar.f309755g = SystemClock.elapsedRealtime();
        String str = wVar.f294834o;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("hostname".concat(" can not be empty"));
        }
        String[] strArr2 = l.a.f294774a;
        String[] strArrSplit = str.split(",");
        if (strArrSplit.length > 1) {
            ArrayList arrayList = new ArrayList();
            for (String str2 : strArrSplit) {
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(str2);
                    String[] strArr3 = new String[allByName.length];
                    for (InetAddress inetAddress : allByName) {
                        arrayList.add(str2 + ":" + inetAddress.getHostAddress());
                    }
                } catch (UnknownHostException e16) {
                    g.b.a(3, e16, "LocalDns lookup %s failed", str2);
                }
            }
            strArr = (String[]) arrayList.toArray(new String[arrayList.size()]);
            if (3 >= g.b.f234453a) {
                g.b.b("LocalDns lookup for %s result: %s", str, Arrays.toString(strArr));
            }
        } else {
            try {
                InetAddress[] allByName2 = InetAddress.getAllByName(str);
                strArr2 = new String[allByName2.length];
                for (int i16 = 0; i16 < allByName2.length; i16++) {
                    strArr2[i16] = allByName2[i16].getHostAddress();
                }
                if (3 >= g.b.f234453a) {
                    g.b.b("LocalDns lookup for %s result: %s", str, Arrays.toString(strArr2));
                }
            } catch (UnknownHostException e17) {
                g.b.a(3, e17, "LocalDns lookup %s failed", str);
            }
            strArr = strArr2;
        }
        aVar.h();
        aVar.f309752d = strArr;
        return new f(c.a.o(strArr, wVar), aVar);
    }

    @Override // l.p
    public n c(t tVar) {
        return null;
    }

    @Override // l.p
    public f a(w wVar) {
        a aVar = new a();
        aVar.f309755g = SystemClock.elapsedRealtime();
        aVar.h();
        return new f(aVar.f309752d, aVar);
    }
}
