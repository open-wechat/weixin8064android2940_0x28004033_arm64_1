package b13;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import rg0.j1;
import tw4.e1;

/* loaded from: classes13.dex */
public class t0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f11056a;

    /* renamed from: b, reason: collision with root package name */
    public final s0 f11057b;

    /* renamed from: c, reason: collision with root package name */
    public final Resources f11058c;

    public t0(Context context, s0 s0Var) {
        this.f11056a = context;
        this.f11057b = s0Var;
        this.f11058c = context.getResources();
    }

    public void a() {
        Object objL = j1.u().d().l(67590, null);
        if (!(objL == null ? false : ((Boolean) objL).booleanValue())) {
            e1.G(this.f11056a, this.f11058c.getString(R.string.f48231gh0), "", false, new n0(this), new o0(this));
            j1.u().d().w(67590, Boolean.TRUE);
            return;
        }
        s0 s0Var = this.f11057b;
        if (s0Var != null) {
            com.tencent.mm.plugin.location.ui.impl.o0 o0Var = (com.tencent.mm.plugin.location.ui.impl.o0) s0Var;
            o0Var.Y.f419294y = o0Var.f136063i.f136134f.getZoom();
            o0Var.f136058d.finish();
        }
    }
}
