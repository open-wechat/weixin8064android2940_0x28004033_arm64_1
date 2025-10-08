package nk0;

import bv4.n0;
import com.tencent.mm.flutter.plugin.proto.d0;
import com.tencent.mm.flutter.plugin.proto.e0;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.LinkedList;
import pk0.f0;

/* loaded from: classes8.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f312484d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar) {
        super(0);
        this.f312484d = xVar;
    }

    @Override // di5.a
    public Object invoke() {
        wk0.u uVar;
        m2.j("MicroMsg.MagicSclFrameSet.SCL", "CoverLogic, removeCoverFromScl", null);
        x xVar = this.f312484d;
        MagicSclViewContainer magicSclViewContainer = xVar.f312505l;
        if (magicSclViewContainer != null && (uVar = magicSclViewContainer.f64677r) != null) {
            uVar.f392748i = true;
            uVar.f392744e.postDelayed(new wk0.r(uVar), 600L);
        }
        f0 f0Var = xVar.f312496c;
        if (f0Var != null) {
            String frameSetId = xVar.f312495b;
            kotlin.jvm.internal.o.g(frameSetId, "frameSetId");
            pk0.g gVar = f0Var.f327880i.f327894q;
            if (gVar != null) {
                lk0.a0 a0Var = (lk0.a0) gVar;
                m2.j("MicroMsg.MagicSclBizFlutterPluginBase.SCL.MBFlutter", "removeCover, frameSetId: ".concat(frameSetId), null);
                d0 d0VarJ = e0.j();
                d0VarJ.f63967d |= 1;
                d0VarJ.f63968e = frameSetId;
                d0VarJ.onChanged();
                long jCurrentTimeMillis = System.currentTimeMillis();
                d0VarJ.f63967d |= 2;
                d0VarJ.f63969f = jCurrentTimeMillis;
                d0VarJ.onChanged();
                lk0.x xVar2 = new lk0.x(a0Var, d0VarJ.build().toByteArray());
                x xVarDa = ((z) ((ok0.r) n0.c(ok0.r.class))).da(frameSetId);
                if (xVarDa != null && xVarDa.f312506m) {
                    xVar2.run();
                } else {
                    HashMap map = a0Var.f298532i;
                    LinkedList linkedList = (LinkedList) map.get(frameSetId);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                    }
                    linkedList.add(xVar2);
                    map.put(frameSetId, linkedList);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
