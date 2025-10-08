package b45;

import android.view.MenuItem;
import com.tencent.mm.ui.transmit.RetransmitPreviewUI;

/* loaded from: classes.dex */
public class p2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ RetransmitPreviewUI f12261d;

    public p2(RetransmitPreviewUI retransmitPreviewUI) {
        this.f12261d = retransmitPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f12261d.finish();
        return true;
    }
}
