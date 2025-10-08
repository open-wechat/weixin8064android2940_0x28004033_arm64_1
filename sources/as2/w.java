package as2;

import android.view.View;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyListUI f8995d;

    /* renamed from: e */
    public final /* synthetic */ x f8996e;

    public w(ForceNotifyListUI forceNotifyListUI, x xVar) {
        this.f8995d = forceNotifyListUI;
        this.f8996e = xVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String str = this.f8995d.f129139e;
        x xVar = this.f8996e;
        m2.j(str, "resetView onClick! username:%s", xVar.f9002h);
        ((xr2.l0) bv4.n0.c(xr2.l0.class)).Ma(xVar.f9002h);
        xVar.f9001g.animate().rotation(360.0f).setDuration(300L).withEndAction(new v(xVar)).start();
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
