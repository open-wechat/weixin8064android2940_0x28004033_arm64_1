package to2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import g32.t2;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.fo2;
import wq4.mo3;

/* loaded from: classes2.dex */
public final class n0 implements t2 {

    /* renamed from: a */
    public final /* synthetic */ r0 f366304a;

    /* renamed from: b */
    public final /* synthetic */ int f366305b;

    /* renamed from: c */
    public final /* synthetic */ int f366306c;

    public n0(r0 r0Var, int i16, int i17) {
        this.f366304a = r0Var;
        this.f366305b = i16;
        this.f366306c = i17;
    }

    @Override // g32.t2
    public boolean a(int i16, int i17, mo3 resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        return false;
    }

    @Override // g32.t2
    public void b(g32.r2 request) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(request, "request");
        BaseFinderFeed[] baseFinderFeedArrB3 = this.f366304a.B3(this.f366305b, j42.y.b(this.f366306c), 32767);
        boolean z16 = true;
        if (baseFinderFeedArrB3 != null) {
            arrayList = new ArrayList(baseFinderFeedArrB3.length);
            for (BaseFinderFeed baseFinderFeed : baseFinderFeedArrB3) {
                fo2 fo2Var = new fo2();
                fo2Var.set(0, Long.valueOf(baseFinderFeed.getFeedObject().getId()));
                fo2Var.set(1, baseFinderFeed.c0());
                arrayList.add(fo2Var);
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null && !arrayList.isEmpty()) {
            z16 = false;
        }
        request.set(35, z16 ? null : new LinkedList(arrayList));
    }

    @Override // g32.t2
    public boolean c() {
        return false;
    }

    @Override // g32.t2
    public void d() {
    }
}
