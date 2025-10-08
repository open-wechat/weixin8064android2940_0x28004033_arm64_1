package p22;

import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.dialog.z0;
import d05.z;
import fk2.f3;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class g implements z0 {

    /* renamed from: a */
    public final /* synthetic */ h f323765a;

    public g(h hVar) {
        this.f323765a = hVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public final void onShow() {
        bv4.m mVarC = n0.c(f3.class);
        o.f(mVarC, "getService(...)");
        f3 f3Var = (f3) mVarC;
        AppCompatActivity context = this.f323765a.f441035d;
        o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a(context).a(jz.class) : null;
        f3.Ma(f3Var, 0, "poi_detail_panel", "", jzVar != null ? jzVar.J3() : null, null, 16, null);
    }
}
