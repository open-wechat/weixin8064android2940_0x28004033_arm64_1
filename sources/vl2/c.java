package vl2;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.ui.sample.FinderSampleDynamicTabUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderSampleDynamicTabUI f384293d;

    public c(FinderSampleDynamicTabUI finderSampleDynamicTabUI) {
        this.f384293d = finderSampleDynamicTabUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSampleDynamicTabUI activity = this.f384293d;
        o.g(activity, "activity");
        c1 c1VarA = z.f207384a.a(activity).a(a.class);
        o.f(c1VarA, "get(...)");
        FinderTabUIC.b4((FinderTabUIC) c1VarA, 3, 0, 2, null);
    }
}
