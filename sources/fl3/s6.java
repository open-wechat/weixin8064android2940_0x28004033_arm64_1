package fl3;

import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.demo.RepairerXmlToJSONDemoUI;

/* loaded from: classes.dex */
public final class s6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerXmlToJSONDemoUI f231479d;

    public s6(RepairerXmlToJSONDemoUI repairerXmlToJSONDemoUI) {
        this.f231479d = repairerXmlToJSONDemoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f231479d.finish();
        return false;
    }
}
