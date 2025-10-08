package io1;

import com.tencent.mm.vfs.k6;
import com.tencent.mm.vfs.l6;
import com.tencent.mm.vfs.x1;
import java.util.Set;

/* loaded from: classes10.dex */
public final class z implements x, l6 {

    /* renamed from: a, reason: collision with root package name */
    public int f271697a;

    /* renamed from: b, reason: collision with root package name */
    public long f271698b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Set f271699c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Set f271700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Set f271701e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Set f271702f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Set f271703g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Set f271704h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ byte[] f271705i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f271706j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long[] f271707k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ w f271708l;

    public z(Set set, Set set2, Set set3, Set set4, Set set5, Set set6, byte[] bArr, long j16, long[] jArr, w wVar) {
        this.f271699c = set;
        this.f271700d = set2;
        this.f271701e = set3;
        this.f271702f = set4;
        this.f271703g = set5;
        this.f271704h = set6;
        this.f271705i = bArr;
        this.f271706j = j16;
        this.f271707k = jArr;
        this.f271708l = wVar;
    }

    @Override // io1.x
    public void a(boolean z16) {
        w wVar = this.f271708l;
        if (wVar != null) {
            wVar.b(z16, this.f271698b, this.f271697a);
        }
    }

    @Override // io1.x
    public void b(k6 entry) {
        w wVar;
        kotlin.jvm.internal.o.g(entry, "entry");
        x1 x1Var = entry.f199720c;
        boolean z16 = x1Var.f199922f;
        int i16 = entry.f199718a;
        int iA = c0.a(i16, z16);
        int i17 = i16 & 4095;
        if (i17 >= 21) {
            i17 = 0;
        }
        byte b16 = this.f271705i[i17];
        boolean z17 = (i16 & 16384) != 0;
        entry.toString();
        if (b16 <= 1 || x1Var.f199921e <= this.f271706j) {
            long[] jArr = this.f271707k;
            String str = entry.f199719b;
            if (str != null) {
                String relPath = x1Var.f199917a;
                kotlin.jvm.internal.o.f(relPath, "relPath");
                if ((relPath.length() == 0) || this.f271699c.contains(str)) {
                    return;
                }
                if (this.f271700d.contains(str) && !z17) {
                    return;
                }
                if (this.f271701e.contains(str) && z17) {
                    return;
                }
                if (this.f271702f.contains(str) || ((this.f271703g.contains(str) && !z17) || (this.f271704h.contains(str) && z17))) {
                    entry.toString();
                    x1Var.b(false);
                    this.f271697a++;
                    long j16 = this.f271698b;
                    long j17 = x1Var.f199920d;
                    this.f271698b = j16 + j17;
                    jArr[i17] = jArr[i17] + j17;
                    return;
                }
            }
            if (iA >= b16) {
                entry.toString();
                x1Var.b(false);
                int i18 = this.f271697a + 1;
                this.f271697a = i18;
                long j18 = this.f271698b;
                long j19 = x1Var.f199920d;
                long j26 = j18 + j19;
                this.f271698b = j26;
                jArr[i17] = jArr[i17] + j19;
                if ((i18 & 64) != 0 || (wVar = this.f271708l) == null) {
                    return;
                }
                wVar.a(i18, j26);
            }
        }
    }

    @Override // com.tencent.mm.vfs.l6
    public boolean c(int i16, String str, x1 entry) {
        kotlin.jvm.internal.o.g(entry, "entry");
        if (str == null) {
            return true;
        }
        boolean z16 = (i16 & 16384) != 0;
        if (this.f271699c.contains(str)) {
            return false;
        }
        if (this.f271700d.contains(str) && !z16) {
            return false;
        }
        if (this.f271701e.contains(str) && z16) {
            return false;
        }
        if (this.f271702f.contains(str)) {
            return true;
        }
        if (this.f271703g.contains(str) && !z16) {
            return true;
        }
        if (this.f271704h.contains(str) && z16) {
            return true;
        }
        int iA = c0.a(i16, false);
        int i17 = i16 & 4095;
        if (i17 >= 21) {
            i17 = 0;
        }
        return iA >= this.f271705i[i17];
    }
}
