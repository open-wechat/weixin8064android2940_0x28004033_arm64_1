package pb3;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import java.util.List;

/* loaded from: classes4.dex */
public final class p implements ws4.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MvvmList f326471a;

    public p(MvvmList mvvmList) {
        this.f326471a = mvvmList;
    }

    @Override // ws4.b
    public void handleEvent(List eventList) {
        kotlin.jvm.internal.o.g(eventList, "eventList");
        ah0.v.V(new o(eventList, this.f326471a));
    }
}
