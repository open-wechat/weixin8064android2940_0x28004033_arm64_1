package fm3;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes9.dex */
public final class x extends k {

    /* renamed from: c */
    public final y64.v f231878c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(r64.a mediaInfo, cm3.c soundInfo, boolean z16) {
        super(mediaInfo, soundInfo, z16);
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(soundInfo, "soundInfo");
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f231878c = new y64.v(context);
    }

    @Override // fm3.k
    public void a(float f16, float f17) {
        this.f231878c.K(f16);
    }

    @Override // fm3.k
    public long b() {
        return this.f231878c.o();
    }

    @Override // fm3.k
    public int c() {
        return this.f231823b.f25263b;
    }

    @Override // fm3.k
    public boolean d() {
        return this.f231878c.s();
    }

    @Override // fm3.k
    public void e() {
        y64.b.h(this.f231878c, false, false, 3, null);
    }

    @Override // fm3.k
    public void f() {
        this.f231878c.O();
    }

    @Override // fm3.k
    public void g(long j16) {
        y64.v vVar = this.f231878c;
        r64.a aVar = this.f231822a;
        vVar.B(aVar);
        vVar.A(aVar.f342876l);
        vVar.f432468k = true;
        vVar.Q = j16;
        vVar.G = this.f231823b.f25263b;
    }

    @Override // fm3.k
    public void h() {
        this.f231878c.recycle();
    }

    @Override // fm3.k
    public void i(boolean z16) {
        this.f231878c.C(z16);
    }

    @Override // fm3.k
    public void j(di5.l listener) {
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f231878c.D(new w(listener));
    }

    @Override // fm3.k
    public void k() {
        this.f231878c.P();
    }
}
