package e5;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* loaded from: classes11.dex */
public class u implements i5.h, i5.g {

    /* renamed from: o, reason: collision with root package name */
    public static final TreeMap f218627o = new TreeMap();

    /* renamed from: d, reason: collision with root package name */
    public volatile String f218628d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f218629e;

    /* renamed from: f, reason: collision with root package name */
    public final double[] f218630f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f218631g;

    /* renamed from: h, reason: collision with root package name */
    public final byte[][] f218632h;

    /* renamed from: i, reason: collision with root package name */
    public final int[] f218633i;

    /* renamed from: m, reason: collision with root package name */
    public final int f218634m;

    /* renamed from: n, reason: collision with root package name */
    public int f218635n;

    public u(int i16) {
        this.f218634m = i16;
        int i17 = i16 + 1;
        this.f218633i = new int[i17];
        this.f218629e = new long[i17];
        this.f218630f = new double[i17];
        this.f218631g = new String[i17];
        this.f218632h = new byte[i17][];
    }

    public static u c(String str, int i16) {
        TreeMap treeMap = f218627o;
        synchronized (treeMap) {
            Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i16));
            if (entryCeilingEntry == null) {
                u uVar = new u(i16);
                uVar.f218628d = str;
                uVar.f218635n = i16;
                return uVar;
            }
            treeMap.remove(entryCeilingEntry.getKey());
            u uVar2 = (u) entryCeilingEntry.getValue();
            uVar2.f218628d = str;
            uVar2.f218635n = i16;
            return uVar2;
        }
    }

    @Override // i5.h
    public String a() {
        return this.f218628d;
    }

    @Override // i5.h
    public void b(i5.g gVar) {
        for (int i16 = 1; i16 <= this.f218635n; i16++) {
            int i17 = this.f218633i[i16];
            if (i17 == 1) {
                gVar.bindNull(i16);
            } else if (i17 == 2) {
                gVar.bindLong(i16, this.f218629e[i16]);
            } else if (i17 == 3) {
                gVar.bindDouble(i16, this.f218630f[i16]);
            } else if (i17 == 4) {
                gVar.bindString(i16, this.f218631g[i16]);
            } else if (i17 == 5) {
                gVar.bindBlob(i16, this.f218632h[i16]);
            }
        }
    }

    @Override // i5.g
    public void bindBlob(int i16, byte[] bArr) {
        this.f218633i[i16] = 5;
        this.f218632h[i16] = bArr;
    }

    @Override // i5.g
    public void bindDouble(int i16, double d16) {
        this.f218633i[i16] = 3;
        this.f218630f[i16] = d16;
    }

    @Override // i5.g
    public void bindLong(int i16, long j16) {
        this.f218633i[i16] = 2;
        this.f218629e[i16] = j16;
    }

    @Override // i5.g
    public void bindNull(int i16) {
        this.f218633i[i16] = 1;
    }

    @Override // i5.g
    public void bindString(int i16, String str) {
        this.f218633i[i16] = 4;
        this.f218631g[i16] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    public void f() {
        TreeMap treeMap = f218627o;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f218634m), this);
            if (treeMap.size() > 15) {
                int size = treeMap.size() - 10;
                Iterator it = treeMap.descendingKeySet().iterator();
                while (true) {
                    int i16 = size - 1;
                    if (size <= 0) {
                        break;
                    }
                    it.next();
                    it.remove();
                    size = i16;
                }
            }
        }
    }
}
