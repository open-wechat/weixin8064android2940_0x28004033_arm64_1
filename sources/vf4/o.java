package vf4;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.cashier.WcPayCashierDialog;
import com.tencent.mm.plugin.wallet_core.utils.y1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.ui.z1;
import java.util.LinkedList;
import wq4.g86;
import wq4.jh5;
import wq4.nm6;
import wq4.q66;

/* loaded from: classes4.dex */
public class o extends z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q66 f381449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayCashierDialog f381450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(WcPayCashierDialog wcPayCashierDialog, q66 q66Var) {
        super(false);
        this.f381450e = wcPayCashierDialog;
        this.f381449d = q66Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        q66 q66Var = this.f381449d;
        m2.j("MicroMsg.WcPayCashierDialog", "click item: %s", q66Var.f408076n.f402374e);
        jh5 jh5Var = q66Var.f408076n;
        if (jh5Var.f402373d == 13 && jh5Var.f402380n != null && "fetchfavordialog".equals(jh5Var.f402374e)) {
            WcPayCashierDialog wcPayCashierDialog = this.f381450e;
            j0 j0Var = new j0(wcPayCashierDialog.H);
            if (q66Var.f408076n.f402380n.f398841f.size() > 0 && ((nm6) q66Var.f408076n.f402380n.f398841f.get(0)).f405813x != null) {
                LinkedList<q66> linkedList = ((nm6) q66Var.f408076n.f402380n.f398841f.get(0)).f405813x.f395042e;
                g86 g86Var = q66Var.f408076n.f402380n.f398839d.f396431d;
                if (g86Var != null) {
                    y1.k(j0Var.f381438e, g86Var, null, Boolean.FALSE);
                }
                if (linkedList != null && !linkedList.isEmpty()) {
                    for (q66 q66Var2 : linkedList) {
                        View viewInflate = View.inflate(j0Var.getContext(), R.layout.f45622d92, null);
                        TextView textView = (TextView) viewInflate.findViewById(R.id.ppm);
                        TextView textView2 = (TextView) viewInflate.findViewById(R.id.ppk);
                        LinkedList linkedList2 = q66Var2.f408070e;
                        if (linkedList2 != null && linkedList2.size() >= 1) {
                            LinkedList linkedList3 = q66Var2.f408070e;
                            y1.j(textView, (g86) linkedList3.get(0));
                            if (linkedList3.size() >= 2) {
                                y1.j(textView2, (g86) linkedList3.get(1));
                            }
                        }
                        j0Var.f381440g.addView(viewInflate);
                    }
                }
            }
            j0Var.setOnDismissListener(new n(this));
            j0Var.show();
            wcPayCashierDialog.hide();
        }
    }
}
