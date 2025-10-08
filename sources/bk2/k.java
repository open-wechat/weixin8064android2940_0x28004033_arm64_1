package bk2;

import android.content.res.Resources;
import android.view.ViewGroup;
import md2.k4;

/* loaded from: classes3.dex */
public final class k extends com.tencent.mm.plugin.finder.live.plugin.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(ViewGroup root, aj0.c statusMonitor) throws Resources.NotFoundException {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        root.setOnClickListener(new j(this, root));
        k4 k4Var = k4.f304092a;
        k4Var.f(this, false);
        k4Var.e(this);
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
