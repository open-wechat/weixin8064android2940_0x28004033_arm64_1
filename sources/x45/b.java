package x45;

import android.view.MenuItem;
import com.tencent.mm.ui.websearch.WebSearchVoiceUI;

/* loaded from: classes12.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchVoiceUI f419992d;

    public b(WebSearchVoiceUI webSearchVoiceUI) {
        this.f419992d = webSearchVoiceUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f419992d.finish();
        return true;
    }
}
