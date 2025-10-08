package lt1;

import android.view.MenuItem;
import com.tencent.mm.plugin.eggspring.ui.SpringLuckyEggActivity;

/* loaded from: classes3.dex */
public final class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SpringLuckyEggActivity f300380d;

    public r(SpringLuckyEggActivity springLuckyEggActivity) {
        this.f300380d = springLuckyEggActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f300380d.finish();
        return true;
    }
}
