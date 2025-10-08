package as2;

import android.view.View;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyShowUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class i0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ yr2.c f8943d;

    /* renamed from: e */
    public final /* synthetic */ ForceNotifyShowUI f8944e;

    public i0(yr2.c cVar, ForceNotifyShowUI forceNotifyShowUI) {
        this.f8943d = cVar;
        this.f8944e = forceNotifyShowUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/ForceNotifyShowUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.d(view);
        this.f8943d.k(view);
        ForceNotifyShowUI forceNotifyShowUI = this.f8944e;
        forceNotifyShowUI.f129154q = false;
        forceNotifyShowUI.f129155r = false;
        forceNotifyShowUI.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyShowUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
