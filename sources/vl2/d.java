package vl2;

import androidx.lifecycle.c1;
import com.tencent.mm.plugin.finder.ui.sample.FinderSampleDynamicTabUI;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderTabUIC;
import d05.z;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSampleDynamicTabUI f384294d;

    public d(FinderSampleDynamicTabUI finderSampleDynamicTabUI) {
        this.f384294d = finderSampleDynamicTabUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderSampleDynamicTabUI activity = this.f384294d;
        o.g(activity, "activity");
        z zVar = z.f207384a;
        c1 c1VarA = zVar.a(activity).a(a.class);
        o.f(c1VarA, "get(...)");
        FinderTabUIC.b4((FinderTabUIC) c1VarA, 0, 0, 2, null);
        FinderTabUIC.b4((a) zVar.a(activity).a(a.class), r2.T3().size() - 1, 0, 2, null);
        FinderTabUIC.b4((a) zVar.a(activity).a(a.class), r0.T3().size() - 1, 0, 2, null);
    }
}
