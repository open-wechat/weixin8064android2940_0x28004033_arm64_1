package xf4;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.ui.view.BankCardSelectSortView;
import com.tencent.mm.pluginsdk.ui.applet.CdnImageView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class m implements vw4.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BankCardSelectSortView f423089a;

    public m(BankCardSelectSortView bankCardSelectSortView) {
        this.f423089a = bankCardSelectSortView;
    }

    @Override // vw4.l
    public View a(vw4.n nVar, View view, ViewGroup viewGroup, int i16, int i17, boolean z16, boolean z17) throws Throwable {
        BankCardSelectSortView bankCardSelectSortView = this.f423089a;
        Context context = bankCardSelectSortView.getContext();
        if (view == null) {
            view = LayoutInflater.from(context).inflate(R.layout.f44293k1, (ViewGroup) null);
            view.setImportantForAccessibility(2);
            o oVar = new o(null);
            oVar.f423100b = (TextView) view.findViewById(R.id.bdd);
            oVar.f423101c = (TextView) view.findViewById(R.id.az6);
            oVar.f423099a = (CdnImageView) view.findViewById(R.id.az5);
            view.setTag(oVar);
        }
        o oVar2 = (o) view.getTag();
        if (bankCardSelectSortView.f186282p && z16) {
            oVar2.f423100b.setText(nVar.f387047a);
            oVar2.f423100b.setContentDescription(bankCardSelectSortView.getContext().getString(R.string.kgj, nVar.f387047a));
            oVar2.f423100b.setVisibility(0);
        } else {
            oVar2.f423100b.setVisibility(8);
        }
        n nVar2 = (n) nVar.f387048b;
        oVar2.f423101c.setText(nVar2.f423094c);
        if (x8.K0(nVar2.f423092a)) {
            oVar2.f423099a.setImageBitmap(null);
        } else {
            oVar2.f423099a.setUseSdcardCache(true);
            oVar2.f423099a.c(nVar2.f423092a, -1, 0, 0, nVar2.f423093b);
        }
        return view;
    }
}
