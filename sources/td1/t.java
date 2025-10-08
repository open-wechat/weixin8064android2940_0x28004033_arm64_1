package td1;

import android.view.View;
import com.tencent.mm.plugin.appbrand.widget.desktop.AppBrandDesktopView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public class t implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f363671d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f363672e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f363673f;

    public t(u uVar, z zVar, n0 n0Var) {
        this.f363673f = uVar;
        this.f363671d = zVar;
        this.f363672e = n0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView$ItemAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u uVar = this.f363673f;
        AppBrandDesktopView appBrandDesktopView = uVar.f363674d;
        if (appBrandDesktopView.W1) {
            m2.j("MicroMsg.AppBrandDesktopView", "inLongPress, return", null);
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView$ItemAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        } else {
            appBrandDesktopView.Y1.i(this.f363671d.getAdapterPosition() - (uVar.f363674d.f85829d2 ? 1 : 0), this.f363672e, true);
            ie0.a.h(this, "com/tencent/mm/plugin/appbrand/widget/desktop/AppBrandDesktopView$ItemAdapter$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        }
    }
}
