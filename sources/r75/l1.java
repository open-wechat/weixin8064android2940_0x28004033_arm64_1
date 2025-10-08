package r75;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes11.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final l1 f343054d = new l1();

    public l1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        androidx.lifecycle.y yVar;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = ((LinkedHashMap) q1.f343075b).entrySet().iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            oh5.f0 f0Var = oh5.f0.f319900a;
            if (!zHasNext) {
                q1 q1Var = q1.f343074a;
                q1.f343077d = false;
                m2.j("MicroMsg.X2C.X2CViewCreator", "fillingCacheViewList cost:" + (System.currentTimeMillis() - jCurrentTimeMillis), null);
                return f0Var;
            }
            c0 c0Var = (c0) ((Map.Entry) it.next()).getValue();
            if (c0Var instanceof k1) {
                WeakReference weakReference = ((k1) c0Var).f343049e;
                if (weakReference == null || (yVar = (androidx.lifecycle.y) weakReference.get()) == null) {
                    f0Var = null;
                } else if (yVar.getLifecycle().b() == androidx.lifecycle.n.DESTROYED) {
                    it.remove();
                } else {
                    q1.a(q1.f343074a, c0Var);
                }
                if (f0Var == null) {
                    q1 q1Var2 = q1.f343074a;
                    it.remove();
                }
            } else {
                q1.a(q1.f343074a, c0Var);
            }
        }
    }
}
