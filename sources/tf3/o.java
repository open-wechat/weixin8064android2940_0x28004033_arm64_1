package tf3;

import android.content.DialogInterface;
import android.widget.CheckBox;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.plugin.profile.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import nt0.q7;
import r53.i3;
import r53.p3;
import rg0.j1;

/* loaded from: classes7.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CheckBox f364277d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f364278e;

    public o(a0 a0Var, CheckBox checkBox) {
        this.f364278e = a0Var;
        this.f364277d = checkBox;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        q7 q7VarC;
        a0 a0Var = this.f364278e;
        d3 d3Var = a0Var.f364244e;
        nh5.a.g(null, d3Var != null);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(d3Var.h1(), true);
        if (d3VarN == null || x8.K0(d3VarN.h1())) {
            d3VarN = d3Var;
        }
        d3VarN.H2();
        if (d3.d4(d3Var.h1())) {
            p3 p3Var = (p3) n0.c(p3.class);
            String strH1 = d3Var.h1();
            ((lo.h) p3Var).getClass();
            mo.c cVar = new mo.c(true);
            cVar.a(new rx0.w(strH1, 1));
            q7VarC = cVar;
        } else {
            q7VarC = lo.b.c(d3VarN);
        }
        if (q7VarC != null) {
            mo.a aVar = (mo.a) q7VarC;
            ((ArrayList) aVar.f306019c).add(new r(a0Var));
            MMActivity mMActivity = a0Var.f364243d;
            ((mo.c) aVar).b(mMActivity, mMActivity.getString(R.string.f46545yv), mMActivity.getString(R.string.f46576zq), true, false, null);
        }
        if (q7VarC == null) {
            m2.e("MicroMsg.ProfileMenuManager", "dealSetBlack iContactCallbackFactory is null????", null);
        } else {
            ((ArrayList) ((mo.a) q7VarC).f306017a).add(new h(this));
        }
        l1.fa(a0Var.f364243d.getIntent(), 14, 3, a0Var.f364244e.h1());
    }
}
