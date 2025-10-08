package j43;

import com.tencent.mm.R;
import com.tencent.mm.plugin.masssend.ui.MassSendMsgUI;
import com.tencent.mm.ui.widget.dialog.l3;
import nt0.n8;

/* loaded from: classes7.dex */
public class o implements l3 {

    /* renamed from: a */
    public final /* synthetic */ u f276737a;

    public o(u uVar) {
        this.f276737a = uVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public void a() {
        h43.y yVar = new h43.y();
        u uVar = this.f276737a;
        yVar.f259053m = uVar.f276773g;
        yVar.f259054n = uVar.f276774h.size();
        t tVar = uVar.f276769c;
        yVar.f259051h = tVar.f276761w;
        yVar.f259055o = 34;
        yVar.f259056p = tVar.f392605k;
        h43.g0 g0Var = new h43.g0(yVar, uVar.f276775i, 0);
        n8.e().g(g0Var);
        MassSendMsgUI massSendMsgUI = uVar.f276767a;
        uVar.f276772f = tw4.e1.P(massSendMsgUI, massSendMsgUI.getString(R.string.yv), uVar.f276767a.getString(R.string.iin), true, true, new n(this, g0Var));
        uVar.f276769c.stop();
    }
}
