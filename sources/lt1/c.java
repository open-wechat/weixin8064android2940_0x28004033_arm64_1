package lt1;

import android.view.MenuItem;
import com.tencent.mm.plugin.eggspring.ui.SpringCardActivity;

/* loaded from: classes9.dex */
public final class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SpringCardActivity f300312d;

    public c(SpringCardActivity springCardActivity) {
        this.f300312d = springCardActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f300312d.finish();
        return true;
    }
}
