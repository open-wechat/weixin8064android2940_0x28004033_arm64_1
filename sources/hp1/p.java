package hp1;

import android.view.View;
import android.widget.AdapterView;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;

/* loaded from: classes10.dex */
public class p implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollectBillUI f264038d;

    public p(CollectBillUI collectBillUI) {
        this.f264038d = collectBillUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        if (i16 < 0 || i16 >= adapterView.getAdapter().getCount()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CollectBillUI", "illegal position: %s, count: %s", Integer.valueOf(i16), Integer.valueOf(adapterView.getAdapter().getCount()));
            return false;
        }
        CollectBillUI collectBillUI = this.f264038d;
        collectBillUI.f90951r.b(view, i16, j16, collectBillUI, collectBillUI.D);
        return true;
    }
}
