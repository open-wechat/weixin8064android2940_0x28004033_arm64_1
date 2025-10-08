package hk1;

import android.view.MenuItem;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;

/* loaded from: classes3.dex */
public final class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BizPCRecentReadUI f262347d;

    public c0(BizPCRecentReadUI bizPCRecentReadUI) {
        this.f262347d = bizPCRecentReadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f262347d.finish();
        return true;
    }
}
