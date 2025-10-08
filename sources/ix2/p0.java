package ix2;

import android.view.View;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.groupsolitaire.ui.GroupSolitatireEditUI;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.picker.CustomDatePicker;
import com.tencent.rtmp.TXLiveConstants;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Locale;

/* loaded from: classes13.dex */
public class p0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GroupSolitatireEditUI f274961d;

    public p0(GroupSolitatireEditUI groupSolitatireEditUI) {
        this.f274961d = groupSolitatireEditUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        CustomDatePicker customDatePicker;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = GroupSolitatireEditUI.V;
        GroupSolitatireEditUI groupSolitatireEditUI = this.f274961d;
        groupSolitatireEditUI.U6();
        View view2 = groupSolitatireEditUI.f133767w;
        if ((view2 instanceof MMEditText) && (view2.getParent() instanceof RelativeLayout)) {
            ((RelativeLayout) groupSolitatireEditUI.f133767w.getParent()).setTag(1);
        }
        m mVar = new m(groupSolitatireEditUI);
        CustomDatePicker customDatePicker2 = mVar.f274952i;
        int year = customDatePicker2 != null ? customDatePicker2.getYear() : 0;
        CustomDatePicker customDatePicker3 = mVar.f274952i;
        int month = customDatePicker3 != null ? customDatePicker3.getMonth() : 0;
        CustomDatePicker customDatePicker4 = mVar.f274952i;
        int dayOfMonth = customDatePicker4 != null ? customDatePicker4.getDayOfMonth() : 0;
        mVar.f274953m = new o0(this);
        if (year >= 0 && month >= 0 && dayOfMonth >= 0 && (customDatePicker = mVar.f274952i) != null) {
            int iMax = Math.max(month - 1, 0);
            com.tencent.mm.ui.widget.picker.w0 w0Var = (com.tencent.mm.ui.widget.picker.w0) customDatePicker.f198831d;
            w0Var.d(year, iMax, dayOfMonth);
            w0Var.i();
            w0Var.h();
            customDatePicker.b();
        }
        Locale locale = Locale.US;
        Calendar calendar = Calendar.getInstance(locale);
        calendar.set(TXLiveConstants.PLAY_EVT_CHANGE_RESOLUTION, 0, 1);
        CustomDatePicker customDatePicker5 = mVar.f274952i;
        if (customDatePicker5 != null) {
            customDatePicker5.setMinDate(calendar.getTimeInMillis());
        }
        Calendar calendar2 = Calendar.getInstance(locale);
        calendar2.set(2029, 11, 31);
        CustomDatePicker customDatePicker6 = mVar.f274952i;
        if (customDatePicker6 != null) {
            customDatePicker6.setMaxDate(calendar2.getTimeInMillis());
        }
        if (mVar.f274947d != null) {
            CustomDatePicker customDatePicker7 = mVar.f274952i;
            if (customDatePicker7 != null) {
                customDatePicker7.b();
            }
            mVar.f274947d.show();
        }
        groupSolitatireEditUI.P6(0);
        ie0.a.h(this, "com/tencent/mm/plugin/groupsolitaire/ui/GroupSolitatireEditUI$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
