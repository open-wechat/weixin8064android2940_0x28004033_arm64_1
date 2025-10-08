package h21;

import android.database.Cursor;
import android.net.Uri;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public class c5 {

    /* renamed from: a */
    public static final Uri f258141a = Uri.parse("content://" + ye.a.f435039a + "/WxaAttributesTable");

    /* renamed from: b */
    public static final c5 f258142b = new c5();

    public List a(List list, String... strArr) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(list);
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            arrayList.set(i16, String.format(Locale.ENGLISH, "'%s'", arrayList.get(i16)));
        }
        try {
            Cursor cursorQuery = com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().query(f258141a, strArr.length <= 0 ? null : strArr, String.format(Locale.ENGLISH, "%s in (%s)", "appId", ym5.l.h(arrayList, ",")), null, null);
            try {
                LinkedList linkedList = new LinkedList();
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    do {
                        b5 b5Var = new b5();
                        b5Var.convertFrom(cursorQuery);
                        linkedList.add(b5Var);
                    } while (cursorQuery.moveToNext());
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return linkedList;
            } finally {
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("Luggage.WxaAttrsContentResolver", "batchQueryWithAppIds appIdList.size:%d, t=%s", Integer.valueOf(list.size()), th6);
            return null;
        }
    }

    public b5 b(String str, String... strArr) {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        b5 b5VarC = c(null, String.format("%s=?", "appId"), new String[]{str});
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.WxaAttrsContentResolver", "queryWithAppId appId:%s, cost:%dms, columns:%s", str, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Arrays.toString(strArr));
        return b5VarC;
    }

    public final b5 c(String[] strArr, String str, String[] strArr2) {
        Cursor cursorQuery = com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().query(f258141a, strArr, str, strArr2, null);
        b5 b5Var = null;
        if (cursorQuery == null) {
            return null;
        }
        if (!cursorQuery.isClosed() && cursorQuery.moveToFirst()) {
            b5Var = new b5();
            b5Var.convertFrom(cursorQuery);
        }
        cursorQuery.close();
        return b5Var;
    }
}
