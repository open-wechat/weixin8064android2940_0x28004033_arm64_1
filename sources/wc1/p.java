package wc1;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.ui.record.WAGameRecordShareUI;

/* loaded from: classes6.dex */
public final class p implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ WAGameRecordShareUI f390446d;

    public p(WAGameRecordShareUI wAGameRecordShareUI) {
        this.f390446d = wAGameRecordShareUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f390446d.finish();
        return true;
    }
}
