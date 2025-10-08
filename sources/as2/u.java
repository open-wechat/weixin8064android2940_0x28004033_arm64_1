package as2;

import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyListUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class u implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyListUI f8988d;

    /* renamed from: e */
    public final /* synthetic */ x f8989e;

    public u(ForceNotifyListUI forceNotifyListUI, x xVar) {
        this.f8988d = forceNotifyListUI;
        this.f8989e = xVar;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        ForceNotifyListUI forceNotifyListUI = this.f8988d;
        m2.j(forceNotifyListUI.f129139e, "OnLongClick!", null);
        o55.r rVar = new o55.r(forceNotifyListUI.getContext());
        x xVar = this.f8989e;
        int[] iArr = forceNotifyListUI.f129145n;
        rVar.g(view, 0, 0L, xVar, xVar, iArr[0], iArr[1]);
        ie0.a.i(true, this, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyListUI$ForceNotifyViewHolder$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
