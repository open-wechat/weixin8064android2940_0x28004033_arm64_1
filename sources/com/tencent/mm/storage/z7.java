package com.tencent.mm.storage;

import android.content.ContentValues;
import android.database.Cursor;
import android.os.SystemClock;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;

/* loaded from: classes7.dex */
public class z7 extends ht4.y0 implements v40.x {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f184825e = {"CREATE TABLE IF NOT EXISTS  MediaDuplication  (md5 text , size int , path text , createtime long, remuxing text, duration int, status int);", "DROP INDEX IF EXISTS MediaDuplicationMD5Index ", "CREATE INDEX IF NOT EXISTS MD5Index ON MediaDuplication ( md5 )"};

    /* renamed from: d, reason: collision with root package name */
    public final ht4.i0 f184826d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00e4 A[Catch: Exception -> 0x00fa, all -> 0x0134, TRY_LEAVE, TryCatch #2 {all -> 0x0134, blocks: (B:41:0x00de, B:43:0x00e4, B:46:0x00ea, B:61:0x0101), top: B:78:0x00cd }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public z7(xu4.a0 r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.z7.<init>(xu4.a0):void");
    }

    @Override // ht4.y0
    public boolean f() {
        return false;
    }

    public String g(String str, int i16) {
        int iL;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || i16 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaCheckDuplicationStorage", "check  md5:%s size:%d", str, Integer.valueOf(i16));
            return "";
        }
        String str2 = "select path from MediaDuplication where md5 = '" + str + "' and  size = " + i16 + " and status != 100";
        ht4.i0 i0Var = this.f184826d;
        Cursor cursorA = ((xu4.a0) i0Var).a(str2, null, 2);
        if (cursorA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaCheckDuplicationStorage", "check query return null sql:%s", str2);
            return null;
        }
        String string = cursorA.moveToNext() ? cursorA.getString(0) : "";
        cursorA.close();
        if (com.tencent.mm.sdk.platformtools.x8.K0(string) || (iL = (int) com.tencent.mm.vfs.w6.l(string)) > 0) {
            return string;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaCheckDuplicationStorage", "check file size is zero, delete db record now. path[%s], fileSize[%d], size[%d]", string, Integer.valueOf(iL), Integer.valueOf(i16));
        ((xu4.a0) i0Var).delete("MediaDuplication", "md5=? AND size=? AND status!=?", new String[]{str, i16 + "", "100"});
        return "";
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0092: MOVE (r10 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:21:0x0092 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0099 A[PHI: r14
  0x0099: PHI (r14v4 android.database.Cursor) = (r14v2 android.database.Cursor), (r14v6 android.database.Cursor) binds: [B:33:0x00be, B:24:0x0097] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c9 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0127  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean h(java.lang.String r17, com.tencent.mm.pointers.PString r18, com.tencent.mm.pointers.PInt r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.z7.h(java.lang.String, com.tencent.mm.pointers.PString, com.tencent.mm.pointers.PInt):boolean");
    }

    public boolean i(String str, int i16, String str2) throws Throwable {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaCheckDuplicationStorage", "insert path is null", null);
            return false;
        }
        long jL = i16;
        if (i16 <= 0) {
            jL = (int) com.tencent.mm.vfs.w6.l(str2);
            if (jL <= 0) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaCheckDuplicationStorage", "insert path insize:%d size:%d  path:%s", Integer.valueOf(i16), Long.valueOf(jL), str2);
                return false;
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = com.tencent.mm.vfs.w6.q(str2);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MediaCheckDuplicationStorage", "insert path read md5 failed  path:%s", str2);
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("md5", str);
        contentValues.put("size", Long.valueOf(jL));
        contentValues.put(ConstantsKinda.INTENT_LITEAPP_PATH, str2);
        contentValues.put("createtime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("status", (Integer) 101);
        long jY = ((xu4.a0) this.f184826d).y("MediaDuplication", "", contentValues, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaCheckDuplicationStorage", "insert Ret:%d size:%d md5:%s path:%s", Long.valueOf(jY), Long.valueOf(jL), str, str2);
        return jY > 0;
    }

    public boolean j(String str, String str2, int i16) throws Throwable {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaCheckDuplicationStorage", "insert video remuxing info, but path is null. [%s, %s] ", str, str2);
            return false;
        }
        String strF = v55.p.f378948i.f(str2, false);
        int iL = (int) com.tencent.mm.vfs.w6.l(str);
        int iL2 = (int) com.tencent.mm.vfs.w6.l(strF);
        if (iL <= 0 || iL2 <= 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaCheckDuplicationStorage", "insert video remuxing info, but file size is zero.[%d, %d]", Integer.valueOf(iL), Integer.valueOf(iL2));
            return false;
        }
        String strQ = com.tencent.mm.vfs.w6.q(str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strQ)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MediaCheckDuplicationStorage", "import file is not null, but md5 is null, path " + str + " size : " + iL, null);
            return false;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        ContentValues contentValues = new ContentValues();
        contentValues.put("md5", strQ);
        contentValues.put("size", Integer.valueOf(iL));
        contentValues.put("createtime", Long.valueOf(System.currentTimeMillis()));
        contentValues.put("remuxing", str2);
        contentValues.put("duration", Integer.valueOf(i16));
        contentValues.put("status", (Integer) 100);
        long jY = ((xu4.a0) this.f184826d).y("MediaDuplication", "", contentValues, false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MediaCheckDuplicationStorage", "insert video remuxing ret[%d], size[%d], md5[%s], remuxingPath[%s], importPath[%s], duration[%d], cost time[%d]", Long.valueOf(jY), Integer.valueOf(iL), strQ, strF, str, Integer.valueOf(i16), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return jY > 0;
    }
}
