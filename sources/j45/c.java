package j45;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* loaded from: classes9.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a() {
        boolean z16 = qy1.d.g().i("clicfg_vas_intent_wrapper_flag", 1, false, false) == 1;
        if (d.f276806c != z16) {
            m2.j("MicroMsg.IntentWrapper", "clicfg_vas_intent_wrapper_flag changed from " + d.f276806c + " to " + z16, null);
            d.f276806c = z16;
        }
        if (z16) {
            return true;
        }
        int i16 = com.tencent.mm.sdk.platformtools.z.f182623h;
        return (i16 == 788529167 || i16 == 788529166) || vs4.c.a();
    }

    public final int b(Object obj) {
        if (obj instanceof String) {
            return ((String) obj).length();
        }
        if (obj instanceof byte[]) {
            return ((byte[]) obj).length;
        }
        int iB = 0;
        if (obj instanceof Bundle) {
            Bundle bundle = (Bundle) obj;
            Set<String> setKeySet = bundle.keySet();
            kotlin.jvm.internal.o.f(setKeySet, "keySet(...)");
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                iB += d.f276804a.b(bundle.get((String) it.next()));
            }
        }
        return iB;
    }

    public final boolean c(Intent intent) {
        boolean z16;
        ComponentName component = intent.getComponent();
        String className = component != null ? component.getClassName() : null;
        Iterator it = d.f276805b.iterator();
        do {
            z16 = false;
            if (!it.hasNext()) {
                return false;
            }
            String str = (String) it.next();
            if (className != null && wk5.n0.y(className, str, false)) {
                z16 = true;
            }
        } while (!z16);
        return true;
    }

    public final String d(Intent intent, String str, long j16, Object value, String str2) {
        String key = str + '_' + j16;
        zs4.d dVar = zs4.e.f447317a;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        zs4.e.f447318b.put(key, value);
        intent.removeExtra(str);
        return str + ',' + j16 + ',' + str2;
    }

    public final void e(Intent intent, String str, String str2, String str3) {
        String str4 = str + '_' + str2;
        int iHashCode = str3.hashCode();
        if (iHashCode == -1377881982) {
            if (str3.equals("bundle")) {
                intent.putExtra(str, (Bundle) zs4.e.f447317a.a(str4));
            }
        } else if (iHashCode == -1374008726) {
            if (str3.equals("byte[]")) {
                intent.putExtra(str, (byte[]) zs4.e.f447317a.a(str4));
            }
        } else if (iHashCode == -891985903 && str3.equals("string")) {
            intent.putExtra(str, (String) zs4.e.f447317a.a(str4));
        }
    }

    public final void f(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
        if (a() && c(intent)) {
            try {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    extras.setClassLoader(d.class.getClassLoader());
                }
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    c cVar = d.f276804a;
                    ArrayList<String> stringArrayList = extras2.getStringArrayList("__transfer__");
                    if (stringArrayList != null) {
                        for (String str : stringArrayList) {
                            kotlin.jvm.internal.o.d(str);
                            List listB0 = wk5.n0.b0(str, new String[]{","}, false, 0, 6, null);
                            if (listB0.size() != 3) {
                                return;
                            }
                            d.f276804a.e(intent, (String) listB0.get(0), (String) listB0.get(1), (String) listB0.get(2));
                            intent.removeExtra("__transfer__");
                        }
                    }
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.IntentWrapper", th6, "unWrap err", new Object[0]);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0123 A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #1 {all -> 0x013a, blocks: (B:45:0x00f2, B:47:0x00f8, B:49:0x00ff, B:51:0x010a, B:62:0x0123, B:54:0x0112, B:57:0x0119), top: B:77:0x00f2 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0138  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g(android.content.Intent r18) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j45.c.g(android.content.Intent):void");
    }
}
