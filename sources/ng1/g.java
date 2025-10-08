package ng1;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes14.dex */
public class g {

    /* renamed from: a */
    public int f311091a;

    /* renamed from: b */
    public int f311092b;

    /* renamed from: c */
    public int f311093c;

    /* renamed from: d */
    public int f311094d;

    /* renamed from: e */
    public int f311095e;

    /* renamed from: f */
    public int f311096f;

    /* renamed from: g */
    public int f311097g;

    public void a() {
        int i16 = this.f311091a;
        if (i16 == 0) {
            this.f311091a = 0;
            this.f311092b = 0;
            this.f311093c = 0;
            this.f311094d = 0;
            this.f311095e = 0;
            this.f311096f = 0;
            this.f311097g = 0;
            return;
        }
        String str = String.format("%d,%d,%d,%d,%d,%d,%d,%d", Integer.valueOf(i16), Integer.valueOf(this.f311092b), Integer.valueOf(this.f311093c), 0, Integer.valueOf(this.f311094d), Integer.valueOf(this.f311095e), Integer.valueOf(this.f311096f), Integer.valueOf(this.f311097g));
        m2.j("MicroMsg.BakPCReportor", "report: %s", str);
        g0.INSTANCE.kvStat(11103, str);
        this.f311091a = 0;
        this.f311092b = 0;
        this.f311093c = 0;
        this.f311094d = 0;
        this.f311095e = 0;
        this.f311096f = 0;
        this.f311097g = 0;
    }
}
