package d54;

import android.view.MenuItem;
import com.tencent.mm.plugin.textstatus.conversation.ui.TextStatusGreetingActivity;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusGreetingActivity f208210d;

    public b(TextStatusGreetingActivity textStatusGreetingActivity) {
        this.f208210d = textStatusGreetingActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        o.g(it, "it");
        this.f208210d.onBackPressed();
        return true;
    }
}
