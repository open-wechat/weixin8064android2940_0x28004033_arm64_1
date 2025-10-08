package j1;

import java.util.HashMap;
import java.util.LinkedHashSet;

/* loaded from: classes12.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c3 f275563d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(c3 c3Var) {
        super(0);
        this.f275563d = c3Var;
    }

    @Override // di5.a
    public Object invoke() {
        Object obj = e1.f275590a;
        HashMap map = new HashMap();
        c3 c3Var = this.f275563d;
        int size = c3Var.f275572a.size();
        for (int i16 = 0; i16 < size; i16++) {
            k2 k2Var = (k2) c3Var.f275572a.get(i16);
            Object obj2 = k2Var.f275691b;
            int i17 = k2Var.f275690a;
            Object j2Var = obj2 != null ? new j2(Integer.valueOf(i17), k2Var.f275691b) : Integer.valueOf(i17);
            Object linkedHashSet = map.get(j2Var);
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                map.put(j2Var, linkedHashSet);
            }
            ((LinkedHashSet) linkedHashSet).add(k2Var);
        }
        return map;
    }
}
