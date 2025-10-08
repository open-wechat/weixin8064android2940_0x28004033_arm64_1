package r34;

import com.tencent.mm.plugin.talkroom.component.v2engine;

/* loaded from: classes11.dex */
public class p extends j {

    /* renamed from: e, reason: collision with root package name */
    public final v2engine f341803e;

    /* renamed from: f, reason: collision with root package name */
    public short f341804f;

    /* renamed from: g, reason: collision with root package name */
    public short f341805g;

    /* renamed from: h, reason: collision with root package name */
    public wk.w f341806h;

    /* renamed from: i, reason: collision with root package name */
    public final wk.v f341807i = new o(this);

    public p(v2engine v2engineVar) {
        this.f341803e = v2engineVar;
    }

    @Override // r34.k
    public void Fd() {
        wk.w wVar = this.f341806h;
        if (wVar != null) {
            wVar.l();
            this.f341806h = null;
        }
    }

    @Override // r34.k
    public int e1() {
        short s16 = this.f341805g;
        short s17 = this.f341804f;
        if (s16 < s17) {
            this.f341805g = s17;
        }
        short s18 = this.f341805g;
        if (s18 == 0) {
            return 0;
        }
        short s19 = (short) ((s17 * 100) / s18);
        this.f341804f = (short) 0;
        return s19;
    }

    @Override // r34.k
    public void rd() {
        wk.w wVar = new wk.w(u34.a.f369585a, 1, 2);
        this.f341806h = wVar;
        wVar.h(8, false);
        wk.w wVar2 = this.f341806h;
        wVar2.f392697y = this.f341807i;
        wVar2.g(20);
        this.f341806h.k();
        this.f341805g = (short) 0;
        this.f341804f = (short) 0;
    }

    @Override // r34.k
    public void start() {
    }
}
