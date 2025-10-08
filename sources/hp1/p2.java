package hp1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.i84;

/* loaded from: classes10.dex */
public final class p2 extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f264042d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ep1.a3 f264043e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ep1.b3 f264044f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(q2 q2Var, ep1.a3 a3Var, ep1.b3 b3Var) {
        super(false);
        this.f264042d = q2Var;
        this.f264043e = a3Var;
        this.f264044f = b3Var;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) {
        kotlin.jvm.internal.o.g(v16, "v");
        vc5.g.c("MicroMsg.WalletCollectQrCodeMultiShopUIC", "multiShopChangeBtn onclick");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25983, 18, 2);
        ep1.a3 a3Var = this.f264043e;
        LinkedList shop_list = a3Var.U;
        kotlin.jvm.internal.o.f(shop_list, "shop_list");
        q2 q2Var = this.f264042d;
        q2Var.getClass();
        int size = shop_list.size();
        String[] strArr = new String[size];
        int i16 = 0;
        for (int i17 = 0; i17 < size; i17++) {
            strArr[i17] = "";
        }
        int size2 = shop_list.size();
        for (int i18 = 0; i18 < size2; i18++) {
            String shop_name = ((i84) shop_list.get(i18)).f401408e;
            kotlin.jvm.internal.o.f(shop_name, "shop_name");
            strArr[i18] = shop_name;
        }
        if (size == 0) {
            vc5.g.c("MicroMsg.WalletCollectQrCodeMultiShopUIC", "get optionalPickerDataArr fail!");
            return;
        }
        com.tencent.mm.ui.widget.picker.b0 b0Var = new com.tencent.mm.ui.widget.picker.b0(q2Var.getActivity(), strArr);
        View viewInflate = LayoutInflater.from(q2Var.getActivity()).inflate(R.layout.aob, (ViewGroup) null);
        ((TextView) viewInflate.findViewById(R.id.q0l)).setText(a3Var.V);
        b0Var.g(viewInflate);
        LinkedList shop_list2 = a3Var.U;
        kotlin.jvm.internal.o.f(shop_list2, "shop_list");
        long j16 = a3Var.T;
        q2Var.getClass();
        int size3 = shop_list2.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size3) {
                break;
            }
            if (j16 == ((i84) shop_list2.get(i19)).f401407d) {
                i16 = i19;
                break;
            }
            i19++;
        }
        b0Var.i(i16);
        b0Var.f198850t = new o2(b0Var, a3Var, this.f264044f, q2Var);
        b0Var.l();
    }
}
