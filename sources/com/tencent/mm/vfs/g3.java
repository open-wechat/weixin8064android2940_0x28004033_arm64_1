package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import com.tencent.wcdb.Cursor;

/* loaded from: classes10.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CancellationSignal f199635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h3 f199636e;

    public g3(h3 h3Var, CancellationSignal cancellationSignal) {
        this.f199636e = h3Var;
        this.f199635d = cancellationSignal;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        Cursor cursor;
        long j17;
        long j18;
        long j19;
        long j26;
        int i16;
        long j27;
        long j28;
        long j29;
        x1 x1VarN;
        long j36;
        x1 x1VarN2;
        x1 x1VarN3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Cursor cursorRawQuery = rg0.j1.u().f345459f.r().rawQuery("SELECT bigImgPath,thumbImgPath FROM ImgInfo2", null);
        long j37 = 0;
        long j38 = 0;
        long j39 = 0;
        long j46 = 0;
        long j47 = 0;
        long j48 = 0;
        long j49 = 0;
        long j56 = 0;
        while (true) {
            j16 = jCurrentTimeMillis;
            if (!cursorRawQuery.moveToNext()) {
                cursor = cursorRawQuery;
                j17 = j48;
                j18 = j49;
                j19 = j47;
                j26 = j56;
                i16 = 0;
                break;
            }
            String string = cursorRawQuery.getString(0);
            String string2 = cursorRawQuery.getString(1);
            if (this.f199635d.isCanceled()) {
                cursor = cursorRawQuery;
                j17 = j48;
                j18 = j49;
                i16 = 1;
                j19 = j47;
                j26 = j56;
                break;
            }
            Cursor cursor2 = cursorRawQuery;
            String strC = ImageGCFileSystem.c(string, "", "", false);
            String strC2 = ImageGCFileSystem.c(string2, "", "", false);
            String str = strC2 + "hd";
            boolean zK = w6.k(strC);
            boolean zK2 = w6.k(str);
            boolean zK3 = w6.k(strC2);
            if (zK) {
                if (zK2 && (x1VarN3 = w6.n(str)) != null) {
                    j38++;
                    long j57 = x1VarN3.f199920d;
                    j39 += j57;
                    j46++;
                    j47 += j57;
                }
                if (!zK3 || (x1VarN2 = w6.n(strC2)) == null) {
                    j36 = j47;
                } else {
                    j38++;
                    long j58 = x1VarN2.f199920d;
                    j39 += j58;
                    j37++;
                    j36 = j47;
                    j48 += j58;
                }
                j28 = j36;
            } else {
                long j59 = j47;
                long j66 = j48;
                if (zK2 && zK3) {
                    j27 = j59;
                    x1 x1VarN4 = w6.n(strC2);
                    if (x1VarN4 != null) {
                        j38++;
                        long j67 = x1VarN4.f199920d;
                        j39 += j67;
                        j37++;
                        long j68 = j67 + j66;
                        j28 = j27;
                        j48 = j68;
                    }
                } else {
                    j27 = j59;
                }
                j28 = j27;
                j48 = j66;
            }
            if (zK2 && zK3 && (x1VarN = w6.n(strC2)) != null) {
                j49++;
                j29 = j28;
                j56 += x1VarN.f199920d;
                this.f199636e.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", "delete unused thumb : " + strC2, "ret = false");
            } else {
                j29 = j28;
                j49 = j49;
                j56 = j56;
            }
            jCurrentTimeMillis = j16;
            cursorRawQuery = cursor2;
            j47 = j29;
        }
        long j69 = j17;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - j16;
        cursor.close();
        com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", "thumbRedundantFileCount = " + j18 + ", thumbRedundantFileDiskSpace = " + j26, null);
        com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", "totalCount = " + j38 + ", totalSize = " + j39, null);
        StringBuilder sb6 = new StringBuilder("hdThCount = ");
        sb6.append(j46);
        sb6.append(", hdThSize = ");
        long j76 = j19;
        sb6.append(j76);
        long j77 = j38;
        com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", sb6.toString(), null);
        long j78 = j26;
        com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", "thCount = " + j37 + ", thSize = " + j69, null);
        StringBuilder sb7 = new StringBuilder("deletedCount = ");
        sb7.append(0L);
        long j79 = j18;
        sb7.append(", deletedSize = ");
        sb7.append(0L);
        com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", sb7.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("VFS.ImageGCFileSystem", "thumb scan duration = " + jCurrentTimeMillis2, null);
        long j86 = com.tencent.mm.sdk.platformtools.r4.G().getLong("extreme_storage_wechat_total", -1L);
        ql3.f.INSTANCE.c(22046, "image2-thumb", 0L, 0L, 0, 0, Long.valueOf(j46), Long.valueOf(j76), Long.valueOf(j37), Long.valueOf(j69), Long.valueOf(j79), Long.valueOf(j78), 0, 0, Long.valueOf(j77), Long.valueOf(j39), Integer.valueOf(i16), Integer.valueOf(j86 != -1 ? (int) ((j39 / j86) * 100.0f) : -1), Long.valueOf(jCurrentTimeMillis2));
    }
}
