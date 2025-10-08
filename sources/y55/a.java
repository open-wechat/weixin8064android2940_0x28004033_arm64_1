package y55;

import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes4.dex */
public class a extends com.tencent.mm.vending.base.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f430106d;

    public a(f fVar) {
        this.f430106d = fVar;
    }

    @Override // com.tencent.mm.vending.base.Vending
    public Object resolveAsynchronous(Object obj) {
        d dVar = (d) ((ConcurrentHashMap) this.f430106d.f430110f).get((Class) obj);
        if (dVar != null) {
            return dVar.a();
        }
        return null;
    }
}
