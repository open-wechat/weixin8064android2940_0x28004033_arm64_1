package p44;

import android.view.MenuItem;
import com.tencent.mm.plugin.test.ExMainSettings;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class g implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ExMainSettings f324397d;

    public g(ExMainSettings exMainSettings) {
        this.f324397d = exMainSettings;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f324397d.finish();
        return false;
    }
}
