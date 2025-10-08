package bh3;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.PrepareBindXMailUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d3 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PrepareBindXMailUI f15970d;

    public d3(PrepareBindXMailUI prepareBindXMailUI) {
        this.f15970d = prepareBindXMailUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/PrepareBindXMailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        PrepareBindXMailUI prepareBindXMailUI = this.f15970d;
        if (x8.K0(prepareBindXMailUI.f145708o) || prepareBindXMailUI.f145708o.equals(prepareBindXMailUI.f145707n)) {
            PrepareBindXMailUI.K6(prepareBindXMailUI);
        } else {
            tw4.e1.t(prepareBindXMailUI, prepareBindXMailUI.getString(R.string.bfx), "", new c3(this), null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/PrepareBindXMailUI$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
