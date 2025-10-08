package ft2;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.RemoteException;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.PrivateAlbumItem;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n2 {

    /* renamed from: e, reason: collision with root package name */
    public static final Uri f233458e = Uri.parse("content://com.open.gallery.smart.provider");

    /* renamed from: b, reason: collision with root package name */
    public boolean f233460b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f233461c;

    /* renamed from: d, reason: collision with root package name */
    public final List f233462d = new ArrayList();

    /* renamed from: a, reason: collision with root package name */
    public final ContentResolver f233459a = a3.f181960a.getContentResolver();

    public n2(d2 d2Var) {
    }

    public final LinkedList a(ArrayList arrayList) {
        LinkedList linkedList = new LinkedList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            linkedList.add(new PrivateAlbumItem((e2) it.next()));
        }
        return linkedList;
    }

    public final String[] b() {
        return new String[]{"categoryID", "categoryName", "albumID", "albumName", "albumCapacity", "coverID", "coverData", "albumTag"};
    }

    public final g2 c(List list) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e2 e2Var = (e2) it.next();
            h2 h2Var = e2Var.f233390b;
            List list2 = (List) map.get(h2Var);
            if (list2 == null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(e2Var);
                map.put(h2Var, arrayList2);
                arrayList.add(h2Var);
            } else {
                list2.add(e2Var);
            }
        }
        return new g2(arrayList, map);
    }

    public final List d(List list, String str) {
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Iterator it = list.iterator();
        e2 e2Var = null;
        while (it.hasNext()) {
            e2 e2Var2 = (e2) it.next();
            f2 f2Var = e2Var2.f233396h;
            if (f2Var == null || !f2Var.f233402a) {
                h2 h2Var = e2Var2.f233390b;
                List list2 = (List) map.get(h2Var);
                if (list2 == null) {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(e2Var2);
                    map.put(h2Var, arrayList2);
                } else {
                    list2.add(e2Var2);
                }
            } else {
                e2Var = e2Var2;
            }
        }
        for (h2 h2Var2 : map.keySet()) {
            arrayList.add(h2Var2);
            arrayList.addAll((Collection) map.get(h2Var2));
        }
        if (e2Var != null) {
            arrayList.add(new h2("OCR", a3.f181960a.getResources().getString(R.string.j5j)));
            e2Var.f233392d = a3.f181960a.getResources().getString(R.string.j5i, str);
            arrayList.add(e2Var);
        }
        return arrayList;
    }

    public final f2 e(String str, String str2) {
        if (x8.K0(str)) {
            return null;
        }
        f2 f2Var = new f2();
        try {
            JSONObject jSONObject = new JSONObject(str);
            f2Var.f233402a = jSONObject.optBoolean("ocr", false);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("cropArea");
            if (jSONObjectOptJSONObject != null) {
                int iOptInt = jSONObjectOptJSONObject.optInt("cropType", 0);
                double dOptDouble = jSONObjectOptJSONObject.optDouble("left", -1.0d);
                double dOptDouble2 = jSONObjectOptJSONObject.optDouble("top", -1.0d);
                double dOptDouble3 = jSONObjectOptJSONObject.optDouble("right", -1.0d);
                double dOptDouble4 = jSONObjectOptJSONObject.optDouble("bottom", -1.0d);
                i2 i2Var = new i2();
                i2Var.f233434a = iOptInt;
                i2Var.f233435b = dOptDouble;
                i2Var.f233436c = dOptDouble2;
                i2Var.f233437d = dOptDouble3;
                i2Var.f233438e = dOptDouble4;
                i2Var.f233439f = str2;
                f2Var.f233403b = i2Var;
            }
            boolean z16 = true;
            if (3 != jSONObject.optInt("coverType", 1)) {
                z16 = false;
            }
            f2Var.f233404c = z16;
            f2Var.f233405d = jSONObject.optBoolean("favorite", false);
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SmartGalleryQueryUtil", "parse album json error, msg: %s.", e16.getMessage(), e16);
        }
        return f2Var;
    }

    public LinkedList f() throws RemoteException {
        Cursor cursorQuery;
        int i16;
        ArrayList arrayList = new ArrayList();
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = a3.f181960a;
        ((g70.f) jVar).getClass();
        if (!pp4.u.d(context, "android.permission.READ_EXTERNAL_STORAGE", true)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "queryAlbum without READ_EXTERNAL_STORAGE.", null);
            return a(arrayList);
        }
        h70.j jVar2 = (h70.j) bv4.n0.c(h70.j.class);
        Context context2 = a3.f181960a;
        ((g70.f) jVar2).getClass();
        if (yn.e.b(context2)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "queryAlbum without FULL_MEDIA_PERMISSION.", null);
            return a(arrayList);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryQueryUtil", "queryPrivateAlbums has permiss.", null);
        try {
            Uri uriBuild = f233458e.buildUpon().appendEncodedPath("private").build();
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.f233459a.acquireUnstableContentProviderClient(uriBuild);
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, b(), null, null, null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.SmartGalleryQueryUtil", "queryPrivateAlbums, contentProviderClient null.", null);
                cursorQuery = null;
            }
            if (cursorQuery != null) {
                int columnIndex = cursorQuery.getColumnIndex("categoryID");
                int columnIndex2 = cursorQuery.getColumnIndex("categoryName");
                int columnIndex3 = cursorQuery.getColumnIndex("albumID");
                int columnIndex4 = cursorQuery.getColumnIndex("albumName");
                int columnIndex5 = cursorQuery.getColumnIndex("albumCapacity");
                int columnIndex6 = cursorQuery.getColumnIndex("coverID");
                int columnIndex7 = cursorQuery.getColumnIndex("coverData");
                int columnIndex8 = cursorQuery.getColumnIndex("albumTag");
                while (cursorQuery.moveToNext()) {
                    e2 e2Var = new e2();
                    if (columnIndex == -1 || columnIndex2 == -1) {
                        i16 = columnIndex;
                    } else {
                        i16 = columnIndex;
                        e2Var.f233390b = new h2(cursorQuery.getString(columnIndex), cursorQuery.getString(columnIndex2));
                    }
                    e2Var.f233391c = cursorQuery.getString(columnIndex3);
                    e2Var.f233392d = cursorQuery.getString(columnIndex4);
                    e2Var.f233393e = x8.D1(cursorQuery.getString(columnIndex5), 0);
                    int i17 = columnIndex2;
                    e2Var.f233394f = x8.E1(cursorQuery.getString(columnIndex6));
                    e2Var.f233395g = cursorQuery.getString(columnIndex7);
                    if (columnIndex8 != -1) {
                        String string = cursorQuery.getString(columnIndex8);
                        if (!x8.K0(string)) {
                            e2Var.f233396h = e(string, e2Var.f233391c);
                        }
                    }
                    arrayList.add(e2Var);
                    columnIndex2 = i17;
                    columnIndex = i16;
                }
                cursorQuery.close();
            }
            if (contentProviderClientAcquireUnstableContentProviderClient != null) {
                contentProviderClientAcquireUnstableContentProviderClient.close();
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.SmartGalleryQueryUtil", e16, null, new Object[0]);
        }
        return a(arrayList);
    }
}
