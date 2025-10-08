package km2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import lm2.g;
import lm2.i;
import lm2.j;

/* loaded from: classes2.dex */
public final class d implements j {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f291484a;

    public d() {
        ArrayList arrayList = new ArrayList();
        this.f291484a = arrayList;
        arrayList.add(new rm2.a());
        arrayList.add(new rm2.b());
    }

    @Override // lm2.j
    public void a(String taskId, g from, g to5) {
        o.g(taskId, "taskId");
        o.g(from, "from");
        o.g(to5, "to");
        m2.j("Finder.FinderPostStageMonitor", "PostLog transfer from:" + i.a(from) + ", to:" + i.a(to5), null);
        Iterator it = this.f291484a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).a(taskId, from, to5);
        }
    }

    @Override // lm2.j
    public void b(String taskId, g beginStage) {
        o.g(taskId, "taskId");
        o.g(beginStage, "beginStage");
        m2.j("Finder.FinderPostStageMonitor", "PostLog begin:" + i.a(beginStage), null);
        Iterator it = this.f291484a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).b(taskId, beginStage);
        }
    }

    @Override // lm2.j
    public void c(String taskId, g endStage) {
        o.g(taskId, "taskId");
        o.g(endStage, "endStage");
        m2.j("Finder.FinderPostStageMonitor", "PostLog end:" + i.a(endStage), null);
        Iterator it = this.f291484a.iterator();
        while (it.hasNext()) {
            ((j) it.next()).c(taskId, endStage);
        }
    }
}
