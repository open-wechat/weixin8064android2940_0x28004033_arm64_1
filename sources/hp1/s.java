package hp1;

import android.view.MenuItem;
import android.widget.AdapterView;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;

/* loaded from: classes10.dex */
public class s implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ CollectBillUI f264077d;

    public s(CollectBillUI collectBillUI) {
        this.f264077d = collectBillUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = (AdapterView.AdapterContextMenuInfo) menuItem.getMenuInfo();
            CollectBillUI collectBillUI = this.f264077d;
            ep1.g gVar = (ep1.g) collectBillUI.f90941e.getItemAtPosition(adapterContextMenuInfo.position);
            if (gVar != null) {
                String str = gVar.f222745a;
                long j16 = gVar.f222747c;
                collectBillUI.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectBillUI", "do delete, billid: %s, timestamp: %s", str, Long.valueOf(j16));
                ep1.w1 w1Var = new ep1.w1(str, collectBillUI.f90957x, j16);
                collectBillUI.f90955v = true;
                collectBillUI.doSceneForceProgress(w1Var);
            }
        }
    }
}
