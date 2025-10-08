package b35;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class k0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HashMap f11760d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f11761e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f11762f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.x f11763g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f11764h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h2 f11765i;

    public k0(HashMap map, int i16, r0 r0Var, x25.x xVar, List list, h2 h2Var) {
        this.f11760d = map;
        this.f11761e = i16;
        this.f11762f = r0Var;
        this.f11763g = xVar;
        this.f11764h = list;
        this.f11765i = h2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        fs2.u uVar = (fs2.u) obj;
        int i16 = this.f11761e;
        this.f11760d.put(new Integer(i16), uVar);
        List listI3 = r0.I3(this.f11762f, i16, this.f11763g.f419660d, uVar);
        ArrayList arrayList = new ArrayList();
        List list = this.f11764h;
        list.addAll(listI3);
        arrayList.addAll(list);
        Object objEmit = this.f11765i.emit(arrayList, continuation);
        return objEmit == uh5.a.f373049d ? objEmit : oh5.f0.f319900a;
    }
}
