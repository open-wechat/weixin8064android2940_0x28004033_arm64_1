package cc4;

import com.tencent.mm.plugin.vlog.model.i1;

/* loaded from: classes13.dex */
public class c1 extends a {

    /* renamed from: o, reason: collision with root package name */
    public static final b1 f22851o = new b1(null);

    /* renamed from: p, reason: collision with root package name */
    public static final i1 f22852p = new i1("", 0, 0);

    /* renamed from: n, reason: collision with root package name */
    public final i1 f22853n;

    public c1(i1 track) {
        kotlin.jvm.internal.o.g(track, "track");
        this.f22853n = track;
        l65.j jVar = track.f165556l;
        long j16 = jVar.f296203r;
        if (j16 >= 0) {
            this.f22830d = jVar.f296191f + (j16 - jVar.f296189d);
        }
        long j17 = jVar.f296204s;
        if (j17 >= 0) {
            this.f22831e = jVar.f296192g + (j17 - jVar.f296190e);
        }
    }

    @Override // cc4.a
    public long a() {
        return this.f22853n.f165556l.f296190e;
    }

    @Override // cc4.a
    public float b() {
        return this.f22853n.f165556l.f296193h;
    }

    @Override // cc4.a
    public long c() {
        return this.f22853n.f165556l.f296189d;
    }

    @Override // cc4.a
    public long d() {
        return this.f22853n.f165556l.f296195j;
    }

    @Override // cc4.a
    public boolean e() {
        i1 i1Var = f22852p;
        i1 i1Var2 = this.f22853n;
        if (kotlin.jvm.internal.o.b(i1Var2, i1Var)) {
            return true;
        }
        return i1Var2.f165545a.length() == 0;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c1(l65.j originTrack, boolean z16, boolean z17) {
        this(new i1(originTrack.f296186a, originTrack.f296187b, 0));
        kotlin.jvm.internal.o.g(originTrack, "originTrack");
        this.f22830d = originTrack.f296191f;
        this.f22831e = originTrack.f296192g - originTrack.f296202q.f296218c;
        if (z16) {
            this.f22830d = 0L;
        }
        if (z17) {
            this.f22831e = originTrack.f296195j;
        }
    }
}
