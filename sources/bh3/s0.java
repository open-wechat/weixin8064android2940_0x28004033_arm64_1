package bh3;

import android.view.MenuItem;
import com.tencent.mm.plugin.qqmail.ui.CompressPreviewUI;

/* loaded from: classes6.dex */
public class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CompressPreviewUI f16104d;

    public s0(CompressPreviewUI compressPreviewUI) {
        this.f16104d = compressPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f16104d.onKeyDown(4, null);
        return true;
    }
}
