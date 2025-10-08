package as2;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.forcenotify.ui.ForceNotifyAcceptUIOld;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class q implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ForceNotifyAcceptUIOld f8979d;

    /* renamed from: e */
    public final /* synthetic */ String f8980e;

    public q(ForceNotifyAcceptUIOld forceNotifyAcceptUIOld, String str) {
        this.f8979d = forceNotifyAcceptUIOld;
        this.f8980e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/forcenotify/ui/ForceNotifyAcceptUIOld$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ForceNotifyAcceptUIOld forceNotifyAcceptUIOld = this.f8979d;
        String string = forceNotifyAcceptUIOld.getString(R.string.yv);
        ForceNotifyAcceptUIOld forceNotifyAcceptUIOld2 = this.f8979d;
        forceNotifyAcceptUIOld.f129138g = tw4.e1.P(forceNotifyAcceptUIOld, string, forceNotifyAcceptUIOld2.getString(R.string.zq), true, false, o.f8974d);
        r3 r3Var = forceNotifyAcceptUIOld2.f129138g;
        if (r3Var != null) {
            r3Var.show();
        }
        new yr2.d(this.f8980e).j().s(new p(forceNotifyAcceptUIOld2));
        ie0.a.h(this, "com/tencent/mm/plugin/forcenotify/ui/ForceNotifyAcceptUIOld$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
