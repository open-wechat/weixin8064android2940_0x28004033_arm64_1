package cl3;

import android.view.View;
import com.tencent.mm.autogen.events.ExtStepCountEvent;
import com.tencent.mm.plugin.repairer.ui.RepairerSportUI;
import dl.w8;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class z4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSportUI f25028d;

    public z4(RepairerSportUI repairerSportUI) {
        this.f25028d = repairerSportUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerSportUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ExtStepCountEvent extStepCountEvent = new ExtStepCountEvent();
        extStepCountEvent.f51559g.f214339a = 2;
        extStepCountEvent.e();
        String str = this.f25028d.e;
        StringBuilder sb6 = new StringBuilder("getconfig:  ");
        w8 w8Var = extStepCountEvent.f51560h;
        sb6.append(w8Var.f214449c);
        sb6.append(' ');
        sb6.append(w8Var.f214447a);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerSportUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
