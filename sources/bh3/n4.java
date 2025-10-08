package bh3;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.qqmail.ui.ReadMailUI;

/* loaded from: classes6.dex */
public class n4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ReadMailUI f16061d;

    public n4(ReadMailUI readMailUI) {
        this.f16061d = readMailUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        ReadMailUI readMailUI = this.f16061d;
        if (readMailUI.f145713g == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ReadMailUI", "mailObject is null!", null);
            return true;
        }
        String[] stringArray = readMailUI.getResources().getStringArray(R.array.x);
        ReadMailUI readMailUI2 = this.f16061d;
        tw4.e1.h(readMailUI2, null, stringArray, readMailUI2.getResources().getString(R.string.hrr), false, new m4(this));
        return false;
    }
}
