package ep1;

import android.content.res.Resources;
import android.text.InputFilter;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.aa.ui.LaunchAAUI;
import com.tencent.mm.plugin.aa.ui.l5;
import com.tencent.mm.plugin.aa.ui.o5;
import java.util.ArrayList;
import java.util.HashMap;
import tw4.u7;

/* loaded from: classes7.dex */
public final class d extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f222726d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hx2.a f222727e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(f fVar, hx2.a aVar) {
        super(false);
        this.f222726d = fVar;
        this.f222727e = aVar;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View v16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(v16, "v");
        b bVar = this.f222726d.f222738g;
        if (bVar != null) {
            l5 l5Var = (l5) bVar;
            LaunchAAUI launchAAUI = l5Var.f68521b.f68539d;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "importGroupSolitatireData\uff1a%s", Integer.valueOf(launchAAUI.f68322i));
            launchAAUI.f68343w1 = 1;
            hx2.a aVar = this.f222727e;
            launchAAUI.f68346x1 = aVar;
            String strJ = iz0.o.j(200, aVar.H);
            launchAAUI.f68330q.setFilters(new InputFilter[]{new o5(launchAAUI, strJ.length() > 100 ? strJ.length() : 100)});
            launchAAUI.f68330q.setText(strJ);
            ArrayList arrayList = launchAAUI.f68349y1;
            arrayList.clear();
            ArrayList arrayList2 = launchAAUI.f68351z1;
            arrayList2.clear();
            ((HashMap) launchAAUI.R).clear();
            launchAAUI.H.clear();
            ((ArrayList) launchAAUI.A1).clear();
            launchAAUI.f68323l1 = 2;
            launchAAUI.f68331q1 = "";
            launchAAUI.A.setVisibility(8);
            launchAAUI.f68347y.setVisibility(0);
            launchAAUI.f68350z.setVisibility(0);
            if (launchAAUI.A.getVisibility() == 0) {
                launchAAUI.f68344x.setClickable(false);
            } else {
                launchAAUI.f68344x.setClickable(true);
            }
            HashMap mapH = iz0.o.h(launchAAUI.f68346x1);
            for (int i16 = 1; i16 <= mapH.size(); i16++) {
                hx2.b bVar2 = (hx2.b) mapH.get(Integer.valueOf(i16));
                if (bVar2 != null) {
                    arrayList.add(bVar2.f265584a);
                    arrayList2.add(bVar2.f265588e);
                }
            }
            launchAAUI.w7();
            launchAAUI.p7();
            launchAAUI.o7();
            u7.e(launchAAUI.getContext(), launchAAUI.getContext().getString(R.string.ga8), R.raw.icons_outlined_done);
            l5Var.f68520a.o();
        }
    }
}
