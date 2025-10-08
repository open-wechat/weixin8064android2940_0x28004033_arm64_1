package eb3;

import android.view.MenuItem;
import com.tencent.mm.plugin.mv.ui.free.MusicMvFreeMakerPreviewUI;

/* loaded from: classes9.dex */
public final class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MusicMvFreeMakerPreviewUI f220145d;

    public x(MusicMvFreeMakerPreviewUI musicMvFreeMakerPreviewUI) {
        this.f220145d = musicMvFreeMakerPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f220145d.onBackPressed();
        return true;
    }
}
