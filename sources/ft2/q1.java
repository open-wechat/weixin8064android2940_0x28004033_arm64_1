package ft2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.os.Build;
import android.provider.MediaStore;
import com.google.android.gms.gcm.Task;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class q1 extends f {

    /* renamed from: h, reason: collision with root package name */
    public final ContentResolver f233499h = a3.f181960a.getContentResolver();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f8  */
    /* JADX WARN: Type inference failed for: r1v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v36 */
    @Override // ft2.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.LinkedList a(java.lang.String r21, int r22, ft2.l1 r23, long r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 508
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft2.q1.a(java.lang.String, int, ft2.l1, long):java.util.LinkedList");
    }

    @Override // ft2.m1
    public LinkedList b() {
        LinkedList linkedList = new LinkedList();
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Cursor cursorQuery = null;
        try {
            cursorQuery = this.f233499h.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, j(), st2.a0.q() ? null : "0==0) GROUP BY (bucket_display_name", null, st2.a0.q() ? "_id desc" : "max_time desc, _id desc");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageMediaQuery", "query image album list failed : [%s]", e16.getMessage());
        }
        if (cursorQuery != null) {
            try {
                try {
                    if (cursorQuery.moveToFirst()) {
                        do {
                            GalleryItem$AlbumItem galleryItem$AlbumItemC = c(cursorQuery, 1, "bucket_display_name");
                            if (galleryItem$AlbumItemC != null) {
                                if (!arrayList.contains(galleryItem$AlbumItemC.f130028d)) {
                                    map.put(galleryItem$AlbumItemC.f130031g, galleryItem$AlbumItemC);
                                    arrayList.add(galleryItem$AlbumItemC.f130028d);
                                } else if (map.containsKey(galleryItem$AlbumItemC.f130031g) && galleryItem$AlbumItemC.f130033i != null && ((GalleryItem$AlbumItem) map.get(galleryItem$AlbumItemC.f130031g)).f130033i != null && ((int) ((galleryItem$AlbumItemC.f130033i.f130048i - ((GalleryItem$AlbumItem) map.get(galleryItem$AlbumItemC.f130031g)).f130033i.f130048i) / 1000)) > 0) {
                                    map.put(galleryItem$AlbumItemC.f130031g, galleryItem$AlbumItemC);
                                }
                            }
                        } while (cursorQuery.moveToNext());
                    }
                } catch (Throwable th6) {
                    cursorQuery.close();
                    throw th6;
                }
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ImageMediaQuery", "query image album list failed : [%s]", e17.getMessage());
            }
            cursorQuery.close();
        }
        if (!map.isEmpty()) {
            linkedList.addAll(map.values());
            Collections.sort(linkedList);
        }
        e(linkedList);
        return linkedList;
    }

    @Override // ft2.f
    public boolean i() {
        return false;
    }

    public String[] j() {
        return st2.a0.q() ? new String[]{"_id", "_data", "bucket_display_name", "datetaken", "date_modified", "mime_type", "bucket_id"} : new String[]{"_id", "_data", "bucket_display_name", "count(*)", "datetaken", "date_modified", "mime_type", "max(date_modified) as max_time", "bucket_id"};
    }

    public String k(boolean z16) {
        return z16 ? "datetaken desc, bucket_display_name desc, _id desc" : "date_modified desc, bucket_display_name desc, _id desc";
    }

    public String[] l() {
        return new String[]{"_id", "_data", "datetaken", "date_modified", "mime_type", "latitude", "longitude"};
    }

    public String m(String str, boolean z16) {
        String str2;
        StringBuilder sb6 = new StringBuilder("bucket_display_name='");
        sb6.append(str);
        sb6.append("' AND ");
        if (z16) {
            str2 = "(date_modified>" + String.valueOf(Integer.MAX_VALUE) + " OR date_modified<=0 )";
        } else {
            str2 = "date_modified<=" + String.valueOf(Integer.MAX_VALUE) + " AND date_modified>0";
        }
        sb6.append(str2);
        return sb6.toString();
    }

    public String n(String[] strArr, boolean z16) {
        String str;
        int i16 = 0;
        if (z16) {
            String str2 = "(date_modified>" + String.valueOf(Integer.MAX_VALUE) + " OR date_modified<=0 ) AND (_size>" + String.valueOf(Task.EXTRAS_LIMIT_BYTES);
            int length = strArr.length;
            while (i16 < length) {
                str2 = str2 + " or lower(_data) like '%" + strArr[i16] + "%'";
                i16++;
            }
            str = str2 + ")";
        } else {
            String str3 = "date_modified<=" + String.valueOf(Integer.MAX_VALUE) + " AND date_modified>0 AND (_size>" + String.valueOf(Task.EXTRAS_LIMIT_BYTES);
            int length2 = strArr.length;
            while (i16 < length2) {
                str3 = str3 + " or lower(_data) like '%" + strArr[i16] + "%'";
                i16++;
            }
            str = str3 + ")";
        }
        if (Build.VERSION.SDK_INT < 30) {
            return str;
        }
        return str + " AND is_pending<>1";
    }
}
