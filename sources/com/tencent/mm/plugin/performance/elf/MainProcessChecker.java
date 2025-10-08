package com.tencent.mm.plugin.performance.elf;

import android.os.Debug;
import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.n8;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import oe3.g;
import oe3.h;
import oe3.o;
import ql3.f;
import rd5.t0;

/* loaded from: classes11.dex */
public class MainProcessChecker extends AbstractProcessChecker {
    public static final long[] F = {0, 86400000};
    public static String G = "";
    public long B;

    /* renamed from: v */
    public long f144186v;

    /* renamed from: w */
    public long f144187w;

    /* renamed from: x */
    public long f144188x;

    /* renamed from: y */
    public long f144189y;

    /* renamed from: z */
    public long f144190z;

    /* renamed from: k */
    public long f144175k = 1048576;

    /* renamed from: l */
    public long f144176l = 6000;

    /* renamed from: m */
    public final long f144177m = 734003200;

    /* renamed from: n */
    public long f144178n = 734003200;

    /* renamed from: o */
    public final int f144179o = 92;

    /* renamed from: p */
    public float f144180p = 92 * 0.01f;

    /* renamed from: q */
    public final int f144181q = 85;

    /* renamed from: r */
    public float f144182r = 85 * 0.01f;

    /* renamed from: s */
    public boolean f144183s = false;

    /* renamed from: t */
    public boolean f144184t = true;

