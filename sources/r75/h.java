package r75;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes11.dex */
public final class h implements y {

    /* renamed from: b */
    public final /* synthetic */ i f343037b;

    public h(i iVar) {
        this.f343037b = iVar;
    }

    @Override // r75.y
    public Map a(String activityName) {
        HashMap map;
        kotlin.jvm.internal.o.g(activityName, "activityName");
        boolean zC = c(activityName);
        ph5.q0 q0Var = ph5.q0.f327432d;
        return (zC && (map = (HashMap) this.f343037b.f343042c.get(activityName)) != null) ? map : q0Var;
    }

    @Override // r75.y
    public boolean b(String actName, int i16) {
        kotlin.jvm.internal.o.g(actName, "actName");
        Set set = (Set) this.f343037b.f343041b.get(actName);
        if (set != null) {
            return set.contains(Integer.valueOf(i16));
        }
        return false;
    }

    @Override // r75.y
    public boolean c(String actName) {
        kotlin.jvm.internal.o.g(actName, "actName");
        return this.f343037b.f343041b.containsKey(actName);
    }
}
