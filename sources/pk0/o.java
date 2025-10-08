package pk0;

import android.app.Activity;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$SampleRate;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class o extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ c0 f327927d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(c0 c0Var) {
        super(0);
        this.f327927d = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        m2.e(this.f327927d.f327863y, "exceptionListener invoke, recreate biz", null);
        c0 c0Var = this.f327927d;
        synchronized (c0Var) {
            m2.j(c0Var.f327863y, "recreateBiz", null);
            y33.i iVar = (y33.i) bv4.n0.c(y33.i.class);
            if (iVar != null) {
                String str = "bizName:" + c0Var.f327862x.f337747a;
                kotlin.jvm.internal.o.f(str, "toString(...)");
                iVar.xb("MagicRecreate", 1, str, IMagicBrushMonitor$SampleRate.OneTenth.getValue());
            }
            int i16 = c0Var.f327861J;
            c0Var.f327861J = i16 + 1;
            if (i16 >= 5) {
                c0Var.f327861J = 0;
                y33.i iVar2 = (y33.i) bv4.n0.c(y33.i.class);
                if (iVar2 != null) {
                    String str2 = "bizName:" + c0Var.f327862x.f337747a;
                    kotlin.jvm.internal.o.f(str2, "toString(...)");
                    iVar2.xb("MagicBrandRecreateOutOfLimit", 1, str2, IMagicBrushMonitor$SampleRate.OneTenth.getValue());
                }
                m2.e(c0Var.f327863y, "biz reCreate too much times, destroy it.", null);
                c0Var.I();
            } else {
                ConcurrentHashMap concurrentHashMap = c0Var.E;
                boolean z16 = c0Var.f327897t;
                WeakReference weakReference = c0Var.I;
                Activity activity = weakReference != null ? (Activity) weakReference.get() : null;
                c0Var.L = true;
                c0Var.I();
                if (z16) {
                    c0Var.k0();
                    c0Var.j0(activity);
                    if (c0Var.A == null) {
                        m2.e(c0Var.f327863y, "biz reCreate return no delegate", null);
                    }
                    ok0.s sVar = c0Var.A;
                    if (sVar != null) {
                        sVar.z4();
                    }
                    Collection<k> collectionValues = concurrentHashMap.values();
                    kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
                    for (k kVar : collectionValues) {
                        c0Var.m0(kVar.f327900a, kVar.f327901b, kVar.f327902c, kVar.f327903d, n0.f327925d);
                    }
                    c0Var.L = false;
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
