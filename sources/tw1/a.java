package tw1;

import android.database.Cursor;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kw1.i;
import rg0.j1;
import ym5.l;
import yy0.k0;
import yy0.l0;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f367472a = new HashMap();

    public final k0 a(String str) {
        if (l.e(str)) {
            return null;
        }
        Map map = this.f367472a;
        k0 k0VarA = (k0) ((HashMap) map).get(str);
        if (k0VarA == null) {
            try {
                k0VarA = l0.a(hashCode(), j1.u().h() + str, new HashMap(), true);
            } catch (Exception e16) {
                m2.e("EdgeComputingDBService", "[EdgeComputingDBService] getOrCreateDataDB getOrCreateDataDB throw Exception : " + e16.getMessage(), null);
            }
            if (k0VarA != null) {
                ((HashMap) map).put(str, k0VarA);
            }
        }
        return k0VarA;
    }

    public List b(String str, String str2) {
        Cursor cursorA;
        boolean z16;
        if (!l.e(str) && !l.e(str2)) {
            k0 k0VarA = a(str);
            if (k0VarA == null) {
                i.a("EdgeComputingDBService", "[EdgeComputingDBService] queryDataBySQL dataDB is null, dbPath : " + str);
                return null;
            }
            try {
                cursorA = k0VarA.a(str2, null, 0);
            } catch (Exception e16) {
                m2.e("EdgeComputingDBService", "[EdgeComputingDBService] queryDataBySQL rawQuery throw Exception : " + e16.getMessage(), null);
                cursorA = null;
            }
            if (cursorA != null && cursorA.moveToFirst()) {
                String[] columnNames = cursorA.getColumnNames();
                if (columnNames != null && columnNames.length > 0) {
                    ArrayList arrayList = new ArrayList();
                    do {
                        try {
                            try {
                                ArrayList arrayList2 = new ArrayList();
                                for (int i16 = 0; i16 < columnNames.length; i16++) {
                                    try {
                                        arrayList2.add(cursorA.getString(i16));
                                    } catch (Exception unused) {
                                        z16 = true;
                                    }
                                }
                                z16 = false;
                                if (!z16) {
                                    arrayList.add(arrayList2);
                                }
                            } catch (Exception e17) {
                                m2.e("EdgeComputingDBService", "[EdgeComputingDBService] queryDataBySQL moveToNext throw Exception : " + e17.getMessage(), null);
                                if (!cursorA.isClosed()) {
                                }
                            }
                        } finally {
                            if (!cursorA.isClosed()) {
                                cursorA.close();
                            }
                        }
                    } while (cursorA.moveToNext());
                    return arrayList;
                }
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
            }
        }
        return null;
    }

    public void c() {
        Map map = this.f367472a;
        for (k0 k0Var : ((HashMap) map).values()) {
            if (k0Var != null && !k0Var.m()) {
                k0Var.A(hashCode());
            }
        }
        ((HashMap) map).clear();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(21:27|33|(19:37|38|40|(0)|68|(1:69)|124|72|(0)|75|(1:76)|125|90|(0)|93|116|94|95|101)|39|40|(0)|68|(1:69)|124|72|(0)|75|(1:76)|125|90|(0)|93|116|94|95|101) */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0209, code lost:
    
        r11 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x020a, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.e("EdgeComputingDBService", "[EdgeComputingDBService] saveDatasToDB throw Exception : " + r11.getMessage(), null);
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0142 A[LOOP:1: B:69:0x013c->B:71:0x0142, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(java.lang.String r11, java.lang.String r12, java.util.List r13, java.util.List r14) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 563
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tw1.a.d(java.lang.String, java.lang.String, java.util.List, java.util.List):boolean");
    }
}
