package kw1;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import iw1.z;
import java.util.HashMap;
import rg0.j1;
import yy0.k0;
import yy0.l0;

@cv4.b
/* loaded from: classes8.dex */
public class f extends w implements uw1.m, z {

    /* renamed from: d, reason: collision with root package name */
    public uw1.l f294348d;

    /* renamed from: e, reason: collision with root package name */
    public lw1.c f294349e;

    /* renamed from: f, reason: collision with root package name */
    public lw1.c f294350f;

    /* renamed from: g, reason: collision with root package name */
    public dx1.b f294351g;

    /* renamed from: h, reason: collision with root package name */
    public yw1.a f294352h;

    /* renamed from: i, reason: collision with root package name */
    public qw1.a f294353i;

    /* renamed from: m, reason: collision with root package name */
    public rw1.a f294354m;

    /* renamed from: n, reason: collision with root package name */
    public sw1.b f294355n;

    /* renamed from: o, reason: collision with root package name */
    public final q3 f294356o = new a(this, "EdgeComputingMgr#mExecuteScriptHandler");

    /* renamed from: p, reason: collision with root package name */
    public final k2 f294357p = new b(this);

    /* JADX WARN: Removed duplicated region for block: B:341:0x0841  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00f2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void aa(kw1.f r49, boolean r50) {
        /*
            Method dump skipped, instructions count: 2483
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kw1.f.aa(kw1.f, boolean):void");
    }

    public static f fa() {
        return (f) n0.c(f.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:112:0x0245 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0250 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x039f A[PHI: r2
  0x039f: PHI (r2v8 zw1.b) = (r2v6 zw1.b), (r2v10 zw1.b) binds: [B:130:0x0273, B:252:0x039f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map da(zw1.b r34, ww1.b r35, java.util.Map r36, long r37, long r39) {
        /*
            Method dump skipped, instructions count: 1205
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kw1.f.da(zw1.b, ww1.b, java.util.Map, long, long):java.util.Map");
    }

    public void ga(long j16, ww1.b bVar, String str) {
        if (bVar == null || ym5.l.e(str)) {
            return;
        }
        sw1.b bVar2 = this.f294355n;
        String str2 = bVar.f417760a;
        bVar2.getClass();
        boolean z16 = false;
        if (!ym5.l.e(str2)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            HashMap map = (HashMap) bVar2.f359418a;
            sw1.a aVar = (sw1.a) map.get(str2);
            if (aVar == null) {
                aVar = new sw1.a(bVar2, jCurrentTimeMillis, 0);
                map.put(str2, aVar);
            }
            if (jCurrentTimeMillis - aVar.f359411a > 60000) {
                aVar.f359411a = jCurrentTimeMillis;
                aVar.f359412b = 1;
            } else {
                int i16 = aVar.f359412b + 1;
                aVar.f359412b = i16;
                if (i16 <= sw1.b.f359413b) {
                }
            }
            z16 = true;
        }
        if (!z16) {
            m2.j("EdgeComputingMgr", "[EdgeComputingMgr] onDataReceive reject handle for frequency configID : " + bVar.f417760a, null);
            return;
        }
        i.a("EdgeComputingMgr", "[EdgeComputingMgr] onDataReceive configID : " + bVar.f417760a);
        xw1.a.b(bVar.f417760a, 3, j16);
        vw1.a aVar2 = new vw1.a();
        aVar2.f387021t = str;
        aVar2.f387019r = bVar.f417760a;
        aVar2.f387020s = j16;
        q3 q3Var = this.f294356o;
        q3Var.post(new c(this, bVar, aVar2));
        q3Var.removeMessages(1004);
        q3Var.sendEmptyMessageDelayed(1004, 3000L);
        q3Var.removeMessages(1002);
        q3Var.sendEmptyMessageDelayed(1002, 3000L);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        dx1.b bVar = this.f294351g;
        k0 k0Var = bVar.f216941a;
        if (k0Var != null) {
            k0Var.A(bVar.hashCode());
        }
        k0 k0VarA = null;
        bVar.f216941a = null;
        try {
            k0VarA = l0.a(bVar.hashCode(), j1.u().h() + "Edge.db", new HashMap(), true);
        } catch (Exception e16) {
            m2.e("EdgeComputingDataStorage", "[EdgeComputingDataStorage] resetDB createDBInstance throw Exception : " + e16.getMessage(), null);
        }
        if (k0VarA != null) {
            bVar.f216941a = k0VarA;
        }
        ((lw1.a) this.f294349e).b();
        ((lw1.a) this.f294350f).b();
        if (i.h()) {
            q3 q3Var = this.f294356o;
            q3Var.removeMessages(1003);
            q3Var.sendEmptyMessageDelayed(1003, 5000L);
        }
        this.f294357p.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        dx1.b bVar = this.f294351g;
        k0 k0Var = bVar.f216941a;
        if (k0Var != null) {
            k0Var.A(bVar.hashCode());
        }
        bVar.f216941a = null;
        lw1.a aVar = (lw1.a) this.f294349e;
        nw1.f fVar = aVar.f301170a;
        if (fVar != null) {
            fVar.close();
        }
        aVar.f301170a = null;
        lw1.a aVar2 = (lw1.a) this.f294350f;
        nw1.f fVar2 = aVar2.f301170a;
        if (fVar2 != null) {
            fVar2.close();
        }
        aVar2.f301170a = null;
        this.f294357p.dead();
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        this.f294348d = new uw1.l(this);
        this.f294349e = lw1.b.a(1);
        this.f294350f = lw1.b.a(2);
        this.f294352h = new yw1.a();
        this.f294353i = new qw1.a();
        this.f294354m = new rw1.a();
        this.f294355n = new sw1.b();
        this.f294351g = new dx1.b();
    }
}
