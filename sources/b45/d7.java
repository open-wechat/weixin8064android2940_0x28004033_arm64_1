package b45;

import android.view.MenuItem;
import com.tencent.mm.ui.transmit.ShareImageSelectorUI;

/* loaded from: classes9.dex */
public class d7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareImageSelectorUI f12030d;

    public d7(ShareImageSelectorUI shareImageSelectorUI) {
        this.f12030d = shareImageSelectorUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ShareImageSelectorUI.f197674n;
        this.f12030d.N6();
        return false;
    }
}
