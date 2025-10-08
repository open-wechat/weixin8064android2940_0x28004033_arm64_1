package hk1;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes3.dex */
public final class h0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ BizPCRecentReadUI f262364d;

    public h0(BizPCRecentReadUI bizPCRecentReadUI) {
        this.f262364d = bizPCRecentReadUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            BizPCRecentReadUI bizPCRecentReadUI = this.f262364d;
            m2.j(bizPCRecentReadUI.f88626e, "click close make sure", null);
            AppCompatActivity context = bizPCRecentReadUI.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            c1 c1VarA = d05.z.f207384a.a(context).a(o.class);
            kotlin.jvm.internal.o.f(c1VarA, "get(...)");
            o oVar = (o) c1VarA;
            AppCompatActivity context2 = bizPCRecentReadUI.getContext();
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            c1 c1VarA2 = d05.z.f207384a.a(context2).a(b0.class);
            kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
            bizPCRecentReadUI.K6(oVar.f262378e.f280507e, true, new g0(oVar));
        }
    }
}
