package w60;

import android.view.MenuItem;
import com.tencent.mm.feature.openmsg.ui.OpenMsgUI;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class h implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenMsgUI f389122d;

    public h(OpenMsgUI openMsgUI) {
        this.f389122d = openMsgUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f389122d.finish();
        return true;
    }
}
