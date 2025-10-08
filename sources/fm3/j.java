package fm3;

import c8.h0;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes15.dex */
public final class j extends k {

    /* renamed from: c */
    public final c8.d f231818c;

    /* renamed from: d */
    public final g9.h f231819d;

    /* renamed from: e */
    public float f231820e;

    /* renamed from: f */
    public h0 f231821f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(r64.a mediaInfo, cm3.c soundInfo, boolean z16) {
        super(mediaInfo, soundInfo, z16);
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(soundInfo, "soundInfo");
        this.f231818c = new c8.d(a3.f181960a, null, 0);
        this.f231819d = new g9.h(new g9.a(new h9.p()));
        this.f231820e = 1.0f;
        ah0.v.N("MicroMsg.RingtonePlayer", new a(this, soundInfo));
    }

    @Override // fm3.k
    public void a(float f16, float f17) {
        ah0.v.N("MicroMsg.RingtonePlayer", new b(this, f16));
    }

    @Override // fm3.k
    public long b() {
        h0 h0Var = this.f231821f;
        if (h0Var != null) {
            return h0Var.getCurrentPosition();
        }
        return 0L;
    }

    @Override // fm3.k
    public int c() {
        return this.f231823b.f25263b;
    }

    @Override // fm3.k
    public boolean d() {
        h0 h0Var = this.f231821f;
        if (h0Var != null && h0Var.r() == 3) {
            h0 h0Var2 = this.f231821f;
            if (h0Var2 != null && h0Var2.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // fm3.k
    public void e() {
        ah0.v.N("MicroMsg.RingtonePlayer", new c(this));
    }

    @Override // fm3.k
    public void f() {
        ah0.v.N("MicroMsg.RingtonePlayer", new d(this));
    }

    @Override // fm3.k
    public void g(long j16) {
        ah0.v.N("MicroMsg.RingtonePlayer", new e(this, j16));
    }

    @Override // fm3.k
    public void h() {
        ah0.v.N("MicroMsg.RingtonePlayer", new f(this));
    }

    @Override // fm3.k
    public void i(boolean z16) {
        ah0.v.N("MicroMsg.RingtonePlayer", new g(z16, this));
    }

    @Override // fm3.k
    public void j(di5.l listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        h0 h0Var = this.f231821f;
        if (h0Var != null) {
            h0Var.h(new h(listener));
        }
    }

    @Override // fm3.k
    public void k() {
        ah0.v.N("MicroMsg.RingtonePlayer", new i(this));
    }
}
