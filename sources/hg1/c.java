package hg1;

import com.tencent.mm.modelbase.u0;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f261331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f261332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f261333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f261334g;

    public c(i iVar, int i16, int i17, String str) {
        this.f261334g = iVar;
        this.f261331d = i16;
        this.f261332e = i17;
        this.f261333f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set;
        Map map = i.f261350f;
        synchronized (map) {
            set = (Set) ((HashMap) map).get(Integer.valueOf(this.f261334g.getType()));
        }
        if (set == null || set.size() <= 0) {
            return;
        }
        HashSet hashSet = new HashSet();
        hashSet.addAll(set);
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            if (u0Var != null && set.contains(u0Var)) {
                u0Var.onSceneEnd(this.f261331d, this.f261332e, this.f261333f, this.f261334g);
            }
        }
    }
}
