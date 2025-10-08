package xk3;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.remittance.bankcard.ui.BankRemitSortView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.sc;

/* loaded from: classes10.dex */
public class u1 implements vw4.l {

    /* renamed from: a */
    public final /* synthetic */ BankRemitSortView f424528a;

    public u1(BankRemitSortView bankRemitSortView) {
        this.f424528a = bankRemitSortView;
    }

    @Override // vw4.l
    public View a(vw4.n nVar, View view, ViewGroup viewGroup, int i16, int i17, boolean z16, boolean z17) throws Throwable {
        BankRemitSortView bankRemitSortView = this.f424528a;
        Context context = bankRemitSortView.getContext();
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.k1, (ViewGroup) null);
            v1 v1Var = new v1(bankRemitSortView, null);
            v1Var.f424532b = (TextView) view.findViewById(R.id.bdd);
            v1Var.f424533c = (TextView) view.findViewById(R.id.az6);
            v1Var.f424531a = (CdnImageView) view.findViewById(R.id.az5);
            view.setTag(v1Var);
        }
        v1 v1Var2 = (v1) view.getTag();
        sc scVar = (sc) nVar.f387048b;
        if (scVar != null) {
            if (bankRemitSortView.f186282p && z16) {
                if (nVar.f387047a.equals("\u2606")) {
                    v1Var2.f424532b.setText(R.string.aes);
                } else {
                    v1Var2.f424532b.setText(nVar.f387047a);
                }
                v1Var2.f424532b.setVisibility(0);
            } else {
                v1Var2.f424532b.setVisibility(8);
            }
            v1Var2.f424531a.setUseSdcardCache(true);
            CdnImageView cdnImageView = v1Var2.f424531a;
            String str = scVar.f409782f;
            cdnImageView.c(str, -1, 0, 0, uf4.b.a(str));
            v1Var2.f424533c.setText(scVar.f409781e);
        } else {
            m2.s("MicroMsg.BankcardSortView", "elem is null: %s", Integer.valueOf(i16));
        }
        return view;
    }
}
