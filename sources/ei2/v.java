package ei2;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import f12.m2;
import pp2.w9;
import wq4.er2;

/* loaded from: classes9.dex */
public final class v implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ x f221588a;

    /* renamed from: b */
    public final /* synthetic */ er2 f221589b;

    /* renamed from: c */
    public final /* synthetic */ String f221590c;

    public v(x xVar, er2 er2Var, String str) {
        this.f221588a = xVar;
        this.f221589b = er2Var;
        this.f221590c = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        er2 er2Var = this.f221589b;
        String str2 = this.f221590c;
        if (z16) {
            w9 w9Var = (w9) n0.c(w9.class);
            x xVar = this.f221588a;
            AppCompatActivity activity = xVar.getActivity();
            Activity context = xVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            ((m2) w9Var).da(activity, er2Var, jzVar != null ? jzVar.J3() : null, str2);
        }
        com.tencent.mm.sdk.platformtools.m2.j(d05.o.TAG, "addQuickShare: bOk=" + z16 + ", username=" + str2 + ", themeId=" + er2Var.f398438g, null);
    }
}
