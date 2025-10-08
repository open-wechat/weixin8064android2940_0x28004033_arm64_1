package jq3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import nt0.n8;
import rg0.j1;
import wq4.p64;
import zc1.k0;

/* loaded from: classes15.dex */
public class a implements u0 {

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f282183i;

    /* renamed from: m, reason: collision with root package name */
    public wk.w f282184m;

    /* renamed from: o, reason: collision with root package name */
    public t f282186o;

    /* renamed from: d, reason: collision with root package name */
    public int f282178d = 400;

    /* renamed from: e, reason: collision with root package name */
    public int f282179e = 8194;

    /* renamed from: f, reason: collision with root package name */
    public int f282180f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f282181g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f282182h = 1;

    /* renamed from: n, reason: collision with root package name */
    public s f282185n = null;

    /* renamed from: p, reason: collision with root package name */
    public volatile byte[] f282187p = new byte[8194];

    /* renamed from: q, reason: collision with root package name */
    public int f282188q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f282189r = 0;

    /* renamed from: s, reason: collision with root package name */
    public boolean f282190s = false;

    /* renamed from: t, reason: collision with root package name */
    public final wk.v f282191t = new b(this);

    public final void a() {
        wk.w wVar = this.f282184m;
        if (wVar != null) {
            wVar.l();
            this.f282184m = null;
        }
    }

    public boolean b() {
        n8.e().s(5245, this);
        wk.w wVar = this.f282184m;
        if (wVar == null) {
            return true;
        }
        wVar.l();
        this.f282184m = null;
        return true;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (n1Var.getType() != 5245) {
            return;
        }
        m2.j("MicroMsg.MusicAndSingRecorder", "clientId: %d, onSceneEnd >> errType: %d, errCode: %d", Integer.valueOf(this.f282180f), Integer.valueOf(i16), Integer.valueOf(i17));
        if (i16 == 0 && i17 == 0) {
            j jVar = (j) n1Var;
            if (jVar.K() != null) {
                p64 p64Var = (p64) jVar.K();
                int i18 = p64Var.f407149e;
                this.f282178d = i18;
                this.f282179e = p64Var.f407150f;
                m2.j("MicroMsg.MusicAndSingRecorder", "onSceneEnd: pullInterval: %d, maxPacketSize: %d", Integer.valueOf(i18), Integer.valueOf(this.f282179e));
                if (p64Var.f407151g == 1) {
                    LinkedList linkedList = p64Var.f407153i;
                    if (linkedList == null || linkedList.size() <= 0) {
                        m2.j("MicroMsg.MusicAndSingRecorder", "NetSceneShakeMedia isRecoFailed stop now clientId: %d", Integer.valueOf(this.f282180f));
                        b();
                        k0.b(new a$$b(this, null));
                        return;
                    } else {
                        m2.j("MicroMsg.MusicAndSingRecorder", "NetSceneShakeMedia isRecoSuccess stop now ! clientId: %d", Integer.valueOf(this.f282180f));
                        b();
                        k0.b(new a$$b(this, p64Var));
                        return;
                    }
                }
                if (this.f282183i) {
                    int i19 = this.f282189r + 1;
                    this.f282189r = i19;
                    if (i19 >= 5) {
                        m2.j("MicroMsg.MusicAndSingRecorder", "null package count is max", null);
                        k0.b(new a$$b(this, null));
                        return;
                    }
                    boolean z16 = x8.f182599a;
                    long jCurrentTimeMillis = System.currentTimeMillis() - this.f282181g;
                    int i26 = this.f282182h;
                    this.f282182h = i26 + 1;
                    j1.e().j(new a$$a(this, new byte[1], jCurrentTimeMillis, i26));
                    return;
                }
                return;
            }
        }
        m2.e("MicroMsg.MusicAndSingRecorder", "network error, errType: %d, errCode: %d", Integer.valueOf(i16), Integer.valueOf(i17));
        a();
        k0.b(new a$$b(this, null));
    }
}
