package bh3;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.MailAddrListUI;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class v1 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MailAddrListUI f16133d;

    public v1(MailAddrListUI mailAddrListUI) {
        this.f16133d = mailAddrListUI;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        String str;
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/qqmail/ui/MailAddrListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        MailAddrListUI mailAddrListUI = this.f16133d;
        c2 c2Var = mailAddrListUI.f145660i;
        xg3.u uVar = (xg3.u) c2Var.f15960f.f145661m.get(i16 - mailAddrListUI.f145658g.getHeaderViewsCount());
        String str2 = uVar.f423519f;
        HashMap map = (HashMap) c2Var.f15959e;
        if (map.containsKey(str2)) {
            map.remove(str2);
        } else {
            map.put(str2, uVar);
        }
        c2Var.notifyDataSetChanged();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(mailAddrListUI.getString(R.string.hjk));
        if (((HashMap) mailAddrListUI.f145660i.f15959e).size() > 0) {
            str = "(" + ((HashMap) mailAddrListUI.f145660i.f15959e).size() + ")";
        } else {
            str = "";
        }
        sb6.append(str);
        mailAddrListUI.setMMTitle(sb6.toString());
        ie0.a.h(this, "com/tencent/mm/plugin/qqmail/ui/MailAddrListUI$3", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
