package ql3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes11.dex */
public enum f implements c {
    INSTANCE;


    /* renamed from: d, reason: collision with root package name */
    public c f338031d = new e(null);

    f() {
    }

    public static Object u(int i16, int[] iArr, int i17, int i18) {
        if (iArr == null || iArr.length < 1 || i18 <= i17 || i18 > 255 || iArr.length != i18 - i17) {
            return null;
        }
        int i19 = 0;
        if (i16 <= iArr[0]) {
            return Integer.valueOf(i17);
        }
        while (i19 < iArr.length - 1) {
            int i26 = iArr[i19];
            int i27 = i19 + 1;
            int i28 = iArr[i27];
            if (i26 >= i28) {
                return null;
            }
            if (i16 > i26 && i16 <= i28) {
                return Integer.valueOf(i17 + 1 + i19);
            }
            i19 = i27;
        }
        return Integer.valueOf(i18);
    }

    public static Object w(int i16, int[] iArr, Object[] objArr) {
        if (iArr == null || iArr.length < 1 || objArr == null || iArr.length + 1 != objArr.length) {
            return null;
        }
        int i17 = 0;
        if (i16 <= iArr[0]) {
            return objArr[0];
        }
        while (i17 < iArr.length - 1) {
            int i18 = iArr[i17];
            i17++;
            int i19 = iArr[i17];
            if (i18 >= i19) {
                return null;
            }
            if (i16 > i18 && i16 <= i19) {
                return objArr[i17];
            }
        }
        return objArr[objArr.length - 1];
    }

    @Override // ql3.c
    public void a(int i16) {
        this.f338031d.a(i16);
    }

    @Override // ql3.c
    public void b(ArrayList arrayList, boolean z16) {
        this.f338031d.b(arrayList, z16);
    }

    @Override // ql3.c
    public void c(int i16, Object... objArr) {
        this.f338031d.c(i16, objArr);
    }

    @Override // ql3.c
    public void d(int i16, int i17, String str, boolean z16, boolean z17, boolean z18) {
        this.f338031d.d(i16, i17, str, z16, z17, z18);
    }

    @Override // ql3.c
    public void e(int i16, String str, boolean z16, boolean z17) {
        this.f338031d.e(i16, str, z16, z17);
    }

    @Override // ql3.c
    public void g(int i16, boolean z16, boolean z17, boolean z18, Object... objArr) {
        this.f338031d.g(i16, z16, z17, z18, objArr);
    }

    @Override // ql3.c
    public boolean h(int i16, String str) {
        return this.f338031d.h(i16, str);
    }

    @Override // ql3.c
    public void i(String str, String str2, Map map) {
        this.f338031d.i(str, str2, map);
    }

    @Override // ql3.c
    public void idkeyStat(long j16, long j17, long j18, boolean z16) {
        this.f338031d.idkeyStat(j16, j17, j18, z16);
    }

    @Override // ql3.c
    public void j(ArrayList arrayList, boolean z16, boolean z17) {
        this.f338031d.j(arrayList, z16, z17);
    }

    @Override // ql3.c
    public void k(int i16, int i17, int i18, int i19, int i26, int i27, boolean z16) {
        this.f338031d.k(i16, i17, i18, i19, i26, i27, z16);
    }

    @Override // ql3.c
    public void kvStat(int i16, String str) {
        this.f338031d.kvStat(i16, str);
    }

    @Override // ql3.c
    public void l(int i16, List list) {
        this.f338031d.l(i16, list);
    }

    @Override // ql3.c
    public void m(int i16, int i17, int i18, int i19, boolean z16) {
        this.f338031d.m(i16, i17, i18, i19, z16);
    }

    @Override // ql3.c
    public void n(int i16, int i17, String str, boolean z16, boolean z17) {
        this.f338031d.n(i16, i17, str, z16, z17);
    }

    @Override // ql3.c
    public void o() {
        this.f338031d.o();
    }

    @Override // ql3.c
    public void p(int i16, String str, boolean z16, boolean z17, boolean z18) {
        this.f338031d.p(i16, str, z16, z17, z18);
    }

    @Override // ql3.c
    public void q(int i16, boolean z16, boolean z17, Object... objArr) {
        this.f338031d.q(i16, z16, z17, objArr);
    }

    public String r(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            m2.s("MicroMsg.ReportService", "vals is null, use '' as value", null);
            return "";
        }
        if (objArr.length == 1) {
            return String.valueOf(objArr[0]);
        }
        StringBuilder sb6 = new StringBuilder();
        int length = objArr.length - 1;
        for (int i16 = 0; i16 < length; i16++) {
            sb6.append(String.valueOf(objArr[i16]).replace(',', ' '));
            sb6.append(',');
        }
        sb6.append(String.valueOf(objArr[length]));
        return sb6.toString();
    }

    public void s(int i16, int i17) {
        t(i16, i17, 1L);
    }

    public void t(long j16, long j17, long j18) {
        idkeyStat(j16, j17, j18, false);
    }
}
