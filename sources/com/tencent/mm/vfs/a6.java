package com.tencent.mm.vfs;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* loaded from: classes10.dex */
public class a6 extends m0 {

    /* renamed from: e, reason: collision with root package name */
    public final q2 f199469e;

    /* renamed from: f, reason: collision with root package name */
    public final List f199470f;

    /* renamed from: g, reason: collision with root package name */
    public final String[] f199471g;

    /* renamed from: h, reason: collision with root package name */
    public final String[] f199472h;

    /* renamed from: i, reason: collision with root package name */
    public long f199473i;

    /* renamed from: m, reason: collision with root package name */
    public TreeMap f199474m;

    /* renamed from: n, reason: collision with root package name */
    public b6[] f199475n;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f199476o;

    /* renamed from: p, reason: collision with root package name */
    public b6[] f199477p;

    /* renamed from: q, reason: collision with root package name */
    public byte[] f199478q;

    /* renamed from: r, reason: collision with root package name */
    public int f199479r;

    /* renamed from: s, reason: collision with root package name */
    public final /* synthetic */ StatisticsFileSystem f199480s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(StatisticsFileSystem statisticsFileSystem, q2 q2Var, String[] strArr, String[] strArr2, Map map) {
        super(statisticsFileSystem, map);
        this.f199480s = statisticsFileSystem;
        this.f199473i = Long.MIN_VALUE;
        this.f199469e = q2Var;
        this.f199470f = Collections.singletonList(q2Var);
        this.f199471g = strArr;
        this.f199472h = strArr2;
    }

    @Override // com.tencent.mm.vfs.m0
    public List H() {
        return this.f199470f;
    }

    @Override // com.tencent.mm.vfs.m0
    public q2 I(String str, int i16) {
        return this.f199469e;
    }

    public final void L(b6 b6Var) {
        Object[] objArr = new Object[16];
        objArr[0] = "relPath";
        objArr[1] = b6Var.f199519d;
        objArr[2] = "recursive";
        objArr[3] = Boolean.valueOf(b6Var.f199520e);
        objArr[4] = "totalSize";
        objArr[5] = Long.valueOf(b6Var.f199523h);
        objArr[6] = "fileCount";
        objArr[7] = Integer.valueOf(b6Var.f199524i);
        objArr[8] = "dirCount";
        objArr[9] = Integer.valueOf(b6Var.f199525m);
        objArr[10] = "averageAge";
        objArr[11] = Long.valueOf(b6Var.f199524i - b6Var.f199529q == 0 ? 0L : b6Var.f199526n / (r1 - r3));
        objArr[12] = "maxDepth";
        objArr[13] = Integer.valueOf(b6Var.f199527o);
        objArr[14] = "maxFileSize";
        objArr[15] = Long.valueOf(b6Var.f199528p);
        G(2, objArr);
    }

    public final void N() {
        long j16 = a3.f199467a.j();
        if (this.f199473i != j16 || this.f199475n == null) {
            this.f199473i = j16;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            this.f199474m = new TreeMap();
            this.f199479r = 0;
            for (String strSubstring : this.f199471g) {
                boolean z16 = !strSubstring.endsWith("\u0000");
                if (!z16) {
                    strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                }
                b6 b6Var = new b6(strSubstring, z16);
                if (z16) {
                    arrayList.add(b6Var);
                    this.f199474m.put(strSubstring, new b6[]{b6Var});
                } else {
                    arrayList2.add(b6Var);
                }
            }
            b6[] b6VarArr = new b6[0];
            this.f199475n = (b6[]) arrayList.toArray(b6VarArr);
            b6[] b6VarArr2 = (b6[]) arrayList2.toArray(b6VarArr);
            this.f199477p = b6VarArr2;
            this.f199476o = new byte[this.f199475n.length];
            this.f199478q = new byte[b6VarArr2.length];
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof a6)) {
            return false;
        }
        a6 a6Var = (a6) obj;
        return this.f199469e.equals(a6Var.f199469e) && Arrays.equals(this.f199471g, a6Var.f199471g) && Arrays.equals(this.f199472h, a6Var.f199472h) && this.f199480s.f199442h == a6Var.f199480s.f199442h;
    }

    public int hashCode() {
        int iHashCode = a6.class.hashCode();
        Object[] objArr = {this.f199469e, this.f199471g, this.f199472h, Boolean.valueOf(this.f199480s.f199442h)};
        Pattern pattern = e8.f199603a;
        return iHashCode ^ Arrays.deepHashCode(objArr);
    }

    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.q2
    public Iterable list(String str) {
        b6 b6Var;
        Iterable list = super.list(str);
        if (a3.f199467a.j() == Long.MIN_VALUE) {
            return list;
        }
        N();
        String strK = e8.k(str, true, true);
        b6[] b6VarArr = (b6[]) this.f199474m.remove(strK);
        int iBinarySearch = Arrays.binarySearch(this.f199477p, strK);
        if (b6VarArr == null && iBinarySearch < 0) {
            return list;
        }
        if (iBinarySearch < 0) {
            b6Var = null;
        } else {
            b6Var = this.f199477p[iBinarySearch];
            this.f199478q[iBinarySearch] = (byte) (list == null ? 2 : 1);
        }
        int iBinarySearch2 = Arrays.binarySearch(this.f199475n, strK);
        if (iBinarySearch2 >= 0) {
            this.f199476o[iBinarySearch2] = (byte) (list != null ? 1 : 2);
        }
        if (list == null) {
            return null;
        }
        this.f199479r++;
        z5 z5Var = new z5(this, b6VarArr, b6Var);
        return new j65.l(list, z5Var, z5Var, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00d1 A[Catch: all -> 0x0100, TryCatch #0 {all -> 0x0100, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0014, B:9:0x0018, B:10:0x0022, B:11:0x0027, B:13:0x002c, B:24:0x0057, B:16:0x0033, B:18:0x003d, B:19:0x0041, B:21:0x0047, B:23:0x0053, B:25:0x005a, B:27:0x0062, B:29:0x0070, B:30:0x0074, B:32:0x007a, B:34:0x0086, B:35:0x008a, B:37:0x008e, B:39:0x0092, B:42:0x0097, B:44:0x009d, B:56:0x00d4, B:47:0x00a4, B:49:0x00ac, B:51:0x00b4, B:53:0x00ba, B:55:0x00d1, B:58:0x00d8, B:60:0x00dd, B:62:0x00e3), top: B:69:0x0004 }] */
    @Override // com.tencent.mm.vfs.m0, com.tencent.mm.vfs.a, com.tencent.mm.vfs.q2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void r(android.os.CancellationSignal r10) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.vfs.a6.r(android.os.CancellationSignal):void");
    }

    @Override // com.tencent.mm.vfs.a
    public String toString() {
        return "stat <- " + this.f199469e;
    }

    @Override // com.tencent.mm.vfs.q2
    public FileSystem x() {
        return this.f199480s;
    }
}
