package r85;

import android.view.MenuItem;
import com.tencent.mm.voipmp.support.VoipDetailActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ VoipDetailActivity f343402d;

    public e(VoipDetailActivity voipDetailActivity) {
        this.f343402d = voipDetailActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f343402d.finish();
        return false;
    }
}
