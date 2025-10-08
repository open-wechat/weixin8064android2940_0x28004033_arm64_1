package as2;

import android.view.View;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUIOld;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyAcceptUIOld f8982d;

    public r(ForceNotifyAcceptUIOld forceNotifyAcceptUIOld) {
        this.f8982d = forceNotifyAcceptUIOld;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/ForceNotifyAcceptUIOld$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ForceNotifyAcceptUIOld forceNotifyAcceptUIOld = this.f8982d;
        m2.j(forceNotifyAcceptUIOld.f129136e, "Cancel!", null);
        forceNotifyAcceptUIOld.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyAcceptUIOld$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
