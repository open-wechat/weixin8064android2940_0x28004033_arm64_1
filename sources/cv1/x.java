package cv1;

import android.view.MenuItem;
import com.tencent.mm.plugin.emojicapture.ui.StickerPreviewUI;

/* loaded from: classes10.dex */
public final class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ StickerPreviewUI f206429d;

    public x(StickerPreviewUI stickerPreviewUI) {
        this.f206429d = stickerPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f206429d.finish();
        return true;
    }
}
