package com.tencent.mm.sdk.platformtools;

import android.graphics.Bitmap;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* loaded from: classes11.dex */
public abstract class t {

    /* renamed from: a, reason: collision with root package name */
    public static final WeakHashMap f182494a = new WeakHashMap();

    static {
        if (v9.f182560b) {
            new q3("BitmapTracer", new q());
        } else {
            e4 e4Var = new e4("BitmapBriefTracer", (d4) new p(), true);
            e4Var.c(3600000L, 3600000L);
            e4Var.setLogging(false);
        }
        com.tencent.mm.app.a4.a(new r());
    }

    public static String a(long j16) {
        return j16 >= 1073741824 ? String.format("%.2f GB", Double.valueOf(j16 / 1.073741824E9d)) : j16 >= 1048576 ? String.format("%.2f MB", Double.valueOf(j16 / 1048576.0d)) : j16 >= 1024 ? String.format("%.2f kB", Double.valueOf(j16 / 1024.0d)) : String.format("%d bytes", Long.valueOf(j16));
    }

    public static void b(PrintWriter printWriter, long j16, int i16) {
        long j17;
        int i17;
        int i18;
        long j18;
        long j19 = 0;
        if (j16 > 0) {
            printWriter.format("Statistics for all Bitmaps larger than %.2f MB:\n", Double.valueOf(j16 / 1048576.0d));
        } else {
            printWriter.print("Statistics for all Bitmaps alive:\n");
        }
        printWriter.flush();
        System.currentTimeMillis();
        WeakHashMap weakHashMap = f182494a;
        synchronized (weakHashMap) {
            ArrayList arrayList = new ArrayList();
            try {
                arrayList.addAll(weakHashMap.entrySet());
                Iterator it = arrayList.iterator();
                j17 = 0;
                i17 = 0;
                i18 = 0;
                Bitmap bitmap = null;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Bitmap bitmap2 = (Bitmap) entry.getKey();
                    s.e.a(entry.getValue());
                    if (bitmap2 != null) {
                        if (bitmap2.isRecycled()) {
                            i18++;
                            j18 = j19;
                        } else {
                            long allocationByteCount = bitmap2.getAllocationByteCount();
                            j17 += allocationByteCount;
                            i17++;
                            if (bitmap == null || allocationByteCount > bitmap.getAllocationByteCount()) {
                                bitmap = bitmap2;
                            }
                            if (allocationByteCount >= j16) {
                                if (i16 != -1) {
                                    j18 = 0;
                                    if (0 < i16) {
                                    }
                                }
                                printWriter.append('#').println(i17);
                                Bitmap.Config config = bitmap2.getConfig();
                                Object[] objArr = new Object[4];
                                objArr[0] = a(bitmap2.getAllocationByteCount());
                                objArr[1] = Integer.valueOf(bitmap2.getWidth());
                                objArr[2] = Integer.valueOf(bitmap2.getHeight());
                                objArr[3] = config == null ? "UNKNOWN" : config.name();
                                printWriter.format("\nSize: %s (%d x %d, %s)\n", objArr);
                                printWriter.append("Source: ");
                                throw null;
                            }
                            j18 = 0;
                            j19 = j18;
                        }
                        j19 = j18;
                    }
                }
            } catch (ConcurrentModificationException unused) {
                printWriter.print("ConcurrentModificationException occur.");
                printWriter.flush();
                printWriter.close();
                return;
            }
        }
        printWriter.format("\n\nLiving Bitmaps: %d, %s\n", Integer.valueOf(i17), a(j17));
        printWriter.append("Recycled Bitmaps: ").println(i18);
        printWriter.flush();
        printWriter.close();
    }
}
