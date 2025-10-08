package ft2;

import android.content.ContentResolver;
import android.database.Cursor;
import android.provider.MediaStore;
import com.tencent.mm.R;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class e extends f implements Comparator {

    /* renamed from: h, reason: collision with root package name */
    public final ContentResolver f233386h = a3.f181960a.getContentResolver();

    /* renamed from: i, reason: collision with root package name */
    public final q1 f233387i = new q1();

    /* renamed from: m, reason: collision with root package name */
    public final r2 f233388m = new r2();

    /* JADX WARN: Code restructure failed: missing block: B:124:0x02c8, code lost:
    
        r21 = r3;
        r8 = r4;
        r9 = r5;
        r1 = r17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02d6, code lost:
    
        if (r29 == null) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x02d8, code lost:
    
        r15.size();
        r29.p5(r15, r30, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x02e5, code lost:
    
        r1 = "[queryMediaItemsInAlbum] albumName:%s type:%s result size:%s ticket:%s cost:%s";
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0310, code lost:
    
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0312, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r4, "[queryMediaItemsInAlbum] albumName:%s type:%s result size:%s ticket:%s cost:%s", r27, java.lang.Integer.valueOf(r28), java.lang.Integer.valueOf(r15.size()), java.lang.Long.valueOf(r30), java.lang.Long.valueOf(java.lang.System.currentTimeMillis() - r19));
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x0315, code lost:
    
        if (r14 == null) goto L136;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0317, code lost:
    
        r14.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x031a, code lost:
    
        if (r8 == null) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x031c, code lost:
    
        r8.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x031f, code lost:
    
        if (r9 == null) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x0321, code lost:
    
        r9.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0324, code lost:
    
        if (r21 == null) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0326, code lost:
    
        r21.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0329, code lost:
    
        return r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x032a, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x032e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x032f, code lost:
    
        r4 = r18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x0344, code lost:
    
        r2 = r8;
        r22 = r9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02ad A[LOOP:0: B:58:0x01d9->B:120:0x02ad, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x03a8  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x03ad  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x018e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0222 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:233:0x02c8 A[EDGE_INSN: B:233:0x02c8->B:124:0x02c8 BREAK  A[LOOP:0: B:58:0x01d9->B:120:0x02ad], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0298 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ab A[Catch: all -> 0x0197, Exception -> 0x019f, TryCatch #10 {Exception -> 0x019f, blocks: (B:44:0x018e, B:51:0x01ab, B:53:0x01b0, B:55:0x01ba), top: B:214:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01b0 A[Catch: all -> 0x0197, Exception -> 0x019f, TryCatch #10 {Exception -> 0x019f, blocks: (B:44:0x018e, B:51:0x01ab, B:53:0x01b0, B:55:0x01ba), top: B:214:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01ba A[Catch: all -> 0x0197, Exception -> 0x019f, TRY_LEAVE, TryCatch #10 {Exception -> 0x019f, blocks: (B:44:0x018e, B:51:0x01ab, B:53:0x01b0, B:55:0x01ba), top: B:214:0x018e }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01fe A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x020b A[ADDED_TO_REGION] */
    /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [int] */
    /* JADX WARN: Type inference failed for: r1v17, types: [int] */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v22 */
    /* JADX WARN: Type inference failed for: r1v23, types: [com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem] */
    /* JADX WARN: Type inference failed for: r1v25, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v29, types: [ft2.f] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v34 */
    /* JADX WARN: Type inference failed for: r1v36, types: [int] */
    /* JADX WARN: Type inference failed for: r1v37 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v44 */
    /* JADX WARN: Type inference failed for: r1v45 */
    /* JADX WARN: Type inference failed for: r1v46 */
    /* JADX WARN: Type inference failed for: r1v47 */
    /* JADX WARN: Type inference failed for: r1v48 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v52 */
    /* JADX WARN: Type inference failed for: r1v53 */
    @Override // ft2.m1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.LinkedList a(java.lang.String r27, int r28, ft2.l1 r29, long r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 945
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft2.e.a(java.lang.String, int, ft2.l1, long):java.util.LinkedList");
    }

    @Override // ft2.m1
    public LinkedList b() {
        Cursor cursorQuery;
        Cursor cursorQuery2;
        GalleryItem$AlbumItem galleryItem$AlbumItem;
        int i16;
        Cursor cursorQuery3;
        GalleryItem$AlbumItem galleryItem$AlbumItem2;
        Cursor cursorQuery4;
        boolean zQ = st2.a0.q();
        int i17 = 2;
        r2 r2Var = this.f233388m;
        q1 q1Var = this.f233387i;
        if (!zQ) {
            HashMap map = new HashMap();
            LinkedList linkedList = new LinkedList();
            try {
                ContentResolver contentResolver = this.f233386h;
                r2Var.getClass();
                cursorQuery = contentResolver.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, r2Var.j(), st2.a0.q() ? null : "0==0) GROUP BY (bucket_display_name", null, st2.a0.q() ? "_id desc" : "max_time desc, _id desc");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AllMediaQuery", "query video album list failed : [%s]", e16.getMessage());
                cursorQuery = null;
            }
            if (cursorQuery2 == null) {
                galleryItem$AlbumItem = null;
            } else if (cursorQuery2.moveToFirst()) {
                GalleryItem$MediaItem galleryItem$MediaItem = null;
                int i18 = 0;
                while (true) {
                    r2Var.getClass();
                    GalleryItem$AlbumItem galleryItem$AlbumItemC = c(cursorQuery2, 2, "bucket_display_name");
                    if (galleryItem$AlbumItemC != null) {
                        if (!galleryItem$AlbumItemC.f130036o) {
                            i18 += galleryItem$AlbumItemC.f130030f;
                        }
                        map.put(galleryItem$AlbumItemC.f130031g, galleryItem$AlbumItemC);
                        if (galleryItem$MediaItem == null) {
                            galleryItem$MediaItem = galleryItem$AlbumItemC.f130033i;
                        }
                    }
                    i16 = i18;
                    if (!cursorQuery2.moveToNext()) {
                        break;
                    }
                    i18 = i16;
                }
                galleryItem$AlbumItem = new GalleryItem$AlbumItem(a3.f181960a.getString(R.string.fib), i16);
                galleryItem$AlbumItem.f130035n = true;
                galleryItem$AlbumItem.f130033i = galleryItem$MediaItem;
            } else {
                galleryItem$AlbumItem = null;
            }
            try {
                ContentResolver contentResolver2 = this.f233386h;
                q1Var.getClass();
                cursorQuery3 = contentResolver2.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, q1Var.j(), st2.a0.q() ? null : "0==0) GROUP BY (bucket_display_name", null, st2.a0.q() ? "_id desc" : "max_time desc, _id desc");
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AllMediaQuery", "query image album list failed : [%s]", e17.getMessage());
                cursorQuery3 = null;
            }
            if (cursorQuery2 != null) {
                if (cursorQuery2.moveToFirst()) {
                    do {
                        q1Var.getClass();
                        GalleryItem$AlbumItem galleryItem$AlbumItemC2 = c(cursorQuery2, 1, "bucket_display_name");
                        if (galleryItem$AlbumItemC2 != null) {
                            GalleryItem$AlbumItem galleryItem$AlbumItem3 = (GalleryItem$AlbumItem) map.get(galleryItem$AlbumItemC2.f130031g);
                            if (galleryItem$AlbumItem3 != null) {
                                galleryItem$AlbumItemC2.f130030f += galleryItem$AlbumItem3.f130030f;
                                map.remove(galleryItem$AlbumItemC2.f130031g);
                            }
                            linkedList.add(galleryItem$AlbumItemC2);
                        }
                    } while (cursorQuery2.moveToNext());
                }
            }
            if (!map.isEmpty()) {
                linkedList.addAll(map.values());
                Collections.sort(linkedList);
            }
            e(linkedList);
            if (galleryItem$AlbumItem != null) {
                linkedList.add(1, galleryItem$AlbumItem);
            }
            return linkedList;
        }
        LinkedList linkedList2 = new LinkedList();
        HashMap map2 = new HashMap();
        try {
            ContentResolver contentResolver3 = this.f233386h;
            r2Var.getClass();
            cursorQuery2 = contentResolver3.query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, r2Var.j(), st2.a0.q() ? null : "0==0) GROUP BY (bucket_display_name", null, st2.a0.q() ? "_id desc" : "max_time desc, _id desc");
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AllMediaQuery", "query video album list failed : [%s]", e18.getMessage());
            cursorQuery2 = null;
        }
        if (cursorQuery2 == null) {
            galleryItem$AlbumItem2 = null;
        } else {
            try {
                if (cursorQuery2.moveToFirst()) {
                    GalleryItem$MediaItem galleryItem$MediaItem2 = null;
                    while (true) {
                        r2Var.getClass();
                        GalleryItem$AlbumItem galleryItem$AlbumItemC3 = c(cursorQuery2, i17, "bucket_display_name");
                        if (galleryItem$AlbumItemC3 != null && map2.get(galleryItem$AlbumItemC3.f130031g) == null) {
                            map2.put(galleryItem$AlbumItemC3.f130031g, galleryItem$AlbumItemC3);
                            if (galleryItem$MediaItem2 == null) {
                                galleryItem$MediaItem2 = galleryItem$AlbumItemC3.f130033i;
                            }
                        }
                        if (galleryItem$AlbumItemC3 != null && map2.get(galleryItem$AlbumItemC3.f130031g) != null) {
                            ((GalleryItem$AlbumItem) map2.get(galleryItem$AlbumItemC3.f130031g)).f130032h++;
                            ((GalleryItem$AlbumItem) map2.get(galleryItem$AlbumItemC3.f130031g)).f130030f++;
                        }
                        if (!cursorQuery2.moveToNext()) {
                            break;
                        }
                        i17 = 2;
                    }
                    Iterator it = map2.values().iterator();
                    int i19 = 0;
                    while (it.hasNext()) {
                        i19 += ((GalleryItem$AlbumItem) it.next()).f130032h;
                    }
                    galleryItem$AlbumItem2 = new GalleryItem$AlbumItem(a3.f181960a.getString(R.string.fib), i19);
                    galleryItem$AlbumItem2.f130035n = true;
                    galleryItem$AlbumItem2.f130033i = galleryItem$MediaItem2;
                } else {
                    galleryItem$AlbumItem2 = null;
                }
            } finally {
            }
        }
        try {
            ContentResolver contentResolver4 = this.f233386h;
            q1Var.getClass();
            cursorQuery4 = contentResolver4.query(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, q1Var.j(), st2.a0.q() ? null : "0==0) GROUP BY (bucket_display_name", null, st2.a0.q() ? "_id desc" : "max_time desc, _id desc");
        } catch (Exception e19) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AllMediaQuery", "query image album list failed : [%s]", e19.getMessage());
            cursorQuery4 = null;
        }
        if (cursorQuery2 != null) {
            try {
                if (cursorQuery2.moveToFirst()) {
                    do {
                        q1Var.getClass();
                        GalleryItem$AlbumItem galleryItem$AlbumItemC4 = c(cursorQuery2, 1, "bucket_display_name");
                        if (galleryItem$AlbumItemC4 != null) {
                            GalleryItem$AlbumItem galleryItem$AlbumItem4 = (GalleryItem$AlbumItem) map2.get(galleryItem$AlbumItemC4.f130031g);
                            if (galleryItem$AlbumItem4 == null) {
                                map2.put(galleryItem$AlbumItemC4.f130031g, galleryItem$AlbumItemC4);
                            } else {
                                if (((int) ((galleryItem$AlbumItemC4.f130033i.f130048i - galleryItem$AlbumItem4.f130033i.f130048i) / 1000)) > 0) {
                                    map2.put(galleryItem$AlbumItemC4.f130031g, galleryItem$AlbumItemC4);
                                }
                                galleryItem$AlbumItemC4 = galleryItem$AlbumItem4;
                            }
                            galleryItem$AlbumItemC4.f130030f++;
                        }
                    } while (cursorQuery2.moveToNext());
                }
            } finally {
            }
        }
        if (!map2.isEmpty()) {
            linkedList2.addAll(map2.values());
            Collections.sort(linkedList2);
        }
        e(linkedList2);
        if (galleryItem$AlbumItem2 != null) {
            linkedList2.add(1, galleryItem$AlbumItem2);
        }
        return linkedList2;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        return Long.compare(((GalleryItem$MediaItem) obj).f130048i, ((GalleryItem$MediaItem) obj2).f130048i);
    }

    @Override // ft2.f
    public boolean i() {
        r2 r2Var = this.f233388m;
        if (r2Var == null) {
            return false;
        }
        return r2Var.f233512i;
    }
}
