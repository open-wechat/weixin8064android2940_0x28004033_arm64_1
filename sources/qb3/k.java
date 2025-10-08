package qb3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import oh5.f0;

/* loaded from: classes.dex */
public final class k implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f335216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f335217e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f335218f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ h2 f335219g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ us4.i f335220h;

    public k(d dVar, n nVar, c cVar, h2 h2Var, us4.i iVar) {
        this.f335216d = dVar;
        this.f335217e = nVar;
        this.f335218f = cVar;
        this.f335219g = h2Var;
        this.f335220h = iVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Object objEmit;
        d dVar = (d) obj;
        d dVar2 = this.f335216d;
        dVar2.f335204c.addAll(dVar.f335204c);
        dVar2.f335203b = true;
        boolean z16 = dVar.f335203b;
        f0 f0Var = f0.f319900a;
        h2 h2Var = this.f335219g;
        if (z16) {
            objEmit = h2Var.emit(dVar2, continuation);
            if (objEmit != uh5.a.f373049d) {
                return f0Var;
            }
        } else {
            n nVar = this.f335217e;
            int i16 = nVar.f335229e + 1;
            nVar.f335229e = i16;
            HashMap map = nVar.f335230f;
            boolean zContainsKey = map.containsKey(new Integer(i16));
            c cVar = this.f335218f;
            if (!zContainsKey) {
                map.put(new Integer(nVar.f335229e), new Integer(cVar.f335199b + dVar.f335204c.size()));
            }
            ArrayList arrayList = dVar2.f335204c;
            if (arrayList.size() >= cVar.f335200c) {
                objEmit = h2Var.emit(dVar2, continuation);
                if (objEmit != uh5.a.f373049d) {
                    return f0Var;
                }
            } else {
                m2.j("MicroMsg.Mvvm.MergeDataSource", "continue to request next datasource:" + nVar.f335229e, null);
                objEmit = n.d(this.f335217e, this.f335220h, new c(cVar.f335198a, 0, cVar.f335200c - arrayList.size(), null, 8, null), this.f335216d, this.f335219g, continuation);
                if (objEmit != uh5.a.f373049d) {
                    return f0Var;
                }
            }
        }
        return objEmit;
    }
}
