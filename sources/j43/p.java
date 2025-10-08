package j43;

import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.ui.widget.dialog.l3;
import nt0.n8;

/* loaded from: classes7.dex */
public class p implements l3 {

    /* renamed from: a */
    public final /* synthetic */ String f276740a;

    /* renamed from: b */
    public final /* synthetic */ u f276741b;

    public p(u uVar, String str) {
        this.f276741b = uVar;
        this.f276740a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        u uVar = this.f276741b;
        MassSendMsgUI massSendMsgUI = uVar.f276767a;
        String str = this.f276740a;
        massSendMsgUI.f139774r = str;
        uVar.f276768b.A();
        uVar.getClass();
        h43.y yVar = new h43.y();
        yVar.f259053m = uVar.f276773g;
        yVar.f259054n = uVar.f276774h.size();
        yVar.f259051h = str;
        yVar.f259055o = 1;
        h43.g0 g0Var = new h43.g0(yVar, uVar.f276775i, 0);
        n8.e().g(g0Var);
        MassSendMsgUI massSendMsgUI2 = uVar.f276767a;
        uVar.f276772f = tw4.e1.P(massSendMsgUI2, massSendMsgUI2.getString(R.string.yv), massSendMsgUI2.getString(R.string.iin), true, true, new q(uVar, g0Var));
    }
}
