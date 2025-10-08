package rs2;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.fts.ui.FTSWXPayNotifyUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import wq4.hl5;
import wq4.jh5;
import wq4.t50;

/* loaded from: classes9.dex */
public class z1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f349199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f349200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a2 f349201f;

    public z1(a2 a2Var, LinearLayout linearLayout, Context context) {
        this.f349201f = a2Var;
        this.f349199d = linearLayout;
        this.f349200e = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/item/FTSWXPayRelatedFuncDataItem$FTSWXPayServiceNotifyContentViewItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int iIntValue = ((Integer) this.f349199d.getTag()).intValue();
        a2 a2Var = this.f349201f;
        if (a2Var.f348973b.f348993q.size() > iIntValue && iIntValue >= 0) {
            hl5 hl5Var = (hl5) a2Var.f348973b.f348993q.get(iIntValue);
            Context context = this.f349200e;
            if (context instanceof FTSWXPayNotifyUI) {
                FTSWXPayNotifyUI fTSWXPayNotifyUI = (FTSWXPayNotifyUI) context;
                fTSWXPayNotifyUI.getClass();
                m2.j("MicroMsg.FTS.FTSServiceNotifyUI", "jump to wxpay module, name: %s, controlinfo type: %s", hl5Var.f400890d, Integer.valueOf(hl5Var.f400891e.f410503d));
                t50 t50Var = hl5Var.f400891e;
                if (t50Var != null && t50Var.f410503d == 2 && t50Var.f410505f != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("key_not_goto_launcher_ui_when_back", true);
                    vm4.l lVar = (vm4.l) bv4.n0.c(vm4.l.class);
                    AppCompatActivity context2 = fTSWXPayNotifyUI.getContext();
                    jh5 jh5Var = hl5Var.f400891e.f410505f;
                    ((gf4.g) lVar).getClass();
                    com.tencent.mm.plugin.wallet_core.utils.y1.c(context2, jh5Var, bundle);
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/item/FTSWXPayRelatedFuncDataItem$FTSWXPayServiceNotifyContentViewItem$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
