package hu4;

import android.view.MenuItem;
import com.tencent.mm.sns_compose.SnsWithTaUI;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SnsWithTaUI f265252d;

    public e(SnsWithTaUI snsWithTaUI) {
        this.f265252d = snsWithTaUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f265252d.onBackPressed();
        return true;
    }
}
