package io1;

import android.database.Cursor;
import com.tencent.mm.plugin.clean.CleanService$SelectedItems;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import gl.d4;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class v {

    /* renamed from: a */
    public static final List f271688a;

    /* renamed from: b */
    public static final int[] f271689b;

    /* renamed from: c */
    public static long f271690c;

    /* renamed from: d */
    public static long[] f271691d;

    static {
        List listI = ph5.c0.i(new oh5.l(3, 800L), new oh5.l(47, 500L), new oh5.l(49, 8000L), new oh5.l(285212721, 11000L), new oh5.l(318767153, 17000L), new oh5.l(922746929, 9500L), new oh5.l(822083633, 5800L), new oh5.l(805306417, 12000L), new oh5.l(1090519089, 5000L));
        f271688a = listI;
        int size = listI.size();
        int[] iArr = new int[size];
        for (int i16 = 0; i16 < size; i16++) {
            iArr[i16] = ((Number) ((oh5.l) f271688a.get(i16)).f319907d).intValue();
        }
        f271689b = iArr;
        f271691d = new long[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x011d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final long[] a(com.tencent.wcdb.support.CancellationSignal r23) {
        /*
            Method dump skipped, instructions count: 395
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io1.v.a(com.tencent.wcdb.support.CancellationSignal):long[]");
    }

    public static final n b(CancellationSignal cancellationSignal) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        long j16;
        long j17;
        long j18;
        long j19;
        boolean z16;
        Cursor cursorW2;
        Throwable th6;
        Cursor cursor;
        long j26;
        String str;
        CancellationSignal cancellationSignal2 = cancellationSignal;
        CleanService$SelectedItems[] cleanService$SelectedItemsArr = new CleanService$SelectedItems[2];
        for (int i16 = 0; i16 < 2; i16++) {
            cleanService$SelectedItemsArr[i16] = new CleanService$SelectedItems();
        }
        HashSet hashSet = new HashSet();
        try {
            z16 = true;
            cursorW2 = vl1.x.f384279a.l().W2(new String[]{"msgSubType", "diskSpace", "msgId", d4.COL_USERNAME, "flags"}, new int[]{3, 23, 1, 20}, cancellationSignal2);
        } catch (OperationCanceledException unused) {
            j16 = 0;
            j17 = 0;
            j18 = 0;
        }
        try {
            vk5.l lVarH = ph5.n0.H(new p(cursorW2, hashSet));
            q qVar = new q(hashSet);
            wk5.t tVar = xl1.d.f424662a;
            vk5.h hVar = new vk5.h((vk5.i) vk5.d0.t(vk5.d0.t(lVarH, vk5.d0.q(ph5.n0.H(xl1.d.a("c2c_origin_image", null, null, xl1.b.f424660d)), qVar)), vk5.d0.q(ph5.n0.H(xl1.d.a("c2c_origin_video", null, null, xl1.c.f424661d)), qVar)));
            long j27 = 0;
            j17 = 0;
            j18 = 0;
            while (hVar.hasNext()) {
                try {
                    try {
                        xl1.h hVar2 = (xl1.h) hVar.next();
                        if (hVar2 != null) {
                            if ((cancellationSignal2 == null || cancellationSignal.isCanceled() != z16) ? false : z16) {
                                break;
                            }
                            int i17 = hVar2.field_msgSubType;
                            long jA = hVar2.field_diskSpace;
                            try {
                                j26 = hVar2.field_msgId;
                                String str2 = hVar2.field_username;
                                if (str2 == null) {
                                    str2 = "";
                                }
                                str = str2;
                                cursor = cursorW2;
                            } catch (Throwable th7) {
                                th = th7;
                                cursor = cursorW2;
                            }
                            try {
                                long j28 = hVar2.field_flags;
                                if ((j28 & 2) == 0) {
                                    char c16 = (j28 & 1) != 0 ? (char) 1 : (char) 0;
                                    boolean z17 = (j28 & 4611686018427387904L) != 0;
                                    if (!z17) {
                                        jA -= ho1.l0.a(i17, jA);
                                    }
                                    long j29 = jA;
                                    if (c16 != 0) {
                                        j27 += j29;
                                    } else {
                                        j17 += j29;
                                    }
                                    if (z17) {
                                        j18 += j29;
                                    }
                                    try {
                                        cleanService$SelectedItemsArr[c16].e(str, j26, j29);
                                    } catch (Throwable th8) {
                                        th6 = th8;
                                        j16 = j27;
                                        cursorW2 = cursor;
                                        try {
                                            throw th6;
                                        } finally {
                                            try {
                                            } catch (OperationCanceledException unused2) {
                                                j19 = j16;
                                                return new n(j19, j17, j18, cleanService$SelectedItemsArr);
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                cursorW2 = cursor;
                                th6 = th;
                                j16 = j27;
                                throw th6;
                            }
                        } else {
                            cursor = cursorW2;
                        }
                        cancellationSignal2 = cancellationSignal;
                        cursorW2 = cursor;
                        z16 = true;
                    } catch (Throwable th10) {
                        th = th10;
                    }
                } catch (Throwable th11) {
                    th = th11;
                }
            }
            try {
                ai5.b.a(cursorW2, null);
                j19 = j27;
            } catch (OperationCanceledException unused3) {
                j16 = j27;
                j19 = j16;
                return new n(j19, j17, j18, cleanService$SelectedItemsArr);
            }
            return new n(j19, j17, j18, cleanService$SelectedItemsArr);
        } catch (Throwable th12) {
            th6 = th12;
            j16 = 0;
            j17 = 0;
            j18 = 0;
        }
    }

    public static final long c() {
        return (System.currentTimeMillis() - f271690c <= 3600000 ? f271691d : a(null))[0];
    }

    public static final void d(ho1.k0 session, o cb6, CancellationSignal cancellationSignal, boolean z16) {
        kotlin.jvm.internal.o.g(session, "session");
        kotlin.jvm.internal.o.g(cb6, "cb");
        long[] jArr = new long[4];
        for (int i16 = 0; i16 < 4; i16++) {
            jArr[i16] = 0;
        }
        ((rd5.t0) rd5.t0.f344539d).a(new r(cancellationSignal, session, jArr, z16, cb6));
        ((rd5.t0) rd5.t0.f344539d).a(new u(cancellationSignal, session, jArr, cb6));
    }
}
