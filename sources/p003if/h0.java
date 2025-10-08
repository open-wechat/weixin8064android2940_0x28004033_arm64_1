package p003if;

import af.d;
import af.f;
import l61.n;

/* loaded from: classes8.dex */
public class h0 extends d {

    /* renamed from: a, reason: collision with root package name */
    public h1 f269688a = null;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ f f269689b;

    public h0(f fVar) {
        this.f269689b = fVar;
    }

    @Override // af.d
    public int c() {
        return this.f269689b.f298014d;
    }

    @Override // af.d
    public String d() {
        return this.f269689b.A();
    }

    @Override // af.d
    public String e() {
        return this.f269689b.B();
    }

    @Override // af.d
    public f g() {
        if (this.f269688a == null) {
            this.f269688a = new h1(this.f269689b);
        }
        return this.f269688a;
    }

    @Override // af.d
    public n i() {
        return n.Video;
    }
}
