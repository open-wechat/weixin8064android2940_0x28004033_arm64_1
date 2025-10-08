package ez0;

import android.os.SystemClock;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes10.dex */
public class o extends a {
    public final List A;
    public final List B;
    public Pair[] C;
    public long[] D;
    public int[] E;
    public int[] F;
    public int[] G;
    public int[] H;
    public int[] I;

    /* renamed from: J */
    public long f224680J;
    public long K;
    public long L;
    public boolean M;
    public long[] N;
    public long[] O;
    public byte[] P;
    public int Q;
    public int[] R;

    /* renamed from: w */
    public long f224681w;

    /* renamed from: x */
    public long f224682x;

    /* renamed from: y */
    public long f224683y;

    /* renamed from: z */
    public int f224684z;

    public o(int i16, long j16, int i17, long j17) {
        super(i16, j16, i17, j17);
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.f224680J = 0L;
        this.K = 0L;
        this.L = 0L;
        this.M = false;
        this.N = null;
        this.P = null;
        this.Q = 0;
        new HashMap();
    }

    public final int b(int i16) {
        int i17 = 0;
        while (true) {
            int[] iArr = this.R;
            if (i17 >= iArr.length) {
                return 0;
            }
            if (i16 <= iArr[i17]) {
                return i17;
            }
            i17++;
        }
    }

    public final long c(int i16) {
        if (this.E != null) {
            return r0[i16];
        }
        long[] jArr = this.O;
        if (jArr != null) {
            return jArr[i16];
        }
        return 0L;
    }