    /* renamed from: u */
    public boolean f144185u = false;
    public int A = 1;
    public final StringBuilder C = new StringBuilder();
    public boolean D = false;
    public long E = 0;

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public long a() {
        return this.B;
    }

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public String c() {
        StringBuilder sb6 = new StringBuilder(this.C);
        sb6.append(super.c());
        HashMap map = new HashMap();
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        Thread[] threadArr = new Thread[threadGroup.activeCount() * 2];
        int iEnumerate = threadGroup.enumerate(threadArr);
        int i16 = 0;
        for (int i17 = 0; i17 < iEnumerate; i17++) {
            String name = threadArr[i17].getName();
            if (!x8.K0(name)) {
                String strReplaceAll = name.replaceAll("-?[0-9]\\d*", "?");
                if (map.containsKey(strReplaceAll)) {
                    map.put(strReplaceAll, Integer.valueOf(((Integer) map.get(strReplaceAll)).intValue() + 1));
                } else {
                    map.put(strReplaceAll, 1);
                }
                i16++;
            }
        }
        if (i16 >= 300) {
            sb6.append("threadCount:");
            sb6.append(i16);
            sb6.append("\n");
            sb6.append(map.toString());
            sb6.append("\n");
            f.INSTANCE.idkeyStat(959L, 8L, 1L, true);
        }
        return sb6.toString();
    }

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public String e() {
        return "MicroMsg.MainProcessChecker";
    }

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public boolean g() {
        return this.f144183s;
    }

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public void j(boolean z16) {
        this.f144163i = z16;
        m2.j("MicroMsg.MainProcessChecker", "[onAppForeground] isForeground:%s", Boolean.valueOf(z16));
        if (z16) {
            return;
        }
        this.E = SystemClock.uptimeMillis();
    }

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public void k(int i16, int i17) {
        m2.s(e(), "[onCallUp] %s -> %s", Integer.valueOf(i17), Integer.valueOf(i16));
        if (a3.q()) {
            f.INSTANCE.idkeyStat(959L, 1L, 1L, true);
            q3 q3Var = this.f144155a;
            if (q3Var == null || q3Var.isQuit()) {
                this.f144155a = new q3("ProcessChecker");
            }
            this.f144155a.postDelayed(new h(this), 30000L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00f9 A[Catch: all -> 0x01bf, TryCatch #0 {all -> 0x01bf, blocks: (B:79:0x0025, B:81:0x0029, B:82:0x0030, B:85:0x0036, B:88:0x0042, B:89:0x004e, B:91:0x0052, B:92:0x005f, B:97:0x006f, B:98:0x0084, B:100:0x00af, B:105:0x00ba, B:106:0x00d6, B:108:0x00da, B:110:0x00de, B:115:0x00ed, B:116:0x00f9, B:118:0x00ff, B:121:0x010e, B:123:0x0117, B:126:0x0120, B:129:0x012f, B:134:0x015a, B:135:0x016a, B:137:0x016e, B:142:0x0197, B:145:0x01b1), top: B:151:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:135:0x016a A[Catch: all -> 0x01bf, TryCatch #0 {all -> 0x01bf, blocks: (B:79:0x0025, B:81:0x0029, B:82:0x0030, B:85:0x0036, B:88:0x0042, B:89:0x004e, B:91:0x0052, B:92:0x005f, B:97:0x006f, B:98:0x0084, B:100:0x00af, B:105:0x00ba, B:106:0x00d6, B:108:0x00da, B:110:0x00de, B:115:0x00ed, B:116:0x00f9, B:118:0x00ff, B:121:0x010e, B:123:0x0117, B:126:0x0120, B:129:0x012f, B:134:0x015a, B:135:0x016a, B:137:0x016e, B:142:0x0197, B:145:0x01b1), top: B:151:0x0025 }] */
    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean l(long r18, long r20) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.performance.elf.MainProcessChecker.l(long, long):boolean");
    }

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public void m() {
        m2.j(e(), "onScreenOff enable:%s", Boolean.valueOf(this.f144183s));
        if (this.f144183s) {
            o oVar = o.f319191c;
            if (this.D || h() || AbstractProcessChecker.f() < 3.99431958528E9d) {
                return;
            }
            ((t0) t0.f344539d).k(new g(this), TimeUnit.MINUTES.toMillis(1L), "TAG_KILLING_DELAY");
        }
    }

    @Override // com.tencent.mm.plugin.performance.elf.AbstractProcessChecker
    public void n() {
        ((t0) t0.f344539d).A("TAG_KILLING_DELAY");
    }

    public final boolean p() {
        boolean z16;
        float fMaxMemory = (Runtime.getRuntime().totalMemory() * 1.0f) / Runtime.getRuntime().maxMemory();
        m2.j(e(), "[isOverMemory] java[%s:%s]", Float.valueOf(fMaxMemory), Float.valueOf(this.f144182r));
        if (fMaxMemory >= this.f144182r) {
            this.A |= 64;
            z16 = true;
        } else {
            z16 = false;
        }
        if (!this.D) {
            float f16 = (AbstractProcessChecker.f() * 1.0f) / 4.2949673E9f;
            m2.j(e(), "[isOverMemory] vm[%s:%s]", Float.valueOf(f16), Float.valueOf(this.f144180p));
            if (f16 >= this.f144180p) {
                this.A |= 256;
                z16 = true;
            }
        }
        long nativeHeapAllocatedSize = Debug.getNativeHeapAllocatedSize();
        if (nativeHeapAllocatedSize <= 0) {
            m2.s("MicroMsg.MainProcessChecker", "fallback: native AllocatedSize = 0", null);
            nativeHeapAllocatedSize = Debug.getNativeHeapSize() - Debug.getNativeHeapFreeSize();
        }
        m2.s(e(), "[isOverMemory] native[%s:%s]", Long.valueOf(nativeHeapAllocatedSize), Long.valueOf(this.f144178n));
        if (!(nativeHeapAllocatedSize > this.f144178n)) {
            return z16;
        }
        this.A |= 128;
        return true;
    }

    public final boolean q(int i16, int i17) {
        return (i16 & i17) > 0;
    }

    public final void r(boolean z16) {
        if (a3.q() && this.f144183s) {
            ArrayList arrayList = new ArrayList();
            if (z16) {
                IDKey iDKey = new IDKey();
                iDKey.SetID(959);
                iDKey.SetKey(0);
                iDKey.SetValue(1L);
                arrayList.add(iDKey);
                IDKey iDKey2 = new IDKey();
                iDKey2.SetID(959);
                iDKey2.SetKey(2);
                iDKey2.SetValue(1L);
                arrayList.add(iDKey2);
                if (q(this.A, 64)) {
                    IDKey iDKey3 = new IDKey();
                    iDKey3.SetID(959);
                    iDKey3.SetKey(3);
                    iDKey3.SetValue(1L);
                    arrayList.add(iDKey3);
                }
                if (q(this.A, 256)) {
                    IDKey iDKey4 = new IDKey();
                    iDKey4.SetID(959);
                    iDKey4.SetKey(4);
                    iDKey4.SetValue(1L);
                    arrayList.add(iDKey4);
                }
                if (q(this.A, 128)) {
                    IDKey iDKey5 = new IDKey();
                    iDKey5.SetID(959);
                    iDKey5.SetKey(5);
                    iDKey5.SetValue(1L);
                    arrayList.add(iDKey5);
                }
            } else {
                IDKey iDKey6 = new IDKey();
                iDKey6.SetID(959);
                iDKey6.SetValue(1L);
                arrayList.add(iDKey6);
                if (q(this.A, 8)) {
                    iDKey6.SetKey(100);
                } else if (q(this.A, 16)) {
                    iDKey6.SetKey(101);
                } else if (q(this.A, 32)) {
                    iDKey6.SetKey(102);
                } else if (q(this.A, 512)) {
                    iDKey6.SetKey(103);
                } else if (q(this.A, 1024)) {
                    iDKey6.SetKey(104);
                } else if (q(this.A, 64) || q(this.A, 128) || q(this.A, 256)) {
                    iDKey6.SetKey(105);
                } else {
                    arrayList.remove(iDKey6);
                }
            }
            IDKey iDKey7 = new IDKey();
            iDKey7.SetID(959);
            iDKey7.SetValue(1L);
            arrayList.add(iDKey7);
            if (q(this.A, 4)) {
                iDKey7.SetKey(106);
            } else {
                iDKey7.SetKey(107);
            }
            f.INSTANCE.b(arrayList, false);
        }
    }

    public final void s() {
        long j16 = n8.f182374o;
        if (j16 <= 0) {
            j16 = 0;
        }
        this.f144186v = j16;
        this.f144187w = n8.b(0L);
        long j17 = n8.f182376q;
        if (j17 <= 0) {
            j17 = 0;
        }
        this.f144188x = j17;
        long j18 = n8.f182377r;
        this.f144189y = j18 > 0 ? j18 : 0L;
        this.f144190z = AbstractProcessChecker.b();
    }
}
