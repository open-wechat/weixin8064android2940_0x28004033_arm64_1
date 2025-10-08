package pm1;

import android.view.MenuItem;
import com.tencent.mm.plugin.card.sharecard.ui.CardConsumeSuccessUI;

/* loaded from: classes13.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardConsumeSuccessUI f328750d;

    public g(CardConsumeSuccessUI cardConsumeSuccessUI) {
        this.f328750d = cardConsumeSuccessUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CardConsumeSuccessUI cardConsumeSuccessUI = this.f328750d;
        cardConsumeSuccessUI.finish();
        int i16 = CardConsumeSuccessUI.G;
        cardConsumeSuccessUI.M6(0);
        return true;
    }
}
