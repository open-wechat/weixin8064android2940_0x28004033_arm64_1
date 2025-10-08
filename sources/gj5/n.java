package gj5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ti5.e2;

/* loaded from: classes14.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ r f247660d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(r rVar) {
        super(0);
        this.f247660d = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        r rVar = this.f247660d;
        List typeParameters = ((zi5.x) rVar.f247674o).getTypeParameters();
        ArrayList arrayList = new ArrayList(ph5.d0.q(typeParameters, 10));
        Iterator it = ((ArrayList) typeParameters).iterator();
        while (it.hasNext()) {
            jj5.v vVar = (jj5.v) it.next();
            e2 e2VarA = rVar.f247676q.f229901b.a(vVar);
            if (e2VarA == null) {
                throw new AssertionError("Parameter " + vVar + " surely belongs to class " + rVar.f247674o + ", so it must be resolved");
            }
            arrayList.add(e2VarA);
        }
        return arrayList;
    }
}
