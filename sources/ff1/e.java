package ff1;

import bv4.n0;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.a7;
import dz0.w6;
import kotlin.jvm.internal.q;
import m00.k0;
import oh5.f0;
import pp2.f5;

/* loaded from: classes2.dex */
public final class e extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ f f228649d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(f fVar) {
        super(0);
        this.f228649d = fVar;
    }

    @Override // di5.a
    public Object invoke() {
        f5 f5Var = (f5) n0.c(f5.class);
        f fVar = this.f228649d;
        int i16 = fVar.f228656g;
        ((w6) f5Var).getClass();
        fVar.f228656g = i16 == 2 ? 1 : 2;
        k0 k0Var = (k0) n0.c(k0.class);
        int i17 = fVar.f228656g;
        ((a7) k0Var).getClass();
        a20.f118939a.t1(i17);
        m2.j("MicroMsg.BizCommentController", "switchCommentScene: " + fVar.f228656g, null);
        return f0.f319900a;
    }
}
