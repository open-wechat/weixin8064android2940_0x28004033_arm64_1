package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerNewXmlUI;

/* loaded from: classes.dex */
public final class l3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerNewXmlUI f24883d;

    public l3(RepairerNewXmlUI repairerNewXmlUI) {
        this.f24883d = repairerNewXmlUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24883d.finish();
        return false;
    }
}