    public final Pair d(int i16) {
        if (this.R == null) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            e();
            m2.j("MicroMsg.StblAtom", "createChunkTable cost:%sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
        long[] jArr = this.D;
        if (i16 >= jArr.length) {
            return null;
        }
        int i17 = (int) jArr[i16];
        if (i17 < 0) {
            m2.e("MicroMsg.StblAtom", "calcSampleBeginEndId %s not found in timeTable", Integer.valueOf(i16));
            return null;
        }
        int iB = b(i17);
        return new Pair(Integer.valueOf(this.R[iB >= 1 ? iB - 1 : 0] + 1), Integer.valueOf(i17));
    }

    public final void e() {
        int[] iArr = this.E;
        int i16 = 1;
        int length = (iArr != null ? iArr.length : this.O.length) - 1;
        int length2 = this.H.length;
        for (int i17 = 1; i17 < length2; i17++) {
            int[] iArr2 = this.H;
            int i18 = i17 - 1;
            iArr2[i18] = iArr2[i17] - iArr2[i18];
        }
        int[] iArr3 = this.H;
        int i19 = length2 - 1;
        iArr3[i19] = (length - iArr3[i19]) + 1;
        int[] iArr4 = new int[length + 1];
        this.R = iArr4;
        iArr4[0] = 0;
        for (int i26 = 0; i26 < length2; i26++) {
            int i27 = this.H[i26];
            int i28 = this.I[i26];
            for (int i29 = 0; i29 < i27; i29++) {
                int[] iArr5 = this.R;
                iArr5[i16] = iArr5[i16 - 1] + i28;
                i16++;
            }
        }
        m2.j("MicroMsg.StblAtom", "create chunkTable size:%s", Integer.valueOf(this.R.length));
    }

    public final long f(RandomAccessFile randomAccessFile, int i16) throws IOException {
        if (!c.h(randomAccessFile, 4)) {
            return -1L;
        }
        byte[] bArr = new byte[8];
        if (randomAccessFile.read(bArr, 0, 4) < 4) {
            m2.s("MicroMsg.StblAtom", "co64 read entry count error", null);
            return -1L;
        }
        int iE = c.e(bArr, 0);
        long j16 = iE * 8;
        if (j16 <= 0 || j16 > i16 - 16) {
            m2.s("MicroMsg.StblAtom", "stco error entryCount : " + iE, null);
            return -1L;
        }
        int i17 = 1;
        this.O = new long[iE + 1];
        int i18 = randomAccessFile.read(bArr);
        long j17 = 0;
        while (i18 >= 8) {
            j17 += i18;
            int i19 = i17 + 1;
            this.O[i17] = c.f(bArr, 0);
            if (j17 >= j16) {
                break;
            }
            i18 = randomAccessFile.read(bArr);
            i17 = i19;
        }
        return j17 + 8;
    }

    public final long g(RandomAccessFile randomAccessFile, int i16) throws IOException {
        if (!c.h(randomAccessFile, 4)) {
            return -1L;
        }
        byte[] bArr = new byte[4];
        if (randomAccessFile.read(bArr, 0, 4) < 4) {
            m2.s("MicroMsg.StblAtom", "stco read entry count error", null);
            return -1L;
        }
        int iE = c.e(bArr, 0);
        long j16 = iE * 4;
        long j17 = 0;
        if (j16 <= 0 || j16 > i16 - 16) {
            m2.s("MicroMsg.StblAtom", "stco error entryCount : " + iE, null);
            return -1L;
        }
        int i17 = 1;
        this.E = new int[iE + 1];
        int i18 = randomAccessFile.read(bArr);
        while (i18 >= 4) {
            j17 += i18;
            int i19 = i17 + 1;
            this.E[i17] = c.e(bArr, 0);
            if (j17 >= j16) {
                break;
            }
            i18 = randomAccessFile.read(bArr);
            i17 = i19;
        }
        return j17 + 8;
    }

    public final long h(RandomAccessFile randomAccessFile, int i16) throws IOException {
        if (!c.h(randomAccessFile, 4)) {
            return -1L;
        }
        byte[] bArr = new byte[12];
        if (randomAccessFile.read(bArr, 0, 4) < 4) {
            m2.s("MicroMsg.StblAtom", "stsc read entry count error", null);
            return -1L;
        }
        int iE = c.e(bArr, 0);
        long j16 = iE * 12;
        if (j16 <= i16 - 16) {
            long j17 = 0;
            if (j16 > 0) {
                this.H = new int[iE];
                this.I = new int[iE];
                int i17 = randomAccessFile.read(bArr);
                int i18 = 0;
                while (i17 >= 12) {
                    j17 += i17;
                    this.H[i18] = c.e(bArr, 0);
                    this.I[i18] = c.e(bArr, 4);
                    i18++;
                    if (j17 >= j16) {
                        break;
                    }
                    i17 = randomAccessFile.read(bArr);
                }
                return j17 + 8;
            }
        }
        m2.s("MicroMsg.StblAtom", "stsc error entryCount : " + iE, null);
        return -1L;
    }

    public final long i(RandomAccessFile randomAccessFile, int i16) throws IOException {
        if (!c.h(randomAccessFile, 4)) {
            return -1L;
        }
        byte[] bArr = new byte[4];
        if (randomAccessFile.read(bArr, 0, 4) < 4) {
            m2.s("MicroMsg.StblAtom", "stss rread entry count error", null);
            return -1L;
        }
        int iE = c.e(bArr, 0);
        long j16 = iE * 4;
        long j17 = 0;
        if (j16 <= 0 || j16 > i16 - 16) {
            m2.s("MicroMsg.StblAtom", "stss error entryCount : " + iE, null);
            return -1L;
        }
        this.G = new int[iE];
        int i17 = randomAccessFile.read(bArr);
        int i18 = 0;
        while (i17 >= 4) {
            j17 += i17;
            int i19 = i18 + 1;
            this.G[i18] = c.e(bArr, 0);
            if (j17 >= j16) {
                break;
            }
            i17 = randomAccessFile.read(bArr);
            i18 = i19;
        }
        m2.j("MicroMsg.StblAtom", "handleStssAtom, stssSampleId.size:%s", Integer.valueOf(this.G.length));
        return j17 + 8;
    }

    public final long j(RandomAccessFile randomAccessFile, int i16) throws IOException {
        int i17;
        int i18;
        int i19;
        int i26;
        int i27 = 4;
        if (!c.h(randomAccessFile, 4)) {
            return -1L;
        }
        int i28 = 8;
        byte[] bArr = new byte[8];
        int i29 = 0;
        if (randomAccessFile.read(bArr, 0, 4) < 4) {
            m2.s("MicroMsg.StblAtom", "stts read entry count error", null);
            return -1L;
        }
        int iE = c.e(bArr, 0);
        long j16 = iE * 8;
        if (j16 > i16 - 16 || j16 <= 0) {
            m2.s("MicroMsg.StblAtom", "stts error entryCount : " + iE, null);
            return -1L;
        }
        long[] jArr = new long[((int) (this.f224682x / this.f224681w)) + 2];
        this.D = jArr;
        Arrays.fill(jArr, -1L);
        this.D[0] = 1;
        int i36 = randomAccessFile.read(bArr);
        int i37 = 1;
        int i38 = 0;
        int i39 = 0;
        long j17 = 0;
        while (i36 >= i28) {
            j17 += i36;
            int iE2 = c.e(bArr, i29);
            int iE3 = c.e(bArr, i27);
            long[] jArr2 = new long[iE2];
            this.N = jArr2;
            Arrays.fill(jArr2, 0L);
            int i46 = i29;
            while (i46 < iE2) {
                n nVar = new n();
                long j18 = iE3;
                nVar.f224678d = j18;
                if (i46 == 0) {
                    i18 = iE2;
                    i17 = 0;
                } else {
                    i17 = i46 - 1;
                    i18 = iE2;
                }
                long[] jArr3 = this.N;
                jArr3[i46] = jArr3[i17] + j18;
                ((ArrayList) this.A).add(nVar);
                int i47 = i39 + iE3;
                i38++;
                while (true) {
                    long j19 = i47;
                    int i48 = iE3;
                    long j26 = this.f224681w;
                    if (j19 < j26) {
                        i19 = i48;
                        i26 = i47;
                        break;
                    }
                    i19 = i48;
                    long[] jArr4 = this.D;
                    i26 = i47;
                    if (i37 >= jArr4.length) {
                        break;
                    }
                    i47 = (int) (j19 - j26);
                    jArr4[i37] = i38;
                    i37++;
                    iE3 = i19;
                }
                i46++;
                iE3 = i19;
                iE2 = i18;
                i39 = i26;
            }
            if (j17 >= j16) {
                break;
            }
            i36 = randomAccessFile.read(bArr);
            i27 = 4;
            i28 = 8;
            i29 = 0;
        }
        long[] jArr5 = this.D;
        if (i37 < jArr5.length) {
            jArr5[i37] = i38;
        }
        return j17 + 8;
    }

    public boolean k(RandomAccessFile randomAccessFile, int i16, int i17) {
        int[] iArr;
        long[] jArr;
        int i18;
        int i19;
        long j16;
        int i26 = 0;
        if (i17 < i16) {
            return false;
        }
        m2.j("MicroMsg.StblAtom", "incrementCreateTimeTable, startSecond:%s, endSecond:%s, timeTable.length:%s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(this.D.length));
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.R == null) {
            e();
            m2.j("MicroMsg.StblAtom", "createChunkTable cost:%sms", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        }
        if (i16 > 0) {
            long jElapsedRealtime2 = SystemClock.elapsedRealtime();
            long jL = l(randomAccessFile, null, i16, i17);
            m2.j("MicroMsg.StblAtom", "incrementCreateTimeTable, incrementParseStsz ret:%s, cost:%sms", Long.valueOf(jL), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
            if (jL < 0) {
                return false;
            }
        }
        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
        int iMin = Math.min(i16, this.D.length - 1);
        int iMin2 = Math.min(i17, this.D.length - 1);
        Pair pairD = d(i16);
        Pair pairD2 = d(i17);
        m2.j("MicroMsg.StblAtom", "incrementCreateTimeTable, start:%s, end:%s, startSampleIdRange:%s, endSampleIdRange:%s, calcSampleRangeCost:%sms, chunkTable.size:%s", Integer.valueOf(iMin), Integer.valueOf(iMin2), pairD, pairD2, Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3), Integer.valueOf(this.R.length));
        SystemClock.elapsedRealtime();
        while (iMin <= iMin2) {
            int i27 = (int) this.D[iMin];
            SystemClock.elapsedRealtime();
            int iB = b(i27);
            SystemClock.elapsedRealtime();
            int i28 = this.R[iB >= 1 ? iB - 1 : i26] + 1;
            SystemClock.elapsedRealtime();
            if (this.F.length == 1) {
                j16 = r15[i26] * (i27 - i28);
            } else {
                j16 = 0;
                while (i28 <= i27) {
                    j16 += this.F[i28];
                    i28++;
                    jElapsedRealtime = jElapsedRealtime;
                }
            }
            long j17 = jElapsedRealtime;
            SystemClock.elapsedRealtime();
            this.D[iMin] = c(iB) + j16;
            iMin++;
            jElapsedRealtime = j17;
            i26 = 0;
        }
        long j18 = jElapsedRealtime;
        SystemClock.elapsedRealtime();
        long j19 = this.D[iMin2 - 1];
        if (pairD != null && pairD2 != null) {
            int iIntValue = ((Integer) (this.f224680J == 0 ? pairD.first : pairD.second)).intValue();
            int iIntValue2 = ((Integer) pairD2.second).intValue();
            long jElapsedRealtime4 = SystemClock.elapsedRealtime();
            int length = -1;
            int length2 = -1;
            int i29 = -1;
            int i36 = -1;
            int i37 = 0;
            while (true) {
                iArr = this.G;
                if (i37 < iArr.length) {
                    if (length < 0 && iArr[i37] - 1 >= iIntValue - 1) {
                        length = i37;
                        i29 = i19;
                    }
                    if (length2 < 0 && iArr[i37] - 1 >= iIntValue2 - 1) {
                        length2 = i37;
                        i36 = i18;
                    }
                    if (length >= 0 && length2 >= 0) {
                        break;
                    }
                    i37++;
                } else {
                    break;
                }
            }
            if (length < 0) {
                m2.j("MicroMsg.StblAtom", "not found stssStart, set to last %s", Integer.valueOf(iArr.length - 1));
                int[] iArr2 = this.G;
                length = iArr2.length - 1;
                i29 = iArr2[length] - 1;
            }
            if (length2 < 0) {
                m2.j("MicroMsg.StblAtom", "not found stssEnd, set to last %s", Integer.valueOf(this.G.length - 1));
                int[] iArr3 = this.G;
                length2 = iArr3.length - 1;
                i36 = iArr3[length2] - 1;
            }
            if (i36 > iIntValue2) {
                iIntValue2 = i36;
            }
            ArrayList arrayList = (ArrayList) this.A;
            if (iIntValue2 >= arrayList.size()) {
                iIntValue2 = arrayList.size() - 1;
            }
            m2.j("MicroMsg.StblAtom", "sample id range, start:%s, end:%s, sampleList.size:%s, stssStart:%s, stssEnd:%s, stssStartSampleId:%s, stssEndSampleId:%s, lastCalcSampleTimeOffset:%s, stssSampleId.length:%s, search cost:%sms", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(arrayList.size()), Integer.valueOf(length), Integer.valueOf(length2), Integer.valueOf(i29), Integer.valueOf(i36), Integer.valueOf(this.Q), Integer.valueOf(this.G.length), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime4));
            if (iIntValue2 > iIntValue && iIntValue2 < arrayList.size() && (jArr = this.N) != null && iIntValue2 < jArr.length) {
                long jElapsedRealtime5 = SystemClock.elapsedRealtime();
                int i38 = iIntValue;
                while (i38 <= iIntValue2) {
                    n nVar = (n) arrayList.get(i38);
                    int i39 = i38 + 1;
                    nVar.f224677c = this.F[i39];
                    nVar.f224678d = (long) (((this.N[i38] * 1.0f) / this.f224681w) * 1000.0f * 1000.0f);
                    nVar.f224675a = i39;
                    i38 = i39;
                }
                m2.j("MicroMsg.StblAtom", "increment parse sampleList cost:%sms, start:%s, lastCalcSampleTimeOffset:%s, end:%s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime5), Integer.valueOf(iIntValue), Integer.valueOf(this.Q), Integer.valueOf(iIntValue2));
                this.Q = iIntValue2;
                long jElapsedRealtime6 = SystemClock.elapsedRealtime();
                int[] iArr4 = this.G;
                List list = this.B;
                if (iArr4 == null) {
                    while (iIntValue <= iIntValue2) {
                        if (this.C[iIntValue] == null) {
                            n nVar2 = (n) arrayList.get(iIntValue);
                            nVar2.f224679e = 1;
                            Pair pair = new Pair(Integer.valueOf(iIntValue), Long.valueOf(nVar2.f224678d));
                            ((ArrayList) list).size();
                            this.C[iIntValue] = pair;
                        }
                        iIntValue++;
                    }
                } else {
                    m2.j("MicroMsg.StblAtom", "increment parse stssList from sampleId, stssStart:%s, stssEnd:%s", Integer.valueOf(length), Integer.valueOf(length2));
                    if (length2 >= length) {
                        while (length <= length2) {
                            if (this.C[length] == null) {
                                n nVar3 = (n) arrayList.get(this.G[length] - 1);
                                nVar3.f224679e = 1;
                                Pair pair2 = new Pair(Integer.valueOf(this.G[length] - 1), Long.valueOf(nVar3.f224678d));
                                ((ArrayList) list).size();
                                this.C[length] = pair2;
                            }
                            length++;
                        }
                    }
                }
                m2.j("MicroMsg.StblAtom", "increment parse stssList cost:%sms, size:%s", Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime6), Integer.valueOf(((ArrayList) list).size()));
            }
        }
        m2.j("MicroMsg.StblAtom", "incrementCreateTimeTable cost:%sms", Long.valueOf(SystemClock.elapsedRealtime() - j18));
        return true;
    }

    public final long l(RandomAccessFile randomAccessFile, byte[] bArr, int i16, int i17) {
        Pair pairD = d(i16);
        Pair pairD2 = d(i17);
        if (pairD == null || pairD2 == null) {
            return 0L;
        }
        int iIntValue = ((Integer) (this.f224680J == 0 ? pairD.first : pairD.second)).intValue();
        int iIntValue2 = ((Integer) pairD2.second).intValue();
        m2.j("MicroMsg.StblAtom", "incrementParseStsz, startSampleId:%s, endSampleId:%s, sampleSizeTable.size:%s, startRange:%s, endRange:%s, stszLazyStartPos:%s", Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(this.F.length), pairD, pairD2, Long.valueOf(this.K));
        if (iIntValue > iIntValue2) {
            return -1L;
        }
        int[] iArr = this.F;
        if (iIntValue > iArr.length || iIntValue2 > iArr.length || this.K < 0 || this.P == null) {
            return -1L;
        }
        int i18 = (iIntValue - 1) * 4;
        while (true) {
            byte[] bArr2 = this.P;
            if (i18 >= bArr2.length || iIntValue > iIntValue2) {
                break;
            }
            this.F[iIntValue] = c.e(bArr2, i18);
            iIntValue++;
            if (0 >= this.L) {
                break;
            }
            i18 += 4;
        }
        m2.j("MicroMsg.StblAtom", "incrementParseStsz finish, filePos:%s, offset:%s, sampleSizeTableData.length:%s", Long.valueOf(randomAccessFile.getFilePointer()), Integer.valueOf(i18), Integer.valueOf(this.P.length));
        return 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0236 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m(java.io.RandomAccessFile r33) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 982
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ez0.o.m(java.io.RandomAccessFile):void");
    }
}
