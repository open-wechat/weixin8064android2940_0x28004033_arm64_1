package rg;

import android.os.Looper;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class u0 {

    /* renamed from: a */
    public final List f345405a = new ArrayList();

    /* renamed from: b */
    public final Map f345406b = new HashMap();

    /* renamed from: c */
    public final oh5.g f345407c;

    /* renamed from: d */
    public final /* synthetic */ k1 f345408d;

    public u0(k1 k1Var) {
        this.f345408d = k1Var;
        oh5.i iVar = oh5.i.f319903d;
        oh5.h.b(iVar, new q0(this));
        this.f345407c = oh5.h.b(iVar, new t0(k1Var));
    }

    public final void a(String str, Looper looper) {
        if (TextUtils.isEmpty(str) || looper == null) {
            return;
        }
        synchronized (this.f345405a) {
            ((ArrayList) this.f345405a).remove(str);
            ni.k kVar = (ni.k) ((HashMap) this.f345406b).remove(looper);
            if (kVar != null) {
                kVar.b();
            }
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ni.k.f311529p;
            ni.k kVar2 = (ni.k) concurrentHashMap.get(looper);
            if (kVar2 == null) {
                kVar2 = new ni.k(looper);
                concurrentHashMap.put(looper, kVar2);
            }
            s0 s0Var = (s0) this.f345407c.getValue();
            synchronized (kVar2.f311537i) {
                ((HashMap) kVar2.f311537i).put(s0Var, new ni.g(s0Var));
            }
            ((ArrayList) this.f345405a).add(str);
            ((HashMap) this.f345406b).put(looper, kVar2);
        }
    }
}
