package fl3;

import com.tencent.mm.plugin.repairer.ui.demo.RepairerMvvmDBDemoUI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public final class b3 implements kt4.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerMvvmDBDemoUI f231324d;

    public b3(RepairerMvvmDBDemoUI repairerMvvmDBDemoUI) {
        this.f231324d = repairerMvvmDBDemoUI;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        kt4.c event = (kt4.c) obj;
        kotlin.jvm.internal.o.g(event, "event");
        a3 a3Var = new a3(this.f231324d);
        if (!kotlin.jvm.internal.o.b(event.f294025a, kt4.b.f294023f)) {
            a3Var.invoke(event);
            return;
        }
        HashMap map = event.f294029e;
        if (map != null) {
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                a3Var.invoke(((Map.Entry) it.next()).getValue());
            }
        }
    }
}
