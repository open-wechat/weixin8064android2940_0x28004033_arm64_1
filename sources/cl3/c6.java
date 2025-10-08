package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerWebSearchTemplateUI;

/* loaded from: classes.dex */
public final class c6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerWebSearchTemplateUI f24787d;

    public c6(RepairerWebSearchTemplateUI repairerWebSearchTemplateUI) {
        this.f24787d = repairerWebSearchTemplateUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24787d.finish();
        return false;
    }
}
