package qt2;

import android.view.MenuItem;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;

/* loaded from: classes10.dex */
public class r4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImagePreviewUI f340005d;

    public r4(ImagePreviewUI imagePreviewUI) {
        this.f340005d = imagePreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ImagePreviewUI.S1;
        this.f340005d.S6();
        return true;
    }
}
