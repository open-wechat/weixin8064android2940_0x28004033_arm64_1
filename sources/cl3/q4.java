package cl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerShowMsgXmlUI;

/* loaded from: classes.dex */
public final class q4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerShowMsgXmlUI f24934d;

    public q4(RepairerShowMsgXmlUI repairerShowMsgXmlUI) {
        this.f24934d = repairerShowMsgXmlUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f24934d.finish();
        return true;
    }
}
