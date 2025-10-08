package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class g1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f261805d;

    public g1(p1 p1Var) {
        this.f261805d = p1Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        x event = (x) obj;
        p1 p1Var = this.f261805d;
        p1Var.f261874e.getClass();
        kotlin.jvm.internal.o.g(event, "event");
        m2.j("Finder.LoaderEventMachine", "transfer event:" + event + " refreshEvent:null loadMoreEvent:null", null);
        m2.j("Finder.DataMerger", "receive transferResult:" + event + " event:" + event, null);
        if (!(event instanceof r) || ((ArrayList) p1Var.f261870a.f261755d).isEmpty()) {
            p1.a(p1Var, event);
        } else {
            m2.j("Finder.DataMerger", "ignore firstScreen data!", null);
        }
        return oh5.f0.f319900a;
    }
}
