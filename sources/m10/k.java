package m10;

import android.view.MenuItem;
import com.tencent.mm.feature.forward.ui.PreviewProfileUI;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ PreviewProfileUI f301942d;

    public k(PreviewProfileUI previewProfileUI) {
        this.f301942d = previewProfileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f301942d.finish();
        return true;
    }
}
