package g02;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wxmm.v2helper;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import rg0.j1;
import vz1.m4;

/* loaded from: classes13.dex */
public class p0 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: m, reason: collision with root package name */
    public static final Map f234652m = new HashMap();

    /* renamed from: n, reason: collision with root package name */
    public static final Map f234653n = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public boolean f234654d = false;

    /* renamed from: e, reason: collision with root package name */
    public int f234655e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f234656f = 0;

    /* renamed from: g, reason: collision with root package name */
    public boolean f234657g = false;

    /* renamed from: h, reason: collision with root package name */
    public final Queue f234658h = new LinkedList();

    /* renamed from: i, reason: collision with root package name */
    public final e4 f234659i = new e4(j1.e().a(), (d4) new s0(this), false);

    public p0() {
        j1.d().a(v2helper.EMethodSetAgcRxOn, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x02cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0296  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(g02.p0 r16) {
        /*
            Method dump skipped, instructions count: 773
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: g02.p0.a(g02.p0):boolean");
    }

    public final void b() {
        ((LinkedList) this.f234658h).clear();
        ((HashMap) f234652m).clear();
        this.f234654d = false;
        this.f234657g = false;
        ((HashMap) f234653n).clear();
    }

    public void c() {
        j1.e().j(new r0(this));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() == 426 && (n1Var instanceof m4)) {
            m2.j("MicroMsg.Fav.FavModService", "onSceneEnd %s %s %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            j1.e().j(new q0(this, n1Var, i17, i16));
        }
    }
}
