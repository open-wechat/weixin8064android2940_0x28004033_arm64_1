package sz2;

import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import r53.i3;

/* loaded from: classes.dex */
public final class q1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f359953d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ u1 f359954e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ x25.x f359955f;

    public q1(HashMap map, u1 u1Var, x25.x xVar) {
        this.f359953d = map;
        this.f359954e = u1Var;
        this.f359955f = xVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        d3 d3VarN;
        fs2.u uVar = (fs2.u) obj;
        Integer num = new Integer(0);
        HashMap map = this.f359953d;
        map.put(num, uVar);
        u1 u1Var = this.f359954e;
        ft4.f fVarD3 = u1Var.D3();
        if (fVarD3 != null) {
            ArrayList arrayList = new ArrayList();
            List list = uVar.f233130e;
            if (list != null) {
                int i16 = 0;
                for (Object obj2 : list) {
                    int i17 = i16 + 1;
                    if (i16 < 0) {
                        ph5.c0.p();
                        throw null;
                    }
                    String str = ((fs2.w) obj2).f233145e;
                    if (!yy0.t1.b(str) && ((List) ((oh5.n) u1Var.f359991g).getValue()).contains(str) && (d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n(str, true)) != null && !d3VarN.v2()) {
                        u25.d dVar = new u25.d(null, null, 0, 0, 0, 0, null, false, 255, null);
                        s25.h hVar = s25.j.G;
                        int i18 = s25.j.S;
                        kotlin.jvm.internal.o.d(str);
                        arrayList.add(u25.d.f369206i.a(u1Var.getActivity(), hVar.a(str, i18, 0), d3VarN, s25.j.V, dVar));
                    }
                    i16 = i17;
                }
            }
            fVarD3.v(new x25.t(this.f359955f, map, arrayList));
        }
        return oh5.f0.f319900a;
    }
}
