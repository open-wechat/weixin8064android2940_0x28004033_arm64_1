package o35;

import androidx.recyclerview.widget.c2;
import com.tencent.mm.ui.recyclerview.SynchronizedAdapter;
import java.util.HashMap;

/* loaded from: classes12.dex */
public final class i extends b {

    /* renamed from: b */
    public final /* synthetic */ o f316394b;

    public i(o oVar) {
        this.f316394b = oVar;
    }

    @Override // o35.b
    public void a(c2 adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        HashMap map = r.f316418h;
        HashMap map2 = r.f316418h;
        Integer numValueOf = Integer.valueOf(adapter.hashCode());
        o oVar = this.f316394b;
        map2.put(numValueOf, oVar.f316403a);
        adapter.registerAdapterDataObserver(oVar.f316412j);
        if (oVar.f316407e) {
            if (!(adapter instanceof SynchronizedAdapter)) {
                throw new RuntimeException("If you select isSerialOnBind=true, your adapter need extend of SynchronizedAdapter.");
            }
            ((SynchronizedAdapter) adapter).setEnableSynchronized(true);
        }
        o.a(oVar);
        o.b(this.f316394b, false, "setAdapter", 0L, 4, null);
    }
}
