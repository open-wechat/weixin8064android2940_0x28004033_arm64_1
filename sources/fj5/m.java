package fj5;

import gj5.o1;
import java.util.LinkedHashMap;
import jj5.v;

/* loaded from: classes14.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ n f229905d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar) {
        super(1);
        this.f229905d = nVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        v typeParameter = (v) obj;
        kotlin.jvm.internal.o.g(typeParameter, "typeParameter");
        n nVar = this.f229905d;
        Integer num = (Integer) ((LinkedHashMap) nVar.f229909d).get(typeParameter);
        if (num == null) {
            return null;
        }
        int iIntValue = num.intValue();
        l lVar = nVar.f229906a;
        kotlin.jvm.internal.o.g(lVar, "<this>");
        l lVar2 = new l(lVar.f229900a, nVar, lVar.f229902c);
        ti5.m mVar = nVar.f229907b;
        return new o1(c.b(lVar2, mVar.getAnnotations()), typeParameter, nVar.f229908c + iIntValue, mVar);
    }
}
