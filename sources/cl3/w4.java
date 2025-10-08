package cl3;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerSportUI;
import com.tencent.mm.storage.i9;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Calendar;

/* loaded from: classes7.dex */
public final class w4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerSportUI f24996d;

    public w4(RepairerSportUI repairerSportUI) {
        this.f24996d = repairerSportUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerSportUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        RepairerSportUI repairerSportUI = this.f24996d;
        Integer numG = wk5.h0.g(((MMEditText) repairerSportUI.findViewById(R.id.owl)).getText().toString());
        int iIntValue = numG != null ? numG.intValue() : 1;
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        long j16 = 1000;
        ((l14.w) ((m14.e) bv4.n0.c(m14.e.class))).aa("", "gh_43f2581f6fd6", (int) (calendar.getTimeInMillis() / j16), (int) (System.currentTimeMillis() / j16), iIntValue, i9.e0(), 1);
        co.a.makeText((Context) repairerSportUI, R.string.f46451w9, 0).show();
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerSportUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
