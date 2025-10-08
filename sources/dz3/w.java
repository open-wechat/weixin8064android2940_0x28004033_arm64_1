package dz3;

import android.view.MenuItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import tw4.t4;

/* loaded from: classes4.dex */
public final class w implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f217632d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f217633e;

    public w(d0 d0Var, boolean z16) {
        this.f217632d = d0Var;
        this.f217633e = z16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        SnsMethodCalculate.markStartTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$2");
        kotlin.jvm.internal.o.g(menuItem, "menuItem");
        d0 d0Var = this.f217632d;
        o0 o0Var = p1.f293214a;
        d05.e.launch$default(d0Var, kotlinx.coroutines.internal.b0.f293133a, null, new v(d0Var, menuItem, this.f217633e, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("onMMMenuItemSelected", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.ImproveToolBarUIC$setupBottomSheet$2");
    }
}
