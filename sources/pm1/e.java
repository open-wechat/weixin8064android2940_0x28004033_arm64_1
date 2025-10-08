package pm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeCodeUI;

/* loaded from: classes13.dex */
public class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardConsumeCodeUI f328748d;

    public e(CardConsumeCodeUI cardConsumeCodeUI) {
        this.f328748d = cardConsumeCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CardConsumeCodeUI cardConsumeCodeUI = this.f328748d;
        cardConsumeCodeUI.setResult(-1);
        cardConsumeCodeUI.finish();
        return true;
    }
}
