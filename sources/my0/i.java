package my0;

import com.tencent.stubs.logger.Log;
import iy0.j;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipFile;

/* loaded from: classes11.dex */
public abstract class i {
    static {
        new HashMap();
        new ArrayList();
        new HashMap();
        new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x02a0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x031c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x035a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:214:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0278 A[Catch: all -> 0x0255, Exception -> 0x0257, TRY_ENTER, TRY_LEAVE, TryCatch #28 {Exception -> 0x0257, all -> 0x0255, blocks: (B:88:0x0278, B:78:0x0251), top: B:202:0x0251 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(java.lang.String r28, java.util.ArrayList r29, java.util.List r30, java.util.List r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 880
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: my0.i.a(java.lang.String, java.util.ArrayList, java.util.List, java.util.List):void");
    }

    public static Map b(String str) {
        HashMap map;
        ArrayList arrayList;
        HashMap map2 = new HashMap();
        try {
            new ArrayList();
            System.currentTimeMillis();
            iy0.h hVar = new iy0.h(new File(str));
            try {
                List listA = ny0.c.a(hVar);
                hVar.close();
                arrayList = (ArrayList) listA;
                map = new HashMap(arrayList.size());
            } finally {
            }
        } catch (Exception unused) {
        }
        try {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jy0.a aVar = (jy0.a) it.next();
                String str2 = aVar.f284628e;
                long j16 = aVar.f284631h;
                long j17 = aVar.f284626c;
                boolean z16 = false;
                if (aVar.f284624a == 8 && j17 != aVar.f284627d) {
                    z16 = true;
                }
                map.put(str2, new j(j16, j17, null, z16));
            }
            arrayList.clear();
            return map;
        } catch (Exception unused2) {
            map2 = map;
            return map2;
        }
    }

    public static boolean c(String str) {
        boolean z16;
        try {
            new ZipFile(new File(str));
            z16 = true;
        } catch (Exception unused) {
            z16 = false;
        }
        Log.i("HdiffApk-ZipUtils", "isApkZipCanBeUsed = " + z16 + ", zipPath = " + str);
        return z16;
    }

    public static void d(String str, Throwable th6) {
        Log.i("HdiffApk-ZipUtils", str + ", e = " + th6);
        Log.printStack(4, "HdiffApk-ZipUtils", th6);
    }

    public static void e(String str) throws IOException {
        try {
            new File(str.substring(0, str.lastIndexOf(File.separator))).mkdirs();
            File file = new File(str);
            file.delete();
            file.createNewFile();
        } catch (Exception e16) {
            d("rebuildFile", e16);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02c6 A[Catch: Exception -> 0x02d0, LOOP:5: B:141:0x02c0->B:143:0x02c6, LOOP_END, TRY_LEAVE, TryCatch #25 {Exception -> 0x02d0, blocks: (B:140:0x02bc, B:141:0x02c0, B:143:0x02c6, B:99:0x023f, B:100:0x0243, B:102:0x0249), top: B:205:0x0066 }] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0309 A[Catch: Exception -> 0x0313, LOOP:7: B:160:0x0303->B:162:0x0309, LOOP_END, TRY_LEAVE, TryCatch #35 {Exception -> 0x0313, blocks: (B:159:0x02ff, B:160:0x0303, B:162:0x0309), top: B:216:0x02ff }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void f(java.lang.String r27, java.util.ArrayList r28, java.lang.String r29, java.util.List r30, java.util.List r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: my0.i.f(java.lang.String, java.util.ArrayList, java.lang.String, java.util.List, java.util.List):void");
    }
}
