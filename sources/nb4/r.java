package nb4;

import com.tencent.mm.plugin.vlog.model.m1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wm4.k4;

/* loaded from: classes13.dex */
public final class r {

    /* renamed from: a */
    public final boolean f309718a;

    /* renamed from: b */
    public m1 f309719b;

    /* renamed from: c */
    public k4 f309720c;

    /* renamed from: d */
    public boolean f309721d = true;

    /* renamed from: e */
    public final ArrayList f309722e = new ArrayList();

    /* renamed from: f */
    public final s f309723f = new s();

    /* renamed from: g */
    public long f309724g = 33;

    /* renamed from: h */
    public long f309725h = 16;

    /* renamed from: i */
    public long f309726i = 33;

    /* renamed from: j */
    public int f309727j;

    /* renamed from: k */
    public int f309728k;

    public r(boolean z16) {
        this.f309718a = z16;
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x013c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0102 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(java.util.ArrayList r20, java.util.ArrayList r21, int r22, long r23) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: nb4.r.a(java.util.ArrayList, java.util.ArrayList, int, long):void");
    }

    public final void b(int i16, int i17) {
        this.f309727j = i16;
        this.f309728k = i17;
        m2.j("MicroMsg.VLogScriptReader", "set target size:[" + this.f309727j + ", " + this.f309728k + ']', null);
        k4 k4Var = new k4(0, false, false, false, false, false, null, null, false, 511, null);
        this.f309720c = k4Var;
        k4Var.K(this.f309727j, this.f309728k);
        s sVar = this.f309723f;
        sVar.getClass();
        m2.j("MicroMsg.VLogScriptTexCache", "init cache, cacheTexsNum:2", null);
        for (int i18 = 0; i18 < 2; i18++) {
            sVar.f309729a[i18] = lm0.b.b(false, 11L);
            sVar.f309730b[i18] = lm0.b.b(true, 11L);
        }
    }

    public final void c(boolean z16) {
        StringBuilder sb6 = new StringBuilder("resetAllPlayers size:");
        ArrayList<b> arrayList = this.f309722e;
        sb6.append(arrayList.size());
        m2.j("MicroMsg.VLogScriptReader", sb6.toString(), null);
        for (b bVar : arrayList) {
            bVar.f();
            if (z16) {
                bVar.e();
            }
        }
    }
}
