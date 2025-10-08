package sz0;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.account.friend.ui.FindMContactInviteUI;
import com.tencent.wxmm.v2helper;
import java.util.ArrayList;
import java.util.LinkedList;
import rz0.p1;

/* loaded from: classes13.dex */
public class a0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMContactInviteUI f359699d;

    public a0(FindMContactInviteUI findMContactInviteUI) {
        this.f359699d = findMContactInviteUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        FindMContactInviteUI findMContactInviteUI = this.f359699d;
        if (findMContactInviteUI.f68914u == 1) {
            StringBuilder sb6 = new StringBuilder();
            rg0.j1.b();
            sb6.append(rg0.m.e());
            sb6.append(",");
            sb6.append(a0.class.getName());
            sb6.append(",R300_500_QQ,");
            rg0.j1.b();
            sb6.append(rg0.m.f("R300_500_QQ"));
            sb6.append(",3");
            l01.a.b(10645, sb6.toString());
        } else {
            StringBuilder sb7 = new StringBuilder();
            rg0.j1.b();
            sb7.append(rg0.m.e());
            sb7.append(",");
            sb7.append(a0.class.getName());
            sb7.append(",R300_500_phone,");
            rg0.j1.b();
            sb7.append(rg0.m.f("R300_500_phone"));
            sb7.append(",3");
            l01.a.b(10645, sb7.toString());
        }
        s1 s1VarD = rg0.j1.d();
        y yVar = new y(this);
        findMContactInviteUI.f68912s = yVar;
        s1VarD.a(v2helper.EMethodSetSendToNetworkOn, yVar);
        findMContactInviteUI.f68904h = tw4.e1.P(findMContactInviteUI.getContext(), findMContactInviteUI.getString(R.string.f46545yv), findMContactInviteUI.getString(R.string.cgj), true, true, new z(this));
        rz0.m0 m0Var = findMContactInviteUI.f68903g;
        String str = findMContactInviteUI.f68911r;
        m0Var.getClass();
        ArrayList arrayList = new ArrayList();
        int i17 = 0;
        while (true) {
            LinkedList linkedList = (LinkedList) m0Var.f350965h;
            if (i17 >= linkedList.size()) {
                rg0.j1.d().g(new p1(str, arrayList));
                return;
            } else {
                if (m0Var.f350966i[i17] == 2) {
                    arrayList.add(((String[]) linkedList.get(i17))[0]);
                }
                i17++;
            }
        }
    }
}
