package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;

/* loaded from: classes8.dex */
public class o implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public final int f82272d;

    /* renamed from: e, reason: collision with root package name */
    public volatile RandomAccessFile f82273e;

    /* renamed from: f, reason: collision with root package name */
    public volatile RandomAccessFile f82274f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f82275g;

    /* renamed from: h, reason: collision with root package name */
    public long f82276h;

    /* renamed from: i, reason: collision with root package name */
    public long f82277i;

    /* renamed from: m, reason: collision with root package name */
    public long f82278m;

    public o(int i16) {
        this.f82272d = i16;
    }

    public final long a() throws IOException {
        if (this.f82273e == null) {
            this.f82273e = w6.B(z7.a("/proc/stat"), false);
        }
        this.f82273e.seek(0L);
        String line = this.f82273e.readLine();
        if (x8.K0(line)) {
            return 0L;
        }
        String[] strArrSplit = line.split(" ");
        if (strArrSplit.length < 9) {
            return 0L;
        }
        long jE1 = x8.E1(strArrSplit[2]);
        long jE12 = x8.E1(strArrSplit[3]);
        long jE13 = x8.E1(strArrSplit[4]);
        long jE14 = x8.E1(strArrSplit[5]);
        long jE15 = x8.E1(strArrSplit[6]);
        long jE16 = x8.E1(strArrSplit[7]);
        return jE1 + jE12 + jE13 + jE14 + jE15 + jE16 + x8.E1(strArrSplit[8]) + x8.E1(strArrSplit[9]);
    }

    public double b() throws IOException {
        String line;
        double d16;
        double dMax = 0.0d;
        if (this.f82275g) {
            return 0.0d;
        }
        try {
            if (this.f82274f == null) {
                try {
                    this.f82274f = w6.C("/proc/" + this.f82272d + "/stat", false);
                } catch (Exception e16) {
                    e = e16;
                    m2.e(" MicroMsg.CpuSampler", "read pid stat file error: " + e, null);
                    this.f82275g = true;
                    return dMax;
                }
            }
            this.f82274f.seek(0L);
            line = this.f82274f.readLine();
        } catch (Exception e17) {
            e = e17;
        }
        if (x8.K0(line)) {
            return 0.0d;
        }
        String[] strArrSplit = line.split(" ");
        if (strArrSplit.length < 17) {
            return 0.0d;
        }
        long jA = a();
        long jE1 = x8.E1(strArrSplit[13]);
        long jE12 = x8.E1(strArrSplit[14]);
        if (this.f82276h != 0) {
            double d17 = ((jE1 - this.f82277i) * 100) / (jA - r13);
            try {
                double d18 = ((jE12 - this.f82278m) * 100) / (jA - r13);
                d16 = 0.0d;
                try {
                    dMax = Math.max(0.0d, d17) + Math.max(0.0d, d18);
                } catch (Exception e18) {
                    e = e18;
                    dMax = d16;
                    m2.e(" MicroMsg.CpuSampler", "read pid stat file error: " + e, null);
                    this.f82275g = true;
                    return dMax;
                }
            } catch (Exception e19) {
                e = e19;
                d16 = 0.0d;
            }
        }
        this.f82276h = jA;
        this.f82277i = jE1;
        this.f82278m = jE12;
        return dMax;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            if (this.f82274f != null) {
                this.f82274f.close();
            }
        } catch (IOException unused) {
        }
        try {
            if (this.f82273e != null) {
                this.f82273e.close();
            }
        } catch (IOException unused2) {
        }
    }
}
