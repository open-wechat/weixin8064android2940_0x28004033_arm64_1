package s8;

import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.scte35.PrivateCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceInsertCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceNullCommand;
import com.google.android.exoplayer2.metadata.scte35.SpliceScheduleCommand;
import com.google.android.exoplayer2.metadata.scte35.TimeSignalCommand;
import j9.a0;
import j9.o;
import j9.p;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes15.dex */
public final class b implements p8.b {

    /* renamed from: a, reason: collision with root package name */
    public final p f353723a = new p();

    /* renamed from: b, reason: collision with root package name */
    public final o f353724b = new o();

    /* renamed from: c, reason: collision with root package name */
    public a0 f353725c;

    @Override // p8.b
    public Metadata a(p8.e eVar) {
        Metadata.Entry spliceNullCommand;
        long j16;
        ArrayList arrayList;
        long j17;
        long j18;
        boolean z16;
        boolean z17;
        boolean z18;
        int iR;
        int iM;
        int iM2;
        long jN;
        boolean z19;
        List list;
        long j19;
        long j26;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        int i16;
        int i17;
        int iM3;
        boolean z36;
        a0 a0Var = this.f353725c;
        if (a0Var == null || eVar.f325684i != a0Var.c()) {
            a0 a0Var2 = new a0(eVar.f219618g);
            this.f353725c = a0Var2;
            a0Var2.a(eVar.f219618g - eVar.f325684i);
        }
        ByteBuffer byteBuffer = eVar.f219617f;
        byte[] bArrArray = byteBuffer.array();
        int iLimit = byteBuffer.limit();
        p pVar = this.f353723a;
        pVar.u(bArrArray, iLimit);
        o oVar = this.f353724b;
        oVar.f278617a = bArrArray;
        oVar.f278618b = 0;
        oVar.f278619c = 0;
        oVar.f278620d = iLimit;
        oVar.f(39);
        long jD = (oVar.d(1) << 32) | oVar.d(32);
        oVar.f(20);
        int iD = oVar.d(12);
        int iD2 = oVar.d(8);
        pVar.x(14);
        if (iD2 == 0) {
            spliceNullCommand = new SpliceNullCommand();
        } else if (iD2 != 255) {
            long j27 = 128;
            long jN2 = -9223372036854775807L;
            if (iD2 == 4) {
                int iM4 = pVar.m();
                ArrayList arrayList2 = new ArrayList(iM4);
                int i18 = 0;
                while (i18 < iM4) {
                    long jN3 = pVar.n();
                    boolean z37 = (pVar.m() & 128) != 0;
                    ArrayList arrayList3 = new ArrayList();
                    if (z37) {
                        j16 = j27;
                        arrayList = arrayList3;
                        j17 = -9223372036854775807L;
                        j18 = -9223372036854775807L;
                        z16 = false;
                        z17 = false;
                        z18 = false;
                        iR = 0;
                        iM = 0;
                        iM2 = 0;
                    } else {
                        int iM5 = pVar.m();
                        boolean z38 = (iM5 & 128) != 0;
                        boolean z39 = (iM5 & 64) != 0;
                        boolean z46 = (iM5 & 32) != 0;
                        long jN4 = z39 ? pVar.n() : -9223372036854775807L;
                        if (!z39) {
                            int iM6 = pVar.m();
                            ArrayList arrayList4 = new ArrayList(iM6);
                            for (int i19 = 0; i19 < iM6; i19++) {
                                arrayList4.add(new g(pVar.m(), pVar.n()));
                            }
                            arrayList3 = arrayList4;
                        }
                        if (z46) {
                            long jM = pVar.m();
                            j16 = 128;
                            z19 = (jM & 128) != 0;
                            jN = pVar.n() | ((jM & 1) << 32);
                        } else {
                            j16 = 128;
                            jN = -9223372036854775807L;
                            z19 = false;
                        }
                        z18 = z19;
                        arrayList = arrayList3;
                        z16 = z38;
                        z17 = z39;
                        j17 = jN4;
                        j18 = jN;
                        iR = pVar.r();
                        iM = pVar.m();
                        iM2 = pVar.m();
                    }
                    arrayList2.add(new h(jN3, z37, z16, z17, arrayList, j17, z18, j18, iR, iM, iM2));
                    i18++;
                    j27 = j16;
                }
                spliceNullCommand = new SpliceScheduleCommand(arrayList2);
            } else if (iD2 == 5) {
                a0 a0Var3 = this.f353725c;
                long jN5 = pVar.n();
                boolean z47 = (pVar.m() & 128) != 0;
                List listEmptyList = Collections.emptyList();
                if (z47) {
                    list = listEmptyList;
                    j19 = -9223372036854775807L;
                    j26 = -9223372036854775807L;
                    z26 = false;
                    z27 = false;
                    z28 = false;
                    z29 = false;
                    i16 = 0;
                    i17 = 0;
                    iM3 = 0;
                } else {
                    int iM7 = pVar.m();
                    boolean z48 = (iM7 & 128) != 0;
                    boolean z49 = (iM7 & 64) != 0;
                    boolean z56 = (iM7 & 32) != 0;
                    boolean z57 = (iM7 & 16) != 0;
                    long jA = (!z49 || z57) ? -9223372036854775807L : TimeSignalCommand.a(pVar, jD);
                    if (!z49) {
                        int iM8 = pVar.m();
                        ArrayList arrayList5 = new ArrayList(iM8);
                        for (int i26 = 0; i26 < iM8; i26++) {
                            int iM9 = pVar.m();
                            long jA2 = !z57 ? TimeSignalCommand.a(pVar, jD) : -9223372036854775807L;
                            arrayList5.add(new d(iM9, jA2, a0Var3.b(jA2)));
                        }
                        listEmptyList = arrayList5;
                    }
                    if (z56) {
                        long jM2 = pVar.m();
                        z36 = (jM2 & 128) != 0;
                        jN2 = ((jM2 & 1) << 32) | pVar.n();
                    } else {
                        z36 = false;
                    }
                    int iR2 = pVar.r();
                    int iM10 = pVar.m();
                    z26 = z48;
                    z29 = z36;
                    iM3 = pVar.m();
                    list = listEmptyList;
                    i16 = iR2;
                    i17 = iM10;
                    j26 = jN2;
                    j19 = jA;
                    z28 = z57;
                    z27 = z49;
                }
                spliceNullCommand = new SpliceInsertCommand(jN5, z47, z26, z27, z28, j19, a0Var3.b(j19), list, z29, j26, i16, i17, iM3);
            } else if (iD2 != 6) {
                spliceNullCommand = null;
            } else {
                a0 a0Var4 = this.f353725c;
                long jA3 = TimeSignalCommand.a(pVar, jD);
                spliceNullCommand = new TimeSignalCommand(jA3, a0Var4.b(jA3));
            }
        } else {
            long jN6 = pVar.n();
            int i27 = iD - 4;
            byte[] bArr = new byte[i27];
            pVar.b(bArr, 0, i27);
            spliceNullCommand = new PrivateCommand(jN6, bArr, jD);
        }
        return spliceNullCommand == null ? new Metadata(new Metadata.Entry[0]) : new Metadata(spliceNullCommand);
    }
}
