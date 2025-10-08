package ez0;

import android.os.SystemClock;
import android.util.Pair;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class j implements f {

    /* renamed from: a, reason: collision with root package name */
    public String f224648a;

    /* renamed from: b, reason: collision with root package name */
    public long f224649b;

    /* renamed from: c, reason: collision with root package name */
    public long f224650c;

    /* renamed from: d, reason: collision with root package name */
    public int f224651d;

    /* renamed from: f, reason: collision with root package name */
    public long[] f224653f;

    /* renamed from: g, reason: collision with root package name */
    public List f224654g;

    /* renamed from: h, reason: collision with root package name */
    public List f224655h;

    /* renamed from: i, reason: collision with root package name */
    public Pair[] f224656i;

    /* renamed from: k, reason: collision with root package name */
    public RandomAccessFile f224658k;

    /* renamed from: e, reason: collision with root package name */
    public final List f224652e = new ArrayList();

    /* renamed from: j, reason: collision with root package name */
    public o f224657j = null;

    /* renamed from: l, reason: collision with root package name */
    public boolean f224659l = false;

    /* renamed from: m, reason: collision with root package name */
    public int f224660m = 0;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f224661n = new ArrayList();

    /* renamed from: o, reason: collision with root package name */
    public final Comparator f224662o = new i(this);

    /* renamed from: p, reason: collision with root package name */
    public int f224663p = 0;

    @Override // ez0.f
    public boolean a(String str, long j16) {
        m();
        this.f224648a = str;
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7VarA, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            return false;
        }
        try {
            RandomAccessFile randomAccessFileC = w6.C(this.f224648a, false);
            this.f224658k = randomAccessFileC;
            return l(randomAccessFileC, j16);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // ez0.f
    public boolean b(int i16, int i17, PInt pInt, PInt pInt2) {
        int i18;
        m2.j("MicroMsg.Mp4Parser2", "[before] curPlaySecond %d, cacheSecond %d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (this.f224653f == null) {
            return false;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i19 = i16 < 0 ? 0 : i16;
        int length = this.f224653f.length;
        if (i19 >= length || i17 >= length) {
            i19 = length - 2;
            i18 = length - 1;
        } else {
            i18 = i17;
        }
        int i26 = i19;
        if (this.f224659l) {
            try {
                g(Math.max(i26, i18));
            } catch (Exception e16) {
                m2.n("MicroMsg.Mp4Parser2", e16, "videoTimeToFilePos, checkUpdateLazyParseTimeTable error", new Object[0]);
            }
        }
        long[] jArr = this.f224653f;
        long j16 = jArr[i26];
        long j17 = jArr[i18];
        if (j16 < 0 || j17 < 0) {
            m2.e("MicroMsg.Mp4Parser2", "videoTimeToFilePos error, not parse this entry now", null);
        }
        if (i26 == 0) {
            pInt.value = 0;
            pInt2.value = (int) j17;
        } else {
            int i27 = (int) j16;
            pInt.value = i27;
            pInt2.value = ((int) j17) - i27;
        }
        m2.j("MicroMsg.Mp4Parser2", "[after] curPlaySecond %d, cacheSecond %d, offset.value %d, length.value %d, cost %sms", Integer.valueOf(i26), Integer.valueOf(i18), Integer.valueOf(pInt.value), Integer.valueOf(pInt2.value), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return true;
    }

    @Override // ez0.f
    public int c() {
        return this.f224651d;
    }

    @Override // ez0.f
    public int d(int i16, int i17) {
        if (this.f224653f == null) {
            return 0;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j16 = i16 + i17;
        long[] jArr = this.f224653f;
        int length = jArr.length;
        if (this.f224659l) {
            length = this.f224660m;
            if (length >= jArr.length) {
                length = jArr.length;
            }
            m2.j("MicroMsg.Mp4Parser2", "filePosToVideoTime lazy parse try search from time table, count:%s", Integer.valueOf(length));
            try {
                g(length);
            } catch (Exception e16) {
                m2.n("MicroMsg.Mp4Parser2", e16, "", new Object[0]);
            }
        }
        int i18 = 0;
        int i19 = 0;
        while (i18 < length) {
            if (this.f224659l && this.f224653f[i18] < 0) {
                try {
                    g(i18);
                } catch (Exception e17) {
                    m2.n("MicroMsg.Mp4Parser2", e17, "", new Object[0]);
                }
            }
            long j17 = this.f224653f[i18];
            if (j17 == j16) {
                break;
            }
            if (j17 < j16) {
                i19 = i18;
            } else if (j17 > j16) {
                break;
            }
            i18++;
        }
        i18 = i19;
        m2.j("MicroMsg.Mp4Parser2", "filePosToVideoTime, offset:%s, length:%s, filePos:%s, playtime:%s, cost:%sms", Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(j16), Integer.valueOf(i18), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return i18;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0124  */
    @Override // ez0.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(int r13, com.tencent.mm.pointers.PInt r14, com.tencent.mm.pointers.PInt r15) {
        /*
            Method dump skipped, instructions count: 345
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ez0.j.e(int, com.tencent.mm.pointers.PInt, com.tencent.mm.pointers.PInt):boolean");
    }

    @Override // ez0.f
    public int f() {
        try {
            if (!this.f224659l) {
                List list = this.f224655h;
                if (list == null) {
                    return 0;
                }
                if (this.f224663p == 0) {
                    this.f224663p = (int) ((((Long) ((Pair) ((ArrayList) list).get(((ArrayList) list).size() - 1)).second).longValue() / 1000) / 1000);
                }
                return this.f224663p;
            }
            Pair[] pairArr = this.f224656i;
            if (pairArr == null || pairArr.length <= 0) {
                return 0;
            }
            if (pairArr[pairArr.length - 1] == null) {
                g(this.f224653f.length - 1);
            }
            Pair pair = this.f224656i[r1.length - 1];
            if (pair != null && this.f224663p == 0) {
                this.f224663p = (int) ((((Long) pair.second).longValue() / 1000) / 1000);
            }
            return this.f224663p;
        } catch (Exception e16) {
            m2.n("MicroMsg.Mp4Parser2", e16, "get last key frame error.", new Object[0]);
            return 0;
        }
    }

    public final void g(int i16) {
        Pair pair;
        Pair pair2;
        if (this.f224657j != null) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            m2.j("MicroMsg.Mp4Parser2", "checkUpdateLazyParseTimeTable currentLazyParseSeconds:%s, second:%s", Integer.valueOf(this.f224660m), Integer.valueOf(i16));
            ArrayList arrayList = this.f224661n;
            if (arrayList.size() > 0) {
                pair = new Pair(Integer.valueOf(Math.max(i16 - 1, 1)), Integer.valueOf(Math.min(i16 + 5, this.f224653f.length - 1)));
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        if (((Integer) pair.first).intValue() > ((Integer) pair.second).intValue()) {
                            break;
                        }
                    } else {
                        Pair pair3 = (Pair) it.next();
                        if (((Integer) pair3.first).equals(pair.first) && ((Integer) pair3.second).equals(pair.second)) {
                            break;
                        }
                        if (((Integer) pair3.first).intValue() <= ((Integer) pair.first).intValue() || ((Integer) pair3.second).intValue() >= ((Integer) pair.second).intValue()) {
                            if (((Integer) pair3.first).intValue() >= ((Integer) pair.first).intValue() || ((Integer) pair3.second).intValue() <= ((Integer) pair.second).intValue()) {
                                if (((Integer) pair3.first).intValue() <= ((Integer) pair.first).intValue() && ((Integer) pair.first).intValue() <= ((Integer) pair3.second).intValue() && ((Integer) pair3.second).intValue() <= ((Integer) pair.second).intValue()) {
                                    pair2 = new Pair(Integer.valueOf(Math.min(((Integer) pair3.second).intValue() + 1, this.f224653f.length - 1)), (Integer) pair.second);
                                } else if (((Integer) pair3.first).intValue() >= ((Integer) pair.first).intValue() && ((Integer) pair.second).intValue() >= ((Integer) pair3.first).intValue() && ((Integer) pair3.second).intValue() >= ((Integer) pair.second).intValue()) {
                                    pair2 = new Pair((Integer) pair.first, Integer.valueOf(Math.max(((Integer) pair3.first).intValue() - 1, 1)));
                                }
                                pair = pair2;
                            }
                        }
                    }
                }
                pair = null;
            } else {
                pair = new Pair(1, Integer.valueOf(i16));
            }
            m2.j("MicroMsg.Mp4Parser2", "calcLazyParseRange cost:%sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
            if (pair != null) {
                m2.j("MicroMsg.Mp4Parser2", "checkUpdateLazyParseTimeTable, newParseRange:[%s, %s]", pair.first, pair.second);
                boolean zK = this.f224657j.k(this.f224658k, ((Integer) pair.first).intValue(), ((Integer) pair.second).intValue());
                o oVar = this.f224657j;
                this.f224653f = oVar.D;
                this.f224654g = oVar.A;
                this.f224655h = oVar.B;
                this.f224656i = oVar.C;
                arrayList.add(pair);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                Collections.sort(arrayList, this.f224662o);
                this.f224660m = ((Integer) ((Pair) arrayList.get(arrayList.size() - 1)).second).intValue();
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                m2.j("MicroMsg.Mp4Parser2", "checkUpdateLazyParseTimeTable incrementCreateTimeTable finish, ret:%s, cost:%sms, sort cost:%s, range:[%s, %s]", Boolean.valueOf(zK), Long.valueOf(jElapsedRealtime3), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2), pair.first, pair.second);
                m2.j("MicroMsg.Mp4ParserStat", "markIncrementParseCost:" + jElapsedRealtime3, null);
                if (jElapsedRealtime3 >= 0) {
                    ql3.f fVar = ql3.f.INSTANCE;
                    fVar.t(1290L, 72L, jElapsedRealtime3);
                    fVar.t(1290L, 73L, 1L);
                }
            }
        }
    }

    public final long[] h(RandomAccessFile randomAccessFile, long j16, byte[] bArr, boolean z16) throws IOException {
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.Mp4Parser2", "createTimeTable, minfFilePos:%s, isVideo:%s", Long.valueOf(j16), Boolean.valueOf(z16));
        randomAccessFile.seek(j16);
        o oVar = (o) c.b(randomAccessFile, bArr, a.f224617k);
        m2.j("MicroMsg.Mp4Parser2", "createTimeTable, stblAtom:%s, duration:%s, timeScale:%s", oVar, Long.valueOf(this.f224650c), Long.valueOf(this.f224649b));
        if (oVar == null) {
            return new long[0];
        }
        oVar.f224682x = this.f224650c;
        oVar.f224681w = this.f224649b;
        oVar.m(randomAccessFile);
        long[] jArr = oVar.D;
        if (z16) {
            this.f224654g = oVar.A;
            this.f224655h = oVar.B;
        }
        List list = this.f224654g;
        if (list != null && this.f224655h != null) {
            list.size();
            this.f224655h.size();
        }
        if (jArr != null) {
            m2.j("MicroMsg.Mp4Parser2", "createTimeTable cost:%s, length:%s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime), Integer.valueOf(jArr.length));
        }
        return jArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02de  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long[] i(java.io.RandomAccessFile r32, ez0.o r33, boolean r34) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 842
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ez0.j.i(java.io.RandomAccessFile, ez0.o, boolean):long[]");
    }

    public final o j(RandomAccessFile randomAccessFile, long j16, byte[] bArr) throws IOException {
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        m2.j("MicroMsg.Mp4Parser2", "findStblAtomInfo, minfFilePos:%s", Long.valueOf(j16));
        randomAccessFile.seek(j16);
        o oVar = (o) c.b(randomAccessFile, bArr, a.f224617k);
        m2.j("MicroMsg.Mp4Parser2", "findStblAtomInfo, stblAtom:%s, duration:%s, timeScale:%s, cost:%s", oVar, Long.valueOf(this.f224650c), Long.valueOf(this.f224649b), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        return oVar;
    }

    public final void k() {
        m2.j("MicroMsg.Mp4Parser2", "timeTableLength, length:%s", Integer.valueOf(this.f224651d));
        this.f224653f = new long[this.f224651d + 2];
        Iterator it = ((ArrayList) this.f224652e).iterator();
        while (it.hasNext()) {
            long[] jArr = (long[]) it.next();
            for (int i16 = 0; i16 < jArr.length; i16++) {
                long[] jArr2 = this.f224653f;
                jArr2[i16] = Math.max(jArr2[i16], jArr[i16]);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x019e, code lost:
    
        r11 = r3;
     */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0227  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l(java.io.RandomAccessFile r27, long r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 674
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ez0.j.l(java.io.RandomAccessFile, long):boolean");
    }

    public void m() {
        this.f224648a = null;
        this.f224653f = null;
        ((ArrayList) this.f224652e).clear();
        this.f224651d = 0;
        long j16 = 0;
        this.f224650c = j16;
        this.f224649b = j16;
        List list = this.f224654g;
        if (list != null) {
            list.clear();
        }
        List list2 = this.f224655h;
        if (list2 != null) {
            list2.clear();
        }
        ArrayList arrayList = this.f224661n;
        if (arrayList != null) {
            arrayList.clear();
        }
        this.f224656i = null;
        this.f224663p = 0;
    }

    @Override // ez0.f
    public synchronized void release() {
        if (this.f224658k != null) {
            try {
                try {
                    m2.o("MicroMsg.Mp4Parser2", "release close file", new Object[0]);
                    this.f224658k.close();
                    this.f224658k = null;
                    this.f224660m = 0;
                    this.f224661n.clear();
                    this.f224657j = null;
                } catch (IOException e16) {
                    m2.n("MicroMsg.Mp4Parser2", e16, "", new Object[0]);
                }
            } finally {
            }
        }
    }
}
