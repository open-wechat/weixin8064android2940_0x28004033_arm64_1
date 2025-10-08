package wd3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.order.ui.MallOrderDetailInfoUI;
import tw4.e1;

/* loaded from: classes10.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallOrderDetailInfoUI f391219d;

    public d(MallOrderDetailInfoUI mallOrderDetailInfoUI) {
        this.f391219d = mallOrderDetailInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = MallOrderDetailInfoUI.C;
        MallOrderDetailInfoUI mallOrderDetailInfoUI = this.f391219d;
        e1.h(mallOrderDetailInfoUI, "", new String[]{mallOrderDetailInfoUI.getString(R.string.grm)}, "", false, new e(mallOrderDetailInfoUI));
        return true;
    }
}
