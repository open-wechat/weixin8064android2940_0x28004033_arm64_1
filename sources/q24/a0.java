package q24;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import nt0.n8;
import rg0.j1;

/* loaded from: classes7.dex */
public class a0 implements u0 {

    /* renamed from: q */
    public static int f332662q;

    /* renamed from: d */
    public final Queue f332663d = new LinkedList();

    /* renamed from: e */
    public final Queue f332664e = new LinkedList();

    /* renamed from: f */
    public final Map f332665f = new HashMap();

    /* renamed from: g */
    public boolean f332666g = false;

    /* renamed from: h */
    public boolean f332667h = false;

    /* renamed from: i */
    public boolean f332668i = false;

    /* renamed from: m */
    public int f332669m = 0;

    /* renamed from: n */
    public long f332670n = 0;

    /* renamed from: o */
    public final eo.j f332671o = new eo.j();

    /* renamed from: p */
    public final e4 f332672p = new e4(j1.e().a(), (d4) new z(this), false);

    public a0() {
        n8.e().a(329, this);
    }

    /* JADX WARN: Removed duplicated region for block: B:204:0x0216  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(q24.a0 r21) {
        /*
            Method dump skipped, instructions count: 646
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: q24.a0.a(q24.a0):void");
    }

    public final void b() {
        ((HashMap) this.f332665f).clear();
        ((LinkedList) this.f332663d).clear();
        ((LinkedList) this.f332664e).clear();
        this.f332667h = false;
        this.f332666g = false;
        this.f332668i = false;
        this.f332671o.a();
    }

    public void c() {
        j1.e().j(new y(this));
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        j1.e().j(new x(this, n1Var, i16, i17));
    }
}
