package vl1;

import android.text.TextUtils;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.wcdb.Cursor;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteDirectCursor;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.FutureTask;
import ph5.e1;
import ph5.p0;
import rd5.t0;

/* loaded from: classes10.dex */
public final class x {

    /* renamed from: a */
    public static final x f384279a = new x();

    /* renamed from: b */
    public static final oh5.g f384280b;

    /* renamed from: c */
    public static final oh5.g f384281c;

    /* renamed from: d */
    public static final oh5.g f384282d;

    /* renamed from: e */
    public static e f384283e;

    /* renamed from: f */
    public static final HashSet f384284f;

    /* renamed from: g */
    public static boolean f384285g;

    /* renamed from: h */
    public static boolean f384286h;

    /* renamed from: i */
    public static boolean f384287i;

    /* renamed from: j */
    public static volatile boolean f384288j;

    /* renamed from: k */
    public static volatile long f384289k;

    /* renamed from: l */
    public static boolean f384290l;

    static {
        oh5.i iVar = oh5.i.f319903d;
        f384280b = oh5.h.b(iVar, h.f384237d);
        f384281c = oh5.h.b(iVar, j.f384243d);
        f384282d = oh5.h.a(w.f384278d);
        f384284f = new HashSet();
        f384288j = true;
        j0.f384244a.size();
    }

    public static final Set a(x xVar) {
        xVar.getClass();
        return (Set) f384280b.getValue();
    }

    public static final lf3.g b(x xVar) {
        xVar.getClass();
        return (lf3.g) f384281c.getValue();
    }

    public static final boolean d(x xVar, String str) {
        xVar.getClass();
        return wk5.n0.A(str, "image2/", false, 2, null) || wk5.n0.A(str, "video/", false, 2, null) || wk5.n0.A(str, "record/", false, 2, null) || wk5.n0.A(str, "attachment/", false, 2, null);
    }

