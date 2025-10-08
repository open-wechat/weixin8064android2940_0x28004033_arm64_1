package ft2;

import android.database.Cursor;
import com.tencent.mm.plugin.gallery.model.GalleryItem$AlbumItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$VideoMediaItem;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import tq4.lf;

/* loaded from: classes10.dex */
public abstract class f implements m1 {

    /* renamed from: d */
    public int f233397d = 100;

    /* renamed from: e */
    public final String[] f233398e = {"camera", "screenshots", "download"};

    /* renamed from: f */
    public boolean f233399f = false;

    /* renamed from: g */
    public volatile boolean f233400g = false;

    public static void f(String str, String str2, int i16, GalleryItem$MediaItem galleryItem$MediaItem) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jG = g(str, jCurrentTimeMillis, i16 == 1, true);
        long jG2 = g(str2, jCurrentTimeMillis, i16 == 1, false);
        if (jG <= 0) {
            jG = jG2;
        }
        galleryItem$MediaItem.f130048i = jG;
        galleryItem$MediaItem.f130050n = jG2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:214:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0173  */
    /* JADX WARN: Type inference failed for: r23v3, types: [int] */
    /* JADX WARN: Type inference failed for: r23v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static long g(java.lang.String r35, long r36, boolean r38, boolean r39) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 390
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ft2.f.g(java.lang.String, long, boolean, boolean):long");
    }

    public GalleryItem$AlbumItem c(Cursor cursor, int i16, String str) {
        int i17;
        try {
            long jE1 = x8.E1(cursor.getString(cursor.getColumnIndexOrThrow("_id")));
            String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
            String string2 = cursor.getString(cursor.getColumnIndexOrThrow(str));
            String string3 = cursor.getString(cursor.getColumnIndexOrThrow("date_modified"));
            String string4 = cursor.getString(cursor.getColumnIndexOrThrow("datetaken"));
            if (x8.K0(string2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseMediaQuery", "null or nil album name, ignore this folder", null);
                return null;
            }
            if (!st2.a0.q()) {
                int i18 = cursor.getInt(3);
                if (i18 != 0 && !x8.K0(string)) {
                    i17 = i18;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BaseMediaQuery", "query album failed, " + i18 + ", " + string, null);
                return null;
            }
            i17 = 0;
            GalleryItem$MediaItem galleryItem$MediaItemB = GalleryItem$MediaItem.b(i16, jE1, x8.K0(string) ? null : string, null, cursor.getString(cursor.getColumnIndexOrThrow("mime_type")));
            f(string3, string4, i16, galleryItem$MediaItemB);
            GalleryItem$AlbumItem galleryItem$AlbumItem = new GalleryItem$AlbumItem(string2, i17);
            galleryItem$AlbumItem.f130033i = galleryItem$MediaItemB;
            galleryItem$AlbumItem.o(cursor.getString(cursor.getColumnIndexOrThrow("bucket_id")));
            galleryItem$AlbumItem.f130032h = 0;
            galleryItem$AlbumItem.f130036o = st2.a0.q();
            return galleryItem$AlbumItem;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BaseMediaQuery", th6, "#albumConvertFrom failed", new Object[0]);
            return null;
        }
    }

    public boolean d(l1 l1Var, LinkedList linkedList, long j16, boolean z16) {
        if (!this.f233399f) {
            if (z16) {
                this.f233397d = 200;
            } else {
                this.f233397d = 5000;
            }
        }
        if (l1Var == null || linkedList.size() % this.f233397d != 0) {
            return false;
        }
        l1Var.p5(linkedList, j16, z16);
        return true;
    }

    public final void e(LinkedList linkedList) {
        Iterator it = linkedList.iterator();
        GalleryItem$MediaItem galleryItem$MediaItem = null;
        int i16 = 0;
        while (it.hasNext()) {
            GalleryItem$AlbumItem galleryItem$AlbumItem = (GalleryItem$AlbumItem) it.next();
            if (!galleryItem$AlbumItem.f130036o) {
                i16 += galleryItem$AlbumItem.f130030f;
            }
            if (galleryItem$MediaItem == null) {
                galleryItem$MediaItem = galleryItem$AlbumItem.f130033i;
            }
        }
        GalleryItem$AlbumItem galleryItem$AlbumItem2 = new GalleryItem$AlbumItem("", i16);
        galleryItem$AlbumItem2.f130034m = true;
        if (galleryItem$MediaItem != null) {
            galleryItem$AlbumItem2.f130033i = galleryItem$MediaItem;
        } else {
            galleryItem$AlbumItem2.f130033i = new GalleryItem$ImageMediaItem();
        }
        linkedList.add(0, galleryItem$AlbumItem2);
    }

    public GalleryItem$MediaItem h(Cursor cursor, int i16) {
        if (cursor != null && !cursor.isAfterLast() && !cursor.isClosed()) {
            while (!cursor.isAfterLast()) {
                try {
                    if (cursor.getColumnIndexOrThrow("_id") >= 0) {
                        long jE1 = x8.E1(cursor.getString(cursor.getColumnIndexOrThrow("_id")));
                        String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
                        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("date_modified"));
                        String string3 = cursor.getString(cursor.getColumnIndexOrThrow("datetaken"));
                        GalleryItem$MediaItem galleryItem$MediaItemA = GalleryItem$MediaItem.a(i16, jE1);
                        galleryItem$MediaItemA.f130043d = string;
                        f(string2, string3, i16, galleryItem$MediaItemA);
                        int i17 = lf.f366620a;
                        if (!x8.K0(galleryItem$MediaItemA.f130043d) || !x8.K0(galleryItem$MediaItemA.f130046g)) {
                            String string4 = cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
                            if (x8.K0(string4)) {
                                string4 = "";
                            }
                            galleryItem$MediaItemA.f130051o = string4;
                            int columnIndexOrThrow = cursor.getColumnIndexOrThrow("latitude");
                            if (cursor.getType(columnIndexOrThrow) != 0) {
                                double d16 = cursor.getDouble(columnIndexOrThrow);
                                if (ru0.b.a(d16)) {
                                    galleryItem$MediaItemA.f130053q = d16;
                                }
                            }
                            int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow("longitude");
                            if (cursor.getType(columnIndexOrThrow2) != 0) {
                                double d17 = cursor.getDouble(columnIndexOrThrow2);
                                if (ru0.b.b(d17)) {
                                    galleryItem$MediaItemA.f130052p = d17;
                                }
                            }
                            boolean z16 = i16 == 2;
                            if (i() && z16 && (galleryItem$MediaItemA instanceof GalleryItem$VideoMediaItem)) {
                                String string5 = cursor.getString(cursor.getColumnIndexOrThrow("duration"));
                                ((GalleryItem$VideoMediaItem) galleryItem$MediaItemA).D = Integer.parseInt(x8.K0(string5) ? "-1" : string5);
                            }
                            return galleryItem$MediaItemA;
                        }
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BaseMediaQuery", "thumb file and original file both not exist", null);
                        cursor.moveToNext();
                    }
                } catch (Throwable th6) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.BaseMediaQuery", th6, "", new Object[0]);
                }
            }
            return null;
        }
        return null;
    }

    public abstract boolean i();
}
