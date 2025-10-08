package g5;

import android.database.Cursor;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

/* loaded from: classes11.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final String f236095a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f236096b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f236097c;

    /* renamed from: d, reason: collision with root package name */
    public final Set f236098d;

    public g(String str, Map map, Set set, Set set2) {
        this.f236095a = str;
        this.f236096b = Collections.unmodifiableMap(map);
        this.f236097c = Collections.unmodifiableSet(set);
        this.f236098d = set2 == null ? null : Collections.unmodifiableSet(set2);
    }

    public static g a(i5.b bVar, String str) {
        int i16;
        int i17;
        List list;
        int i18;
        j5.c cVar = (j5.c) bVar;
        Cursor cursorI = cVar.i("PRAGMA table_info(`" + str + "`)");
        HashMap map = new HashMap();
        try {
            if (cursorI.getColumnCount() > 0) {
                int columnIndex = cursorI.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                int columnIndex2 = cursorI.getColumnIndex("type");
                int columnIndex3 = cursorI.getColumnIndex("notnull");
                int columnIndex4 = cursorI.getColumnIndex("pk");
                int columnIndex5 = cursorI.getColumnIndex("dflt_value");
                while (cursorI.moveToNext()) {
                    String string = cursorI.getString(columnIndex);
                    map.put(string, new c(string, cursorI.getString(columnIndex2), cursorI.getInt(columnIndex3) != 0, cursorI.getInt(columnIndex4), cursorI.getString(columnIndex5), 2));
                }
            }
            cursorI.close();
            HashSet hashSet = new HashSet();
            cursorI = cVar.i("PRAGMA foreign_key_list(`" + str + "`)");
            try {
                int columnIndex6 = cursorI.getColumnIndex(d4.COL_ID);
                int columnIndex7 = cursorI.getColumnIndex(TPReportKeys.Common.COMMON_SEQ);
                int columnIndex8 = cursorI.getColumnIndex("table");
                int columnIndex9 = cursorI.getColumnIndex("on_delete");
                int columnIndex10 = cursorI.getColumnIndex("on_update");
                List listB = b(cursorI);
                int count = cursorI.getCount();
                int i19 = 0;
                while (i19 < count) {
                    cursorI.moveToPosition(i19);
                    if (cursorI.getInt(columnIndex7) != 0) {
                        i16 = columnIndex6;
                        i17 = columnIndex7;
                        list = listB;
                        i18 = count;
                    } else {
                        int i26 = cursorI.getInt(columnIndex6);
                        i16 = columnIndex6;
                        ArrayList arrayList = new ArrayList();
                        i17 = columnIndex7;
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = ((ArrayList) listB).iterator();
                        while (it.hasNext()) {
                            List list2 = listB;
                            e eVar = (e) it.next();
                            int i27 = count;
                            if (eVar.f236088d == i26) {
                                arrayList.add(eVar.f236090f);
                                arrayList2.add(eVar.f236091g);
                            }
                            listB = list2;
                            count = i27;
                        }
                        list = listB;
                        i18 = count;
                        hashSet.add(new d(cursorI.getString(columnIndex8), cursorI.getString(columnIndex9), cursorI.getString(columnIndex10), arrayList, arrayList2));
                    }
                    i19++;
                    columnIndex6 = i16;
                    columnIndex7 = i17;
                    listB = list;
                    count = i18;
                }
                cursorI.close();
                cursorI = cVar.i("PRAGMA index_list(`" + str + "`)");
                try {
                    int columnIndex11 = cursorI.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    int columnIndex12 = cursorI.getColumnIndex(oa.b.ORIGIN);
                    int columnIndex13 = cursorI.getColumnIndex("unique");
                    HashSet hashSet2 = null;
                    if (columnIndex11 == -1 || columnIndex12 == -1 || columnIndex13 == -1) {
                        break;
                    }
                    HashSet hashSet3 = new HashSet();
                    while (cursorI.moveToNext()) {
                        if ("c".equals(cursorI.getString(columnIndex12))) {
                            f fVarC = c(cVar, cursorI.getString(columnIndex11), cursorI.getInt(columnIndex13) == 1);
                            if (fVarC == null) {
                                break;
                            }
                            hashSet3.add(fVarC);
                        }
                    }
                    cursorI.close();
                    hashSet2 = hashSet3;
                    return new g(str, map, hashSet, hashSet2);
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public static List b(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex(d4.COL_ID);
        int columnIndex2 = cursor.getColumnIndex(TPReportKeys.Common.COMMON_SEQ);
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        int count = cursor.getCount();
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < count; i16++) {
            cursor.moveToPosition(i16);
            arrayList.add(new e(cursor.getInt(columnIndex), cursor.getInt(columnIndex2), cursor.getString(columnIndex3), cursor.getString(columnIndex4)));
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    public static f c(i5.b bVar, String str, boolean z16) {
        Cursor cursorI = ((j5.c) bVar).i("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorI.getColumnIndex("seqno");
            int columnIndex2 = cursorI.getColumnIndex("cid");
            int columnIndex3 = cursorI.getColumnIndex(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1) {
                TreeMap treeMap = new TreeMap();
                while (cursorI.moveToNext()) {
                    if (cursorI.getInt(columnIndex2) >= 0) {
                        treeMap.put(Integer.valueOf(cursorI.getInt(columnIndex)), cursorI.getString(columnIndex3));
                    }
                }
                ArrayList arrayList = new ArrayList(treeMap.size());
                arrayList.addAll(treeMap.values());
                return new f(str, z16, arrayList);
            }
            cursorI.close();
            return null;
        } finally {
            cursorI.close();
        }
    }

    public boolean equals(Object obj) {
        Set set;
        if (this == obj) {
            return true;
        }
        if (obj == null || g.class != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        String str = gVar.f236095a;
        String str2 = this.f236095a;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        Map map = gVar.f236096b;
        Map map2 = this.f236096b;
        if (map2 == null ? map != null : !map2.equals(map)) {
            return false;
        }
        Set set2 = gVar.f236097c;
        Set set3 = this.f236097c;
        if (set3 == null ? set2 != null : !set3.equals(set2)) {
            return false;
        }
        Set set4 = this.f236098d;
        if (set4 == null || (set = gVar.f236098d) == null) {
            return true;
        }
        return set4.equals(set);
    }

    public int hashCode() {
        String str = this.f236095a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Map map = this.f236096b;
        int iHashCode2 = (iHashCode + (map != null ? map.hashCode() : 0)) * 31;
        Set set = this.f236097c;
        return iHashCode2 + (set != null ? set.hashCode() : 0);
    }

    public String toString() {
        return "TableInfo{name='" + this.f236095a + "', columns=" + this.f236096b + ", foreignKeys=" + this.f236097c + ", indices=" + this.f236098d + '}';
    }
}
