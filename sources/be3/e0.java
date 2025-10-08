package be3;

import android.view.MenuItem;
import com.tencent.mm.plugin.palm.ui.PalmPrintMainUI;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class e0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PalmPrintMainUI f14730d;

    public e0(PalmPrintMainUI palmPrintMainUI) {
        this.f14730d = palmPrintMainUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.palmPrintMainUI", "click BackBtn", null);
        this.f14730d.onBackPressed();
        return true;
    }
}
