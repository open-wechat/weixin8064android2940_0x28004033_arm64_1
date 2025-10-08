package fl0;

import com.tencent.matrix.batterycanary.monitor.feature.JiffiesMonitorFeature$JiffiesSnapshot;
import java.util.Iterator;

/* loaded from: classes11.dex */
public final class r4 implements ph5.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Iterable f231171a;

    public r4(Iterable iterable) {
        this.f231171a = iterable;
    }

    @Override // ph5.s0
    public Object a(Object obj) {
        return ((JiffiesMonitorFeature$JiffiesSnapshot.ThreadJiffiesSnapshot) obj).f33981e;
    }

    @Override // ph5.s0
    public Iterator b() {
        return this.f231171a.iterator();
    }
}
