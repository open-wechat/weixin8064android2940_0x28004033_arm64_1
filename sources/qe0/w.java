package qe0;

import gk.v$$a;

/* loaded from: classes13.dex */
public final class w extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f335973d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar, gf0.d dVar) {
        super(0);
        this.f335973d = yVar;
    }

    @Override // di5.a
    public Object invoke() {
        f fVar = this.f335973d.f335983d;
        if (fVar != null) {
            gk.v vVar = ((v$$a) fVar).f247829a;
            if (vVar.l() != null) {
                vVar.l().M3();
            }
            vVar.D(true);
            vVar.q();
        }
        return oh5.f0.f319900a;
    }
}
