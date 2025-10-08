package w45;

import android.view.MenuItem;
import com.tencent.mm.ui.voicesearch.SearchConversationResultUI;

/* loaded from: classes7.dex */
public class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SearchConversationResultUI f388928d;

    public g(SearchConversationResultUI searchConversationResultUI) {
        this.f388928d = searchConversationResultUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f388928d.finish();
        return true;
    }
}