    public static final void e(x xVar, CancellationSignal cancellationSignal) throws ExecutionException, IllegalAccessException, InterruptedException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        oh5.l lVar;
        xVar.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jH2 = (xVar.l().H2(6, 0L) + 259200000) - jCurrentTimeMillis;
        if (vs4.c.a()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && jH2 > 0) {
            m2.j("MicroMsg.CalcWxNewService", "Skip refresh invalid files because interval not match. (" + (jH2 / CodecError.DEQUEUEOUTPUTBUFFER_ILLEGAL) + " min remaining)", null);
            return;
        }
        ArrayBlockingQueue arrayBlockingQueue = new ArrayBlockingQueue(100);
        de5.c cVarA = ((t0) t0.f344539d).a(new l(xVar.l().K1(), arrayBlockingQueue));
        xl1.i iVarL = xVar.l();
        String[] strArr = {ConstantsKinda.INTENT_LITEAPP_PATH, "msgId", "msgSubType"};
        SQLiteDatabase sQLiteDatabaseR = iVarL.f424677d.r();
        String strJoin = TextUtils.join(",", strArr);
        Cursor cursorRawQueryWithFactory = sQLiteDatabaseR.rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT " + strJoin + " FROM WxFileIndex3", null, "WxFileIndex3", cancellationSignal);
        while (cursorRawQueryWithFactory.moveToNext()) {
            try {
                try {
                    try {
                        if (xl1.h.F0(xl1.h.M, cursorRawQueryWithFactory.getInt(2))) {
                            arrayBlockingQueue.put(new oh5.l(cursorRawQueryWithFactory.getString(0), Long.valueOf(cursorRawQueryWithFactory.getLong(1))));
                        }
                    } catch (Throwable th6) {
                        arrayBlockingQueue.put(new oh5.l(null, 0L));
                        throw th6;
                    }
                } catch (Throwable th7) {
                    try {
                        throw th7;
                    } catch (Throwable th8) {
                        ai5.b.a(cursorRawQueryWithFactory, th7);
                        throw th8;
                    }
                }
            } catch (OperationCanceledException unused) {
                m2.s("MicroMsg.CalcWxNewService", "refreshInvalidFiles canceled", null);
                lVar = new oh5.l(null, 0L);
            }
        }
        lVar = new oh5.l(null, 0L);
        arrayBlockingQueue.put(lVar);
        ai5.b.a(cursorRawQueryWithFactory, null);
        cVarA.get();
        xVar.l().C3(6, Long.valueOf(jCurrentTimeMillis));
    }

    public static final void f(x xVar, CancellationSignal cancellationSignal) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        xVar.getClass();
        m2.j("MicroMsg.CalcWxNewService", "Begin refresh UUIDs", null);
        Cursor cursorRawQueryWithFactory = xVar.l().f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT group_concat(rowid), group_concat(path, '|'), group_concat(CASE WHEN linkUUID IS NULL THEN '0' ELSE '1' END), count(path) AS cnt, size FROM WxFileIndex3 GROUP BY size HAVING cnt > 1 AND cnt > count(linkUUID)", null, "WxFileIndex3", cancellationSignal);
        while (cursorRawQueryWithFactory.moveToNext()) {
            try {
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
                String string = cursorRawQueryWithFactory.getString(0);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                List listV = vk5.d0.v(vk5.d0.n(wk5.n0.c0(string, new char[]{','}, false, 0, 6, null), o.f384262d));
                String string2 = cursorRawQueryWithFactory.getString(1);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                List listA0 = wk5.n0.a0(string2, new char[]{'|'}, false, 0, 6, null);
                String string3 = cursorRawQueryWithFactory.getString(2);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                List listV2 = vk5.d0.v(vk5.d0.n(wk5.n0.c0(string3, new char[]{','}, false, 0, 6, null), n.f384261d));
                if (listV.size() != listA0.size() || listV.size() != listV2.size()) {
                    m2.e("MicroMsg.CalcWxNewService", "List size not matched: " + listV.size() + " <-> " + listA0.size(), null);
                }
                int size = listA0.size();
                for (int i16 = 0; i16 < size; i16++) {
                    if (!((Boolean) listV2.get(i16)).booleanValue()) {
                        if (cancellationSignal != null) {
                            cancellationSignal.throwIfCanceled();
                        }
                        x1 x1VarN = w6.n(xl1.h.D0((String) listA0.get(i16)));
                        k5 k5Var = x1VarN instanceof k5 ? (k5) x1VarN : null;
                        if (k5Var != null) {
                            ((t0) t0.f344539d).b(new m(listA0, i16, ((Number) listV.get(i16)).longValue(), UUID.fromString(k5Var.f199715h), k5Var), "WxIdxRefreshUUID");
                        }
                    }
                }
            } finally {
            }
        }
        ai5.b.a(cursorRawQueryWithFactory, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x031e  */
    /* JADX WARN: Type inference failed for: r0v26, types: [com.tencent.mm.sdk.platformtools.r4] */
    /* JADX WARN: Type inference failed for: r0v29, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void g(vl1.x r34, com.tencent.wcdb.support.CancellationSignal r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 882
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.x.g(vl1.x, com.tencent.wcdb.support.CancellationSignal):void");
    }

    public static final void q(int i16, long j16, Long... size) {
        kotlin.jvm.internal.o.g(size, "size");
        m2.j("MicroMsg.CalcWxNewService", ">> SCENE " + i16 + ": (" + j16 + ") " + ph5.z.Y(size, ", ", null, null, 0, null, null, 62, null), null);
        ql3.f fVar = ql3.f.INSTANCE;
        kotlin.jvm.internal.l0 l0Var = new kotlin.jvm.internal.l0(3);
        l0Var.a(Integer.valueOf(i16));
        l0Var.a(Long.valueOf(j16));
        l0Var.b(size);
        fVar.c(25464, l0Var.d(new Object[l0Var.c()]));
    }

    public final Object[] i(List list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            String strI = (String) it.next();
            if (!wk5.n0.A(strI, "Download/", false, 2, null) || (strI = w6.i(xl1.h.D0(strI), true)) != null) {
                m2.j("MicroMsg.CalcWxNewService", "findDup fullPath = ".concat(strI), null);
                if (!linkedHashSet.add(strI)) {
                    i16 = arrayList.contains(strI) ? i16 + 1 : i16 + 2;
                    arrayList.add(strI);
                }
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = arrayList;
        objArr[1] = Boolean.valueOf(list.size() - i16 >= 2);
        return objArr;
    }

    public final void j(i8 i8Var) {
        if (i8Var == null || i8Var.getMsgId() == 0) {
            return;
        }
        Map map = a0.f384209a;
        wl1.c cVar = (wl1.c) map.get(Integer.valueOf(i8Var.getType()));
        if (cVar == null) {
            cVar = (wl1.c) map.get(Integer.valueOf(com.tencent.mm.pluginsdk.model.app.t0.c(i8Var.getType())));
        }
        List listB = cVar != null ? cVar.b(i8Var) : null;
        if (listB == null) {
            listB = p0.f327427d;
        }
        xl1.i iVarL = l();
        long msgId = i8Var.getMsgId();
        SQLiteDatabase sQLiteDatabaseR = iVarL.f424677d.r();
        sQLiteDatabaseR.beginTransaction();
        try {
            sQLiteDatabaseR.execSQL("DELETE FROM WxFileIndex3 WHERE msgId = ?", new Object[]{Long.valueOf(msgId)}, null);
            Iterator it = listB.iterator();
            while (it.hasNext()) {
                sQLiteDatabaseR.insert("WxFileIndex3", "msgId", ((xl1.h) it.next()).convertTo());
            }
            iVarL.k3(msgId, false, null);
            sQLiteDatabaseR.setTransactionSuccessful();
        } finally {
            sQLiteDatabaseR.endTransaction();
        }
    }

    public final String k(String str) {
        String strR = w6.r(str);
        kotlin.jvm.internal.o.d(strR);
        if (!wk5.n0.y(strR, "/", false)) {
            return strR;
        }
        String strSubstring = strR.substring(wk5.n0.L(strR, '/', 0, false, 6, null) + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final xl1.i l() {
        return (xl1.i) ((oh5.n) f384282d).getValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:557:0x09e3, code lost:
    
        r73 = r3;
        r78 = r4;
        r79 = r10;
        r81 = r15;
        r8 = r44;
        r6 = r46;
        r44 = r48;
        r12 = r50;
        r10 = r54;
        r46 = r58;
        r50 = r60;
        r48 = r62;
        r14 = r64;
        r4 = r66;
        r54 = r52;
        r52 = r68;
        r56 = r56;
        r58 = r42;
        r2 = r78;
        r42 = r40;
        r40 = r38;
        r38 = r36;
        r36 = r34;
        r34 = r32;
        r32 = r30;
        r30 = r28;
        r28 = r26;
        r26 = r24;
        r24 = r22;
        r22 = r12;
        r12 = r20;
        r20 = r10;
        r10 = r13;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:448:0x045a A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:449:0x0464 A[Catch: all -> 0x0439, TryCatch #3 {all -> 0x0439, blocks: (B:399:0x01aa, B:401:0x0202, B:403:0x0231, B:406:0x0246, B:480:0x0582, B:409:0x025b, B:411:0x0263, B:412:0x027e, B:414:0x028a, B:416:0x02bb, B:418:0x02c9, B:421:0x02d5, B:424:0x02db, B:426:0x02ee, B:428:0x034e, B:430:0x035b, B:431:0x0375, B:435:0x0386, B:437:0x03dd, B:446:0x0453, B:447:0x0457, B:467:0x0526, B:469:0x052f, B:471:0x0535, B:473:0x054b, B:474:0x0562, B:476:0x056c, B:478:0x0578, B:449:0x0464, B:452:0x0470, B:453:0x048d, B:457:0x04a5, B:458:0x04c5, B:460:0x04d5, B:462:0x04f3, B:465:0x0507, B:438:0x03f6, B:439:0x0438, B:434:0x0380, B:481:0x059e, B:483:0x0626, B:485:0x062a, B:487:0x0631, B:489:0x068e, B:491:0x0695, B:492:0x06e9, B:494:0x06f0, B:496:0x0745, B:498:0x074c, B:500:0x07a5, B:502:0x07a9, B:503:0x07e0, B:504:0x07f1, B:507:0x080a, B:510:0x082a, B:511:0x082f, B:514:0x084a, B:515:0x0851, B:518:0x0864, B:520:0x0870, B:523:0x0884, B:524:0x088e, B:527:0x08b5, B:528:0x08bc, B:531:0x08d6, B:532:0x08dd, B:535:0x08fc, B:538:0x090b, B:541:0x0926, B:542:0x092b), top: B:646:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:453:0x048d A[Catch: all -> 0x0439, TryCatch #3 {all -> 0x0439, blocks: (B:399:0x01aa, B:401:0x0202, B:403:0x0231, B:406:0x0246, B:480:0x0582, B:409:0x025b, B:411:0x0263, B:412:0x027e, B:414:0x028a, B:416:0x02bb, B:418:0x02c9, B:421:0x02d5, B:424:0x02db, B:426:0x02ee, B:428:0x034e, B:430:0x035b, B:431:0x0375, B:435:0x0386, B:437:0x03dd, B:446:0x0453, B:447:0x0457, B:467:0x0526, B:469:0x052f, B:471:0x0535, B:473:0x054b, B:474:0x0562, B:476:0x056c, B:478:0x0578, B:449:0x0464, B:452:0x0470, B:453:0x048d, B:457:0x04a5, B:458:0x04c5, B:460:0x04d5, B:462:0x04f3, B:465:0x0507, B:438:0x03f6, B:439:0x0438, B:434:0x0380, B:481:0x059e, B:483:0x0626, B:485:0x062a, B:487:0x0631, B:489:0x068e, B:491:0x0695, B:492:0x06e9, B:494:0x06f0, B:496:0x0745, B:498:0x074c, B:500:0x07a5, B:502:0x07a9, B:503:0x07e0, B:504:0x07f1, B:507:0x080a, B:510:0x082a, B:511:0x082f, B:514:0x084a, B:515:0x0851, B:518:0x0864, B:520:0x0870, B:523:0x0884, B:524:0x088e, B:527:0x08b5, B:528:0x08bc, B:531:0x08d6, B:532:0x08dd, B:535:0x08fc, B:538:0x090b, B:541:0x0926, B:542:0x092b), top: B:646:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:458:0x04c5 A[Catch: all -> 0x0439, TryCatch #3 {all -> 0x0439, blocks: (B:399:0x01aa, B:401:0x0202, B:403:0x0231, B:406:0x0246, B:480:0x0582, B:409:0x025b, B:411:0x0263, B:412:0x027e, B:414:0x028a, B:416:0x02bb, B:418:0x02c9, B:421:0x02d5, B:424:0x02db, B:426:0x02ee, B:428:0x034e, B:430:0x035b, B:431:0x0375, B:435:0x0386, B:437:0x03dd, B:446:0x0453, B:447:0x0457, B:467:0x0526, B:469:0x052f, B:471:0x0535, B:473:0x054b, B:474:0x0562, B:476:0x056c, B:478:0x0578, B:449:0x0464, B:452:0x0470, B:453:0x048d, B:457:0x04a5, B:458:0x04c5, B:460:0x04d5, B:462:0x04f3, B:465:0x0507, B:438:0x03f6, B:439:0x0438, B:434:0x0380, B:481:0x059e, B:483:0x0626, B:485:0x062a, B:487:0x0631, B:489:0x068e, B:491:0x0695, B:492:0x06e9, B:494:0x06f0, B:496:0x0745, B:498:0x074c, B:500:0x07a5, B:502:0x07a9, B:503:0x07e0, B:504:0x07f1, B:507:0x080a, B:510:0x082a, B:511:0x082f, B:514:0x084a, B:515:0x0851, B:518:0x0864, B:520:0x0870, B:523:0x0884, B:524:0x088e, B:527:0x08b5, B:528:0x08bc, B:531:0x08d6, B:532:0x08dd, B:535:0x08fc, B:538:0x090b, B:541:0x0926, B:542:0x092b), top: B:646:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:462:0x04f3 A[Catch: all -> 0x0439, TryCatch #3 {all -> 0x0439, blocks: (B:399:0x01aa, B:401:0x0202, B:403:0x0231, B:406:0x0246, B:480:0x0582, B:409:0x025b, B:411:0x0263, B:412:0x027e, B:414:0x028a, B:416:0x02bb, B:418:0x02c9, B:421:0x02d5, B:424:0x02db, B:426:0x02ee, B:428:0x034e, B:430:0x035b, B:431:0x0375, B:435:0x0386, B:437:0x03dd, B:446:0x0453, B:447:0x0457, B:467:0x0526, B:469:0x052f, B:471:0x0535, B:473:0x054b, B:474:0x0562, B:476:0x056c, B:478:0x0578, B:449:0x0464, B:452:0x0470, B:453:0x048d, B:457:0x04a5, B:458:0x04c5, B:460:0x04d5, B:462:0x04f3, B:465:0x0507, B:438:0x03f6, B:439:0x0438, B:434:0x0380, B:481:0x059e, B:483:0x0626, B:485:0x062a, B:487:0x0631, B:489:0x068e, B:491:0x0695, B:492:0x06e9, B:494:0x06f0, B:496:0x0745, B:498:0x074c, B:500:0x07a5, B:502:0x07a9, B:503:0x07e0, B:504:0x07f1, B:507:0x080a, B:510:0x082a, B:511:0x082f, B:514:0x084a, B:515:0x0851, B:518:0x0864, B:520:0x0870, B:523:0x0884, B:524:0x088e, B:527:0x08b5, B:528:0x08bc, B:531:0x08d6, B:532:0x08dd, B:535:0x08fc, B:538:0x090b, B:541:0x0926, B:542:0x092b), top: B:646:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:467:0x0526 A[Catch: all -> 0x0439, TryCatch #3 {all -> 0x0439, blocks: (B:399:0x01aa, B:401:0x0202, B:403:0x0231, B:406:0x0246, B:480:0x0582, B:409:0x025b, B:411:0x0263, B:412:0x027e, B:414:0x028a, B:416:0x02bb, B:418:0x02c9, B:421:0x02d5, B:424:0x02db, B:426:0x02ee, B:428:0x034e, B:430:0x035b, B:431:0x0375, B:435:0x0386, B:437:0x03dd, B:446:0x0453, B:447:0x0457, B:467:0x0526, B:469:0x052f, B:471:0x0535, B:473:0x054b, B:474:0x0562, B:476:0x056c, B:478:0x0578, B:449:0x0464, B:452:0x0470, B:453:0x048d, B:457:0x04a5, B:458:0x04c5, B:460:0x04d5, B:462:0x04f3, B:465:0x0507, B:438:0x03f6, B:439:0x0438, B:434:0x0380, B:481:0x059e, B:483:0x0626, B:485:0x062a, B:487:0x0631, B:489:0x068e, B:491:0x0695, B:492:0x06e9, B:494:0x06f0, B:496:0x0745, B:498:0x074c, B:500:0x07a5, B:502:0x07a9, B:503:0x07e0, B:504:0x07f1, B:507:0x080a, B:510:0x082a, B:511:0x082f, B:514:0x084a, B:515:0x0851, B:518:0x0864, B:520:0x0870, B:523:0x0884, B:524:0x088e, B:527:0x08b5, B:528:0x08bc, B:531:0x08d6, B:532:0x08dd, B:535:0x08fc, B:538:0x090b, B:541:0x0926, B:542:0x092b), top: B:646:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x052d  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x0535 A[Catch: all -> 0x0439, TryCatch #3 {all -> 0x0439, blocks: (B:399:0x01aa, B:401:0x0202, B:403:0x0231, B:406:0x0246, B:480:0x0582, B:409:0x025b, B:411:0x0263, B:412:0x027e, B:414:0x028a, B:416:0x02bb, B:418:0x02c9, B:421:0x02d5, B:424:0x02db, B:426:0x02ee, B:428:0x034e, B:430:0x035b, B:431:0x0375, B:435:0x0386, B:437:0x03dd, B:446:0x0453, B:447:0x0457, B:467:0x0526, B:469:0x052f, B:471:0x0535, B:473:0x054b, B:474:0x0562, B:476:0x056c, B:478:0x0578, B:449:0x0464, B:452:0x0470, B:453:0x048d, B:457:0x04a5, B:458:0x04c5, B:460:0x04d5, B:462:0x04f3, B:465:0x0507, B:438:0x03f6, B:439:0x0438, B:434:0x0380, B:481:0x059e, B:483:0x0626, B:485:0x062a, B:487:0x0631, B:489:0x068e, B:491:0x0695, B:492:0x06e9, B:494:0x06f0, B:496:0x0745, B:498:0x074c, B:500:0x07a5, B:502:0x07a9, B:503:0x07e0, B:504:0x07f1, B:507:0x080a, B:510:0x082a, B:511:0x082f, B:514:0x084a, B:515:0x0851, B:518:0x0864, B:520:0x0870, B:523:0x0884, B:524:0x088e, B:527:0x08b5, B:528:0x08bc, B:531:0x08d6, B:532:0x08dd, B:535:0x08fc, B:538:0x090b, B:541:0x0926, B:542:0x092b), top: B:646:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:476:0x056c A[Catch: all -> 0x0439, TryCatch #3 {all -> 0x0439, blocks: (B:399:0x01aa, B:401:0x0202, B:403:0x0231, B:406:0x0246, B:480:0x0582, B:409:0x025b, B:411:0x0263, B:412:0x027e, B:414:0x028a, B:416:0x02bb, B:418:0x02c9, B:421:0x02d5, B:424:0x02db, B:426:0x02ee, B:428:0x034e, B:430:0x035b, B:431:0x0375, B:435:0x0386, B:437:0x03dd, B:446:0x0453, B:447:0x0457, B:467:0x0526, B:469:0x052f, B:471:0x0535, B:473:0x054b, B:474:0x0562, B:476:0x056c, B:478:0x0578, B:449:0x0464, B:452:0x0470, B:453:0x048d, B:457:0x04a5, B:458:0x04c5, B:460:0x04d5, B:462:0x04f3, B:465:0x0507, B:438:0x03f6, B:439:0x0438, B:434:0x0380, B:481:0x059e, B:483:0x0626, B:485:0x062a, B:487:0x0631, B:489:0x068e, B:491:0x0695, B:492:0x06e9, B:494:0x06f0, B:496:0x0745, B:498:0x074c, B:500:0x07a5, B:502:0x07a9, B:503:0x07e0, B:504:0x07f1, B:507:0x080a, B:510:0x082a, B:511:0x082f, B:514:0x084a, B:515:0x0851, B:518:0x0864, B:520:0x0870, B:523:0x0884, B:524:0x088e, B:527:0x08b5, B:528:0x08bc, B:531:0x08d6, B:532:0x08dd, B:535:0x08fc, B:538:0x090b, B:541:0x0926, B:542:0x092b), top: B:646:0x01aa }] */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r3v77 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void m(com.tencent.wcdb.support.CancellationSignal r112) {
        /*
            Method dump skipped, instructions count: 3698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.x.m(com.tencent.wcdb.support.CancellationSignal):void");
    }

    public final Long[] n(ArrayList arrayList, boolean z16, CancellationSignal cancellationSignal) throws ExecutionException, InterruptedException {
        String str;
        Object[] objArr = null;
        String str2 = "MicroMsg.CalcWxNewService";
        if (f384287i) {
            m2.j("MicroMsg.CalcWxNewService", "handleDuplicatedOneDir willBreakLinkify, return", null);
            return new Long[]{0L, 0L};
        }
        kotlin.jvm.internal.g0 g0Var = new kotlin.jvm.internal.g0();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        kotlin.jvm.internal.g0 g0Var2 = new kotlin.jvm.internal.g0();
        kotlin.jvm.internal.g0 g0Var3 = new kotlin.jvm.internal.g0();
        int size = arrayList.size();
        int i16 = 0;
        int i17 = 0;
        String str3 = "";
        while (i16 < size) {
            String strD0 = xl1.h.D0(((a) arrayList.get(i16)).f384208b);
            if (strD0 != null) {
                x1 x1VarN = w6.n(strD0);
                if (x1VarN == null) {
                    m2.j(str2, "file not found, fe = ".concat(strD0), objArr);
                    str = str2;
                } else {
                    str = str2;
                    if (i16 == 0) {
                        g0Var.f292780d = x1VarN.f199919c;
                    }
                    if (x1VarN instanceof k5) {
                        String strI = w6.i(strD0, true);
                        map2.put(strI, strD0);
                        if (map.containsKey(strI)) {
                            Object obj = map.get(strI);
                            kotlin.jvm.internal.o.d(obj);
                            map.put(strI, Long.valueOf(((Number) obj).longValue() + 1));
                        } else {
                            map.put(strI, 1L);
                        }
                    } else {
                        i17++;
                        if (str3.length() == 0) {
                            str3 = strD0;
                        }
                    }
                }
            } else {
                str = str2;
            }
            i16++;
            str2 = str;
            objArr = null;
        }
        String str4 = str2;
        String strValueOf = map.size() > 0 ? String.valueOf(map2.get(String.valueOf(((oh5.l) ph5.n0.D0(e1.t(map), new f()).get(0)).f319907d))) : "";
        String str5 = strValueOf.length() == 0 ? str3 : strValueOf;
        m2.j(str4, "originalFilePath = " + str5 + ", realPathSet.size = " + map.size() + ", realFileCount = " + i17 + ", fileSize = " + g0Var.f292780d, null);
        FutureTask futureTask = new FutureTask(new g(str5, arrayList, cancellationSignal, z16, g0Var2, g0Var3, g0Var));
        ((t0) t0.f344539d).g(futureTask);
        futureTask.get();
        return new Long[]{Long.valueOf(g0Var2.f292780d), Long.valueOf(g0Var3.f292780d)};
    }

    public final void o(long j16) {
        try {
            if (l().c2() >= j16) {
                l().k3(j16, true, null);
            }
        } catch (RuntimeException e16) {
            m2.n("MicroMsg.CalcWxNewService", e16, "Mark dirty failed: " + j16, new Object[0]);
        }
    }

    public final void p(long j16) {
        HashSet hashSet = f384284f;
        synchronized (hashSet) {
            hashSet.add(Long.valueOf(j16));
            if (!f384285g) {
                ((t0) t0.f344539d).k(new k(), 100L, "CalcWxEvents");
                f384285g = true;
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:(7:(21:(4:534|(1:536)(1:537)|(1:539)(3:540|541|542)|(1:544)(0))|546|547|(3:693|549|(1:746)(4:743|554|748|747))(2:744|558)|559|560|702|561|(2:564|562)|752|565|566|717|567|568|711|569|(2:573|574)|575|749|747)(1:545)|711|569|(3:571|573|574)|575|749|747)|702|561|(1:562)|752|565|566|717|567|568) */
    /* JADX WARN: Can't wrap try/catch for region: R(16:513|(5:699|518|519|514|691)|751|(1:523)(1:524)|525|(2:527|528)(2:530|531)|532|(16:(21:(4:534|(1:536)(1:537)|(1:539)(3:540|541|542)|(1:544)(0))|546|547|(3:693|549|(1:746)(4:743|554|748|747))(2:744|558)|559|560|702|561|(2:564|562)|752|565|566|717|567|568|711|569|(2:573|574)|575|749|747)(1:545)|702|561|(1:562)|752|565|566|717|567|568|711|569|(3:571|573|574)|575|749|747)|706|546|547|(0)(0)|559|560|721|511) */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x046c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x046d, code lost:
    
        r6 = r15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x0475, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x0476, code lost:
    
        r36 = r15;
        r9 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x0484, code lost:
    
        r15 = r6;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x0316 A[Catch: OperationCanceledException -> 0x0312, all -> 0x05ba, TRY_LEAVE, TryCatch #1 {OperationCanceledException -> 0x0312, blocks: (B:501:0x030e, B:505:0x0316), top: B:678:0x030e }] */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x042c A[Catch: OperationCanceledException -> 0x0473, all -> 0x0548, LOOP:7: B:562:0x0426->B:564:0x042c, LOOP_END, TryCatch #15 {OperationCanceledException -> 0x0473, blocks: (B:561:0x041d, B:562:0x0426, B:564:0x042c, B:565:0x0436), top: B:702:0x041d }] */
    /* JADX WARN: Removed duplicated region for block: B:596:0x04cf  */
    /* JADX WARN: Removed duplicated region for block: B:631:0x0579 A[Catch: all -> 0x0545, OperationCanceledException -> 0x059d, TRY_LEAVE, TryCatch #16 {all -> 0x0545, blocks: (B:661:0x05da, B:667:0x0603, B:603:0x04ea, B:608:0x04fc, B:610:0x0502, B:612:0x0513, B:614:0x0519, B:616:0x051d, B:622:0x0533, B:624:0x0538, B:620:0x052b, B:611:0x050a, B:629:0x054d, B:631:0x0579), top: B:704:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:633:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:660:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x0603 A[Catch: all -> 0x0545, TRY_ENTER, TRY_LEAVE, TryCatch #16 {all -> 0x0545, blocks: (B:661:0x05da, B:667:0x0603, B:603:0x04ea, B:608:0x04fc, B:610:0x0502, B:612:0x0513, B:614:0x0519, B:616:0x051d, B:622:0x0533, B:624:0x0538, B:620:0x052b, B:611:0x050a, B:629:0x054d, B:631:0x0579), top: B:704:0x006c }] */
    /* JADX WARN: Removed duplicated region for block: B:678:0x030e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:693:0x03e3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:709:0x0606 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:744:0x0401 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.util.concurrent.ExecutorService] */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void r(vl1.n0 r49, com.tencent.wcdb.support.CancellationSignal r50) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1587
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.x.r(vl1.n0, com.tencent.wcdb.support.CancellationSignal):void");
    }

    public final void s(long[] jArr, CancellationSignal cancellationSignal) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            if (cancellationSignal == null) {
                m2.j("MicroMsg.CalcWxNewService", "scanDuplicated, cs null, return", null);
                return;
            }
            Cursor cursorRawQueryWithFactory = jArr == null ? l().f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT group_concat(rowid), group_concat(path, '|'), group_concat(CASE WHEN hash IS NULL THEN '0' ELSE '1' END), count(path) AS cnt, size FROM WxFileIndex3 GROUP BY size HAVING cnt > 1 AND cnt > count(hash)", null, "WxFileIndex3", cancellationSignal) : l().f424677d.r().rawQueryWithFactory(SQLiteDirectCursor.FACTORY, "SELECT group_concat(rowid), group_concat(path, '|'), group_concat(CASE WHEN hash IS NULL THEN '0' ELSE '1' END), count(path) AS cnt, size FROM WxFileIndex3 WHERE size >= ? AND size < ? GROUP BY size HAVING cnt > 1 AND cnt > count(hash)", new Object[]{Long.valueOf(jArr[0]), Long.valueOf(jArr[1])}, "WxFileIndex3", cancellationSignal);
            while (cursorRawQueryWithFactory.moveToNext()) {
                try {
                    cancellationSignal.throwIfCanceled();
                    String string = cursorRawQueryWithFactory.getString(0);
                    kotlin.jvm.internal.o.f(string, "getString(...)");
                    List listV = vk5.d0.v(vk5.d0.n(wk5.n0.c0(string, new char[]{','}, false, 0, 6, null), v.f384277d));
                    String string2 = cursorRawQueryWithFactory.getString(1);
                    kotlin.jvm.internal.o.f(string2, "getString(...)");
                    List listA0 = wk5.n0.a0(string2, new char[]{'|'}, false, 0, 6, null);
                    String string3 = cursorRawQueryWithFactory.getString(2);
                    kotlin.jvm.internal.o.f(string3, "getString(...)");
                    List listV2 = vk5.d0.v(vk5.d0.n(wk5.n0.c0(string3, new char[]{','}, false, 0, 6, null), u.f384276d));
                    if (listV.size() != listA0.size()) {
                        m2.e("MicroMsg.CalcWxNewService", "List size not matched: " + listV.size() + " <-> " + listA0.size(), null);
                    } else {
                        ((t0) t0.f344539d).a(new t(listA0, listV2, cancellationSignal, listV)).get();
                    }
                } finally {
                }
            }
            ai5.b.a(cursorRawQueryWithFactory, null);
        } catch (OperationCanceledException unused) {
            m2.j("MicroMsg.CalcWxNewService", "HASH calculation cancelled", null);
        }
    }

    public final void t(boolean z16) {
        f384290l = z16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:121:0x0115, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CalcWxNewService", "setImgInfoIsComplete canceled", null);
        r3 = true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void u(com.tencent.wcdb.support.CancellationSignal r17) {
        /*
            Method dump skipped, instructions count: 460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vl1.x.u(com.tencent.wcdb.support.CancellationSignal):void");
    }

    public final boolean v() {
        m2.j("MicroMsg.CalcWxNewService", "trigger from push", null);
        if (!a0.f384210b) {
            return true;
        }
        e eVar = f384283e;
        Boolean boolValueOf = eVar != null ? Boolean.valueOf(eVar.b()) : null;
        kotlin.jvm.internal.o.d(boolValueOf);
        return boolValueOf.booleanValue();
    }

    public final void w(boolean z16, CancellationSignal cancellationSignal) {
        int iH2 = (int) l().H2(5, 0L);
        int i16 = 4;
        if (iH2 >= 4) {
            return;
        }
        if (z16 && (i16 = j0.f384245b) < iH2) {
            i16 = iH2;
        }
        StringBuilder sb6 = new StringBuilder("Need upgrade, ");
        sb6.append(z16 ? "[CRITICAL] " : "");
        sb6.append(' ');
        sb6.append(iH2);
        sb6.append(" -> ");
        sb6.append(i16);
        sb6.append(" (4)");
        m2.j("MicroMsg.CalcWxNewService", sb6.toString(), null);
        int i17 = iH2;
        while (i17 < i16) {
            if (cancellationSignal != null) {
                try {
                    cancellationSignal.throwIfCanceled();
                } catch (OperationCanceledException unused) {
                    m2.s("MicroMsg.CalcWxNewService", "Upgrade cancelled.", null);
                    return;
                } catch (Exception e16) {
                    m2.n("MicroMsg.CalcWxNewService", e16, "Upgrade failed.", new Object[0]);
                    return;
                }
            }
            StringBuilder sb7 = new StringBuilder();
            sb7.append("Upgrade DB version ");
            sb7.append(i17);
            sb7.append(" -> ");
            int i18 = i17 + 1;
            sb7.append(i18);
            m2.j("MicroMsg.CalcWxNewService", sb7.toString(), null);
            di5.q qVar = (di5.q) ((oh5.l) j0.f384244a.get(i17)).f319908e;
            Integer numValueOf = Integer.valueOf(iH2);
            xl1.i iVarL = l();
            kotlin.jvm.internal.o.f(iVarL, "<get-wxFileIndexStorage>(...)");
            qVar.invoke(numValueOf, iVarL, cancellationSignal);
            l().C3(5, Integer.valueOf(i18));
            i17 = i18;
        }
        m2.j("MicroMsg.CalcWxNewService", "Done upgrade.", null);
    }
}
