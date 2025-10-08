package j43;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final String f276672d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f276673e;

    public f0(k0 k0Var, String str) {
        this.f276673e = k0Var;
        this.f276672d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnSendAgainClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h43.y yVarQ0 = h43.k0.da().q0(this.f276672d);
        String strE = yVarQ0.e();
        k0 k0Var = this.f276673e;
        String strT = k0.t(k0Var, strE);
        int iC = h43.k0.fa().c();
        if (x8.K0(strT)) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(k0Var.f276712t);
            r1Var.t(k0Var.f276712t.getResources().getString(R.string.m6e));
            r1Var.n(k0Var.f276712t.getResources().getString(R.string.f46425vi));
            r1Var.l(new d0(this));
            r1Var.o();
        } else if (k0Var.f276715w > iC) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var2 = new com.tencent.mm.ui.widget.dialog.r1(k0Var.f276712t);
            r1Var2.t(k0Var.f276712t.getResources().getString(R.string.m69, Integer.valueOf(iC)));
            r1Var2.n(k0Var.f276712t.getResources().getString(R.string.f46425vi));
            r1Var2.l(new e0(this));
            r1Var2.o();
        } else {
            Intent intent = new Intent(k0Var.f276712t, (Class<?>) MassSendMsgUI.class);
            intent.putExtra("mass_send_contact_list", k0.t(k0Var, yVarQ0.e()));
            intent.putExtra("mass_send_again", true);
            k0Var.f276712t.startActivityForResult(intent, 1);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/masssend/ui/MassSendHistoryAdapter$OnSendAgainClickListener", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
