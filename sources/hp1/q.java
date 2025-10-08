package hp1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.collect.ui.CollectBillListUI;
import com.tencent.mm.plugin.collect.ui.CollectBillUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CollectBillUI f264053d;

    public q(CollectBillUI collectBillUI) {
        this.f264053d = collectBillUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent(this.f264053d.getContext(), (Class<?>) CollectBillListUI.class);
        CollectBillUI collectBillUI = this.f264053d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(collectBillUI, arrayList.toArray(), "com/tencent/mm/plugin/collect/ui/CollectBillUI$5", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        collectBillUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(collectBillUI, "com/tencent/mm/plugin/collect/ui/CollectBillUI$5", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return false;
    }
}
