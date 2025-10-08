package bc3;

import ah0.v;
import androidx.lifecycle.j0;
import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.k9;
import dz0.w6;
import oh5.f0;
import pp2.f5;

/* loaded from: classes9.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f14160d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(g gVar) {
        super(0);
        this.f14160d = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        j0 j0Var = k9.Z;
        g gVar = this.f14160d;
        j0Var.observeForever(new a(gVar));
        d dVar = new d(gVar);
        k9.f99847a0.observeForever(dVar);
        k9.f99849b0.observeForever(dVar);
        k9.f99877p0.observeForever(dVar);
        v.w(k9.f99881r0, b.f14157d);
        ((w6) ((f5) n0.c(f5.class))).ke().L0().add(new c(gVar));
        return f0.f319900a;
    }
}
