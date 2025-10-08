package vh0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a */
    public boolean f381727a;

    /* renamed from: b */
    public l f381728b = l.f381715d;

    /* renamed from: c */
    public j f381729c = j.f381708d;

    /* renamed from: d */
    public m f381730d;

    /* renamed from: e */
    public long f381731e;

    /* renamed from: f */
    public String f381732f;

    /* renamed from: g */
    public k f381733g;

    /* renamed from: h */
    public boolean f381734h;

    /* renamed from: i */
    public boolean f381735i;

    /* renamed from: j */
    public int f381736j;

    /* renamed from: k */
    public int f381737k;

    /* renamed from: l */
    public final boolean f381738l;

    public p() {
        o[] oVarArr = o.f381726d;
        n[] nVarArr = n.f381725d;
        this.f381730d = m.f381719d;
        this.f381731e = -1L;
        this.f381732f = "";
        this.f381733g = k.f381712d;
        new ArrayList();
        this.f381736j = 0;
        this.f381737k = -1;
        this.f381738l = j1.u().d().r(y2.USERINFO_LIVE_DEBUG_VIEW_INT_SYNC, 0) == 1;
    }

    public final void a() {
        this.f381730d = m.f381719d;
        m2.j("MicroMsg.LiveStatus", "liveStatusModeChange changeToNormalMode", null);
    }

    public final String b() {
        return this.f381732f;
    }

    public final int c() {
        return this.f381736j;
    }

    public final int d() {
        return this.f381737k;
    }

    public final boolean e() {
        return this.f381733g == k.f381713e;
    }

    public final boolean f() {
        return this.f381730d == m.f381720e;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean g(java.lang.Long r7) {
        /*
            r6 = this;
            r0 = 1
            r1 = 0
            if (r7 != 0) goto Le
            vh0.l r7 = r6.f381728b
            vh0.l r2 = vh0.l.f381716e
            if (r7 != r2) goto Lb
            goto Lc
        Lb:
            r0 = r1
        Lc:
            r1 = r0
            goto L1f
        Le:
            long r2 = r6.f381731e
            long r4 = r7.longValue()
            int r7 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r7 != 0) goto L1f
            vh0.l r7 = r6.f381728b
            vh0.l r2 = vh0.l.f381716e
            if (r7 != r2) goto Lb
            goto Lc
        L1f:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: vh0.p.g(java.lang.Long):boolean");
    }

    public final boolean h() {
        return this.f381728b == l.f381716e;
    }

    public final boolean i() {
        return this.f381730d == m.f381719d;
    }

    public final boolean j() {
        return this.f381735i;
    }

    public final boolean k() {
        return this.f381730d == m.f381721f;
    }

    public final void l() {
        m2.j("MicroMsg.LiveStatus", "switchAudioMode,pause:" + this.f381734h, null);
        this.f381734h = false;
        this.f381733g = k.f381713e;
    }

    public final void m() {
        m2.j("MicroMsg.LiveStatus", "switchVideoMode,pause:" + this.f381734h, null);
        this.f381734h = false;
        this.f381733g = k.f381712d;
    }
}
