package dy0;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import cy0.t;
import cy0.u;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.h2;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.sync.l;
import kotlinx.coroutines.z0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class g extends e {

    /* renamed from: o, reason: collision with root package name */
    public final ey0.b f217004o;

    /* renamed from: p, reason: collision with root package name */
    public final u f217005p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(ey0.b playConfig, u dispatcher) {
        super(playConfig);
        o.g(playConfig, "playConfig");
        o.g(dispatcher, "dispatcher");
        this.f217004o = playConfig;
        this.f217005p = dispatcher;
        String path = playConfig.f224507b;
        o.g(path, "path");
        View pagView = playConfig.f224504d;
        o.g(pagView, "pagView");
        StringBuilder sb6 = new StringBuilder("[register] tag = ");
        String str = playConfig.f224505e;
        sb6.append(str);
        sb6.append(", path:");
        sb6.append(path);
        m2.j("Micro.PagTargetDispatcher", sb6.toString(), null);
        dispatcher.f206826a.put(Integer.valueOf(pagView.hashCode()), new oh5.o(path, new WeakReference(pagView), str == null ? "" : str));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // dy0.e
    public void e(c result) {
        f0 f0Var;
        o.g(result, "result");
        String str = this.f217004o.f224505e;
        u uVar = this.f217005p;
        uVar.getClass();
        Object[] objArr = null;
        m2.j("Micro.PagTargetDispatcher", "[dispatch] tag = " + str + "\uff0cresult.path = " + result, null);
        boolean z16 = result instanceof b;
        ConcurrentHashMap concurrentHashMap = uVar.f206826a;
        if (!z16) {
            if (result instanceof a) {
                m2.j("Micro.PagTargetDispatcher", "load pag failed result = " + result, null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : concurrentHashMap.entrySet()) {
                    if (o.b(((a) result).f216991a, ((oh5.o) entry.getValue()).f319915d)) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                Iterator it = linkedHashMap.entrySet().iterator();
                while (it.hasNext()) {
                    uVar.a(((a) result).f216991a, ((Number) ((Map.Entry) it.next()).getKey()).intValue(), str);
                }
                return;
            }
            return;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry2 : concurrentHashMap.entrySet()) {
            if (o.b(((b) result).f216993a, ((oh5.o) entry2.getValue()).f319915d)) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue());
            }
        }
        for (Map.Entry entry3 : linkedHashMap2.entrySet()) {
            View view = (View) ((WeakReference) ((oh5.o) entry3.getValue()).f319916e).get();
            if (view != null) {
                String path = ((b) result).f216993a;
                o.g(path, "path");
                LinkedHashMap linkedHashMap3 = uVar.f206827b;
                Object obj = linkedHashMap3.get(Integer.valueOf(view.hashCode()));
                if (!(((kotlinx.coroutines.sync.d) obj) != null)) {
                    obj = objArr;
                }
                kotlinx.coroutines.sync.d dVar = (kotlinx.coroutines.sync.d) obj;
                kotlinx.coroutines.sync.d dVarA = dVar;
                if (dVar == null) {
                    dVarA = objArr;
                }
                if (dVarA == 0) {
                    dVarA = l.a(false, 1, objArr);
                    linkedHashMap3.put(Integer.valueOf(view.hashCode()), dVarA);
                }
                m2.j("Micro.PagTargetDispatcher", "[playPag-enter] tag:" + str + ", path:" + path, objArr);
                kotlinx.coroutines.l.c(h2.f293122d, p1.f293216c, z0.UNDISPATCHED, new t(dVarA, uVar, view, str, path, null));
                f0Var = f0.f319900a;
            } else {
                f0Var = null;
            }
            if (f0Var == null) {
                uVar.a(((b) result).f216993a, ((Number) entry3.getKey()).intValue(), null);
            }
            objArr = null;
        }
    }
}
