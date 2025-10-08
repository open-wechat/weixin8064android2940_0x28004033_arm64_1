package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.CDNGroupKeyConfigUI;

/* loaded from: classes.dex */
public final class j implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CDNGroupKeyConfigUI f24854d;

    public j(CDNGroupKeyConfigUI cDNGroupKeyConfigUI) {
        this.f24854d = cDNGroupKeyConfigUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24854d.finish();
        return false;
    }
}
