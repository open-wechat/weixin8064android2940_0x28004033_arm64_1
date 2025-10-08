package td1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import com.tencent.mm.plugin.websearch.d1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import mh4.d2;
import mh4.w0;
import sb0.a2;
import tb0.v0;

/* loaded from: classes9.dex */
public class v implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f363675d;

    public v(w wVar) {
        this.f363675d = wVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView$SearchViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.AppBrandDesktopView", "AppbrandDesktop search jump to AppBrandSearchUI", null);
        System.currentTimeMillis();
        if (((w0) bv4.n0.c(w0.class)) != null) {
            w wVar = this.f363675d;
            AppBrandDesktopView appBrandDesktopView = wVar.f363676d;
            appBrandDesktopView.Y1.t(12, true, appBrandDesktopView.Z1.e() == 2, null);
            d2 d2Var = new d2();
            d2Var.f305076b = 42;
            d2Var.f305077c = 262208;
            AppBrandDesktopView appBrandDesktopView2 = wVar.f363676d;
            String str = appBrandDesktopView2.f85844s2;
            d2Var.D = appBrandDesktopView2.Y1.a();
            d2Var.A = !((a2) ((v0) bv4.n0.c(v0.class))).aa(42, 262208);
            ((d1) ((w0) bv4.n0.c(w0.class))).fa(wVar.f363676d.f85827b2, d2Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView$SearchViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
