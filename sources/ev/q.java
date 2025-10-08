package ev;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import nk0.x;
import oh5.f0;
import yt.p2;

/* loaded from: classes8.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f224084d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(x xVar) {
        super(0);
        this.f224084d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        x xVar = this.f224084d;
        if (xVar.f312500g > 0) {
            m2.j("MicroMsg.MagicSclBrandFlutterPluginBase", "saveCardHeight " + xVar, null);
            p2 p2Var = (p2) n0.c(p2.class);
            int i16 = xVar.f312500g;
            av.b bVar = (av.b) p2Var;
            bVar.getClass();
            String frameSetName = xVar.f312494a;
            kotlin.jvm.internal.o.g(frameSetName, "frameSetName");
            oh5.g gVar = bVar.f9386d;
            if (i16 <= 0) {
                ((r4) ((oh5.n) gVar).getValue()).remove(frameSetName);
            } else {
                ((r4) ((oh5.n) gVar).getValue()).putInt(frameSetName, i16);
            }
        }
        return f0.f319900a;
    }
}
