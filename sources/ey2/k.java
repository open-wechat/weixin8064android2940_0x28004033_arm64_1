package ey2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.honey_pay.ui.HoneyPayCardManagerUI;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import rf4.z1;

/* loaded from: classes4.dex */
public class k implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HoneyPayCardManagerUI f224550d;

    public k(HoneyPayCardManagerUI honeyPayCardManagerUI) {
        this.f224550d = honeyPayCardManagerUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ArrayList<Bankcard> arrayListA;
        z1 z1Var = (z1) obj;
        HoneyPayCardManagerUI honeyPayCardManagerUI = this.f224550d;
        honeyPayCardManagerUI.hideLoading();
        String str = honeyPayCardManagerUI.f133794e;
        if (z1Var == null || !z1Var.f345215g) {
            m2.s(str, "bind query fail, use default bankcardList", null);
            arrayListA = rf4.l1.a(false);
        } else {
            arrayListA = z1Var.f345209a;
            Bankcard bankcard = z1Var.f345211c;
            if (bankcard != null) {
                arrayListA.add(0, bankcard);
            }
            Bankcard bankcard2 = z1Var.f345210b;
            if (bankcard2 != null) {
                arrayListA.add(0, bankcard2);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Bankcard bankcard3 : arrayListA) {
            if (bankcard3.J0()) {
                m2.j(str, "remove honey card %s", bankcard3.field_bindSerial);
            } else {
                arrayList.add(bankcard3);
            }
        }
        AppCompatActivity context = honeyPayCardManagerUI.getContext();
        Bankcard bankcard4 = honeyPayCardManagerUI.H;
        String string = honeyPayCardManagerUI.getString(R.string.fx8);
        String string2 = honeyPayCardManagerUI.getString(R.string.fx7);
        j jVar = new j(this, arrayList);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 2, true);
        i1Var.f198461i = new com.tencent.mm.plugin.wallet_core.ui.c1(arrayList, context, new HashMap(), i1Var, false, false, "");
        i1Var.f198469q = jVar;
        i1Var.P1 = true;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.d56, (ViewGroup) null);
        if (!x8.K0(string)) {
            ((TextView) viewInflate.findViewById(R.id.agb)).setText(string);
        }
        if (x8.K0(string2)) {
            View viewFindViewById = viewInflate.findViewById(R.id.aga);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/wallet_core/ui/WalletBankcardBottomSheetHelper", "showBankcardBottomSheet", "(Landroid/content/Context;Ljava/util/List;Lcom/tencent/mm/plugin/wallet_core/model/Bankcard;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/tencent/mm/ui/base/MMMenuListener$OnMMMenuItemSelectedListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/wallet_core/ui/WalletBankcardBottomSheetHelper", "showBankcardBottomSheet", "(Landroid/content/Context;Ljava/util/List;Lcom/tencent/mm/plugin/wallet_core/model/Bankcard;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;Lcom/tencent/mm/ui/base/MMMenuListener$OnMMMenuItemSelectedListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ((TextView) viewInflate.findViewById(R.id.aga)).setText(string2);
        }
        i1Var.r(viewInflate, false);
        if (bankcard4 != null) {
            for (int i16 = 0; i16 < arrayList.size(); i16++) {
                if (((Bankcard) arrayList.get(i16)).field_bindSerial.equals(bankcard4.field_bindSerial)) {
                    i1Var.R1 = i16;
                }
            }
        }
        i1Var.u();
        honeyPayCardManagerUI.U = null;
        return null;
    }
}
