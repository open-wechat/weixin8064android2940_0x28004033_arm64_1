package bh3;

import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.MailAddrListUI;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public class t1 extends xg3.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MailAddrListUI f16122a;

    public t1(MailAddrListUI mailAddrListUI) {
        this.f16122a = mailAddrListUI;
    }

    @Override // xg3.y
    public void a() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MailAddrListUI", "sync addr complete", null);
        MailAddrListUI mailAddrListUI = this.f16122a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = mailAddrListUI.f145656e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        List listE = mailAddrListUI.f145659h.e(null);
        mailAddrListUI.f145661m = listE;
        if (listE.size() == 0) {
            mailAddrListUI.f145657f.setText(R.string.ixb);
            mailAddrListUI.f145657f.setVisibility(0);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(mailAddrListUI.getString(R.string.hjk));
        sb6.append(((HashMap) mailAddrListUI.f145660i.f15959e).size() > 0 ? "(" + ((HashMap) mailAddrListUI.f145660i.f15959e).size() + ")" : "");
        mailAddrListUI.setMMTitle(sb6.toString());
        String[] stringArrayExtra = mailAddrListUI.getIntent().getStringArrayExtra("INIT_SELECTED_ADDRS_INTENT_EXTRA");
        if (stringArrayExtra != null) {
            HashSet hashSet = new HashSet();
            for (String str : stringArrayExtra) {
                String[] strArrSplit = str.split(" ");
                if (strArrSplit.length == 2) {
                    hashSet.add(strArrSplit[1]);
                }
            }
            for (xg3.u uVar : mailAddrListUI.f145661m) {
                if (hashSet.contains(uVar.f423519f)) {
                    ((HashMap) mailAddrListUI.f145660i.f15959e).put(uVar.f423519f, uVar);
                }
            }
        }
        mailAddrListUI.f145660i.notifyDataSetChanged();
    }
}
