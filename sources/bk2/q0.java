package bk2;

import android.content.res.Resources;
import android.view.ViewGroup;
import md2.k4;

/* loaded from: classes.dex */
public final class q0 extends com.tencent.mm.plugin.finder.live.plugin.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(ViewGroup root, aj0.c statusMonitor) throws Resources.NotFoundException {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        root.setOnClickListener(new c0(this, root));
        k4.f304092a.e(this);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }
}
