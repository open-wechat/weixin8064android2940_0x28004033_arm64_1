package n24;

import com.tencent.mm.autogen.events.ExtTranslateVoiceEvent;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.ea;
import dw0.w0;
import java.util.HashMap;
import java.util.Map;
import nt0.n8;
import wq4.xs;

/* loaded from: classes7.dex */
public class c extends n implements u0 {
    public static ea B;
    public boolean A;

    /* renamed from: d, reason: collision with root package name */
    public z24.a f308391d;

    /* renamed from: e, reason: collision with root package name */
    public z24.c f308392e;

    /* renamed from: f, reason: collision with root package name */
    public z24.b f308393f;

    /* renamed from: g, reason: collision with root package name */
    public w0 f308394g;

    /* renamed from: h, reason: collision with root package name */
    public int f308395h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f308396i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f308397m;

    /* renamed from: n, reason: collision with root package name */
    public e4 f308398n;

    /* renamed from: o, reason: collision with root package name */
    public ExtTranslateVoiceEvent f308399o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f308400p;

    /* renamed from: q, reason: collision with root package name */
    public int f308401q;

    /* renamed from: r, reason: collision with root package name */
    public final Map f308402r;

    /* renamed from: s, reason: collision with root package name */
    public int f308403s;

    /* renamed from: t, reason: collision with root package name */
    public String f308404t;

    /* renamed from: u, reason: collision with root package name */
    public String f308405u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f308406v;

    /* renamed from: w, reason: collision with root package name */
    public long f308407w;

    /* renamed from: x, reason: collision with root package name */
    public int f308408x;

    /* renamed from: y, reason: collision with root package name */
    public int f308409y;

    /* renamed from: z, reason: collision with root package name */
    public long f308410z;

    public c() {
        super(0);
        this.f308396i = false;
        this.f308397m = false;
        this.f308402r = new HashMap();
        this.f308406v = true;
        this.f308407w = 0L;
        this.A = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b(java.lang.String r12, n24.b r13, wq4.xs r14) {
        /*
            Method dump skipped, instructions count: 373
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n24.c.b(java.lang.String, n24.b, wq4.xs):void");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(5:(8:92|36|(1:38)(1:39)|40|44|(1:46)(1:(1:48)(2:49|(2:51|(1:56)(1:55))(2:57|(2:59|(1:64)(1:63)))))|65|(2:90|66))|(2:88|67)|96|75|76) */
    /* JADX WARN: Removed duplicated region for block: B:46:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01a2  */
    @Override // com.tencent.mm.sdk.event.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean callback(com.tencent.mm.sdk.event.IEvent r19) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n24.c.callback(com.tencent.mm.sdk.event.IEvent):boolean");
    }

    public final void f(b bVar, xs xsVar) {
        switch (bVar) {
            case CHECK:
                m2.j("ExtTranslateVoiceEventListener", "net check", null);
                long j16 = this.f308394g.f216737e;
                if (j16 > 0) {
                    m2.j("ExtTranslateVoiceEventListener", "has msg svr id: %d", Long.valueOf(j16));
                    w0 w0Var = this.f308394g;
                    this.f308391d = new z24.a(w0Var.f216736d, w0Var.f216740h, this.f308395h, w0Var.f216737e, w0Var.f216734b, this.f308403s, this.f308404t, this.f308405u);
                } else {
                    m2.j("ExtTranslateVoiceEventListener", "not existex msg svr id: %d", Long.valueOf(j16));
                    w0 w0Var2 = this.f308394g;
                    this.f308391d = new z24.a(w0Var2.f216736d, w0Var2.f216740h, w0Var2.f216734b, this.f308403s, this.f308404t, this.f308405u);
                }
                n8.e().g(this.f308391d);
                s1 s1VarE = n8.e();
                this.f308391d.getClass();
                s1VarE.a(546, this);
                this.f308410z = System.currentTimeMillis();
                break;
            case UPLOAD:
                m2.j("ExtTranslateVoiceEventListener", "net upload", null);
                z24.a aVar = this.f308391d;
                if (aVar != null) {
                    w0 w0Var3 = this.f308394g;
                    this.f308392e = new z24.c(w0Var3.f216736d, aVar.f441278r, this.f308395h, w0Var3.f216734b, this.f308403s, this.f308404t, this.f308405u, w0Var3.f216745m, w0Var3.f216756x);
                    n8.e().g(this.f308392e);
                    s1 s1VarE2 = n8.e();
                    this.f308392e.getClass();
                    s1VarE2.a(547, this);
                    break;
                } else {
                    m2.s("ExtTranslateVoiceEventListener", "request upload must after check!", null);
                    break;
                }
            case UPLOAD_MORE:
                m2.j("ExtTranslateVoiceEventListener", "net upload more", null);
                z24.c cVar = this.f308392e;
                if (cVar != null) {
                    this.f308392e = new z24.c(cVar);
                    n8.e().g(this.f308392e);
                    s1 s1VarE3 = n8.e();
                    this.f308392e.getClass();
                    s1VarE3.a(547, this);
                    break;
                } else {
                    m2.s("ExtTranslateVoiceEventListener", "upload more need has upload netScene!", null);
                    break;
                }
            case GET:
                if (!this.f308396i) {
                    m2.j("ExtTranslateVoiceEventListener", "net get", null);
                    if (this.f308391d != null) {
                        this.f308396i = true;
                        this.f308393f = new z24.b(this.f308394g.f216736d);
                        n8.e().g(this.f308393f);
                        s1 s1VarE4 = n8.e();
                        this.f308393f.getClass();
                        s1VarE4.a(548, this);
                        break;
                    } else {
                        m2.s("ExtTranslateVoiceEventListener", "request get must after check!", null);
                        break;
                    }
                } else {
                    m2.j("ExtTranslateVoiceEventListener", "pulling so pass", null);
                    break;
                }
            case FINISH:
                this.f308397m = true;
                break;
            case CANCEL:
                n8.e().d(this.f308391d);
                n8.e().d(this.f308392e);
                n8.e().d(this.f308393f);
                this.A = true;
                b(null, b.CANCEL, null);
                break;
            case LOCAL_ERROR:
            case SERVER_ERROR:
                this.A = true;
                b(null, bVar, xsVar);
                break;
            case NETWORK_OVERTIME:
                this.A = true;
                b(null, bVar, null);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a2  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r10, int r11, java.lang.String r12, com.tencent.mm.modelbase.n1 r13) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n24.c.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
