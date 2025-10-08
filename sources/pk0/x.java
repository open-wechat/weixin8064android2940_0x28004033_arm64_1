package pk0;

import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qk0.d f327958d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f327959e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(qk0.d dVar, c0 c0Var) {
        super(0);
        this.f327958d = dVar;
        this.f327959e = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        qk0.d dVar = this.f327958d;
        int i16 = dVar.f337758c;
        c0 c0Var = this.f327959e;
        if (i16 <= 0) {
            m2.j(c0Var.f327863y, "innerRemoveOffScreenFrameSetViewFromCache but cacheSize <= 0", null);
        } else {
            List listI0 = c0.i0(c0Var, dVar, cl0.b.f24608e);
            int size = listI0.size() - i16;
            if (size > 0) {
                List listD0 = ph5.n0.D0(listI0, new w());
                if (listD0.size() > size) {
                    Iterator it = ph5.n0.I0(listD0, size).iterator();
                    while (it.hasNext()) {
                        nk0.x frameSet = ((MagicSclViewContainer) it.next()).getFrameSet();
                        if (frameSet != null) {
                            String strA = bl0.b.a(c0Var, dVar.f337756a, frameSet.f312494a);
                            zs4.b.g(new y(c0Var, dVar, strA));
                            String rootConfigId = dVar.a();
                            tk0.v vVar = c0Var.D;
                            vVar.getClass();
                            kotlin.jvm.internal.o.g(rootConfigId, "rootConfigId");
                            tk0.u uVar = (tk0.u) vVar.f365148b.get(rootConfigId);
                            if (uVar != null) {
                                uVar.f365139c++;
                            }
                            m2.j(c0Var.f327863y, "innerRemoveOffScreenFrameSetViewFromCache frameSetId: " + strA, null);
                        }
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
