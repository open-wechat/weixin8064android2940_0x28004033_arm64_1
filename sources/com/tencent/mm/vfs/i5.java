package com.tencent.mm.vfs;

import android.system.ErrnoException;
import android.system.Os;
import android.system.StructStat;
import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class i5 implements Closeable {

    /* renamed from: h, reason: collision with root package name */
    public static final HashMap f199682h = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public final RandomAccessFile f199683d;

    /* renamed from: e, reason: collision with root package name */
    public final h5 f199684e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f199685f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f199686g;

    public i5(String str, boolean z16) throws IOException, ErrnoException {
        int i16;
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, z16 ? "rw" : "r");
        this.f199685f = z16;
        try {
            StructStat structStatFstat = Os.fstat(randomAccessFile.getFD());
            h5 h5Var = new h5(structStatFstat.st_dev, structStatFstat.st_ino);
            synchronized (f199682h) {
                while (true) {
                    HashMap map = f199682h;
                    c5 c5Var = (c5) map.get(h5Var);
                    if (c5Var != null) {
                        if (!z16 && (i16 = c5Var.f199558c) > 0) {
                            c5Var.f199558c = i16 + 1;
                            break;
                        } else {
                            try {
                                map.wait();
                            } catch (InterruptedException e16) {
                                throw new IOException(e16);
                            }
                        }
                    } else {
                        map.put(h5Var, new c5(randomAccessFile, z16));
                        break;
                    }
                }
            }
            this.f199683d = randomAccessFile;
            this.f199684e = h5Var;
            this.f199686g = true;
        } catch (ErrnoException e17) {
            throw new IOException(e17);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038 A[Catch: all -> 0x006b, TryCatch #0 {, blocks: (B:7:0x0008, B:9:0x0012, B:28:0x0066, B:10:0x0018, B:12:0x001c, B:14:0x0024, B:16:0x0028, B:17:0x0030, B:18:0x0038, B:20:0x003c, B:21:0x003f, B:23:0x0043, B:24:0x0047, B:26:0x004d, B:27:0x0057), top: B:34:0x0008 }] */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void close() {
        /*
            r4 = this;
            boolean r0 = r4.f199686g
            if (r0 != 0) goto L5
            return
        L5:
            java.util.HashMap r0 = com.tencent.mm.vfs.i5.f199682h
            monitor-enter(r0)
            com.tencent.mm.vfs.h5 r1 = r4.f199684e     // Catch: java.lang.Throwable -> L6b
            java.lang.Object r1 = r0.get(r1)     // Catch: java.lang.Throwable -> L6b
            com.tencent.mm.vfs.c5 r1 = (com.tencent.mm.vfs.c5) r1     // Catch: java.lang.Throwable -> L6b
            if (r1 != 0) goto L18
            java.io.RandomAccessFile r1 = r4.f199683d     // Catch: java.lang.Throwable -> L6b
            r1.close()     // Catch: java.lang.Throwable -> L6b
            goto L66
        L18:
            boolean r2 = r4.f199685f     // Catch: java.lang.Throwable -> L6b
            if (r2 != 0) goto L38
            int r2 = r1.f199558c     // Catch: java.lang.Throwable -> L6b
            int r2 = r2 + (-1)
            r1.f199558c = r2     // Catch: java.lang.Throwable -> L6b
            if (r2 == 0) goto L38
            java.util.ArrayList r2 = r1.f199556a     // Catch: java.lang.Throwable -> L6b
            if (r2 != 0) goto L30
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L6b
            r3 = 4
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L6b
            r1.f199556a = r2     // Catch: java.lang.Throwable -> L6b
        L30:
            java.util.ArrayList r1 = r1.f199556a     // Catch: java.lang.Throwable -> L6b
            java.io.RandomAccessFile r2 = r4.f199683d     // Catch: java.lang.Throwable -> L6b
            r1.add(r2)     // Catch: java.lang.Throwable -> L6b
            goto L66
        L38:
            java.nio.channels.FileLock r2 = r1.f199557b     // Catch: java.lang.Throwable -> L6b
            if (r2 == 0) goto L3f
            r2.release()     // Catch: java.lang.Throwable -> L6b
        L3f:
            java.util.ArrayList r1 = r1.f199556a     // Catch: java.lang.Throwable -> L6b
            if (r1 == 0) goto L57
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L6b
        L47:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L6b
            if (r2 == 0) goto L57
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L6b
            java.io.RandomAccessFile r2 = (java.io.RandomAccessFile) r2     // Catch: java.lang.Throwable -> L6b
            r2.close()     // Catch: java.lang.Throwable -> L6b
            goto L47
        L57:
            java.io.RandomAccessFile r1 = r4.f199683d     // Catch: java.lang.Throwable -> L6b
            r1.close()     // Catch: java.lang.Throwable -> L6b
            java.util.HashMap r1 = com.tencent.mm.vfs.i5.f199682h     // Catch: java.lang.Throwable -> L6b
            com.tencent.mm.vfs.h5 r2 = r4.f199684e     // Catch: java.lang.Throwable -> L6b
            r1.remove(r2)     // Catch: java.lang.Throwable -> L6b
            r1.notifyAll()     // Catch: java.lang.Throwable -> L6b
        L66:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            r0 = 0
            r4.f199686g = r0
            return
        L6b:
            r1 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L6b
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.i5.close():void");
    }

    public void finalize() {
        close();
    }
}
