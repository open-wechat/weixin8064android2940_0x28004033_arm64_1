package o2;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes12.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f316071d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(i2 i2Var) {
        super(0);
        this.f316071d = i2Var;
    }

    @Override // di5.a
    public Object invoke() {
        p0 p0VarA = this.f316071d.a();
        Iterator it = ((LinkedHashMap) p0VarA.f316032e).entrySet().iterator();
        while (it.hasNext()) {
            ((j0) ((Map.Entry) it.next()).getValue()).f315997d = true;
        }
        q2.w wVar = p0VarA.f316028a;
        if (!wVar.X) {
            wVar.I(false);
        }
        return oh5.f0.f319900a;
    }
}
