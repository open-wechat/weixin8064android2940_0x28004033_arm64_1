package b12;

import android.content.Context;
import android.content.Intent;
import wq4.il0;

/* loaded from: classes7.dex */
public class u implements com.tencent.mm.ui.widget.dialog.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ il0 f10932a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f10933b;

    public u(il0 il0Var, Context context) {
        this.f10932a = il0Var;
        this.f10933b = context;
    }

    @Override // com.tencent.mm.ui.widget.dialog.f
    public void a() {
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 1);
        intent.putExtra("map_indoor_support", 1);
        il0 il0Var = this.f10932a;
        if (il0Var != null) {
            intent.putExtra("kwebmap_slat", il0Var.f401689f);
            intent.putExtra("kwebmap_lng", il0Var.f401687d);
            intent.putExtra("Kwebmap_locaion", il0Var.f401693m);
        }
        intent.putExtra("kShowshare", false);
        intent.putExtra("key_drawer_allow_no_poiid", true);
        oq4.l.j(this.f10933b, oa.b.LOCATION, ".ui.RedirectUI", intent, null);
    }
}
