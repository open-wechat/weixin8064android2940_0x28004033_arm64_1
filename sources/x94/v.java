package x94;

import android.view.MenuItem;
import com.tencent.mm.plugin.topstory.ui.video.TopStoryBaseVideoUI;
import tw4.t4;

/* loaded from: classes7.dex */
public class v implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryBaseVideoUI f421752d;

    public v(TopStoryBaseVideoUI topStoryBaseVideoUI) {
        this.f421752d = topStoryBaseVideoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        s94.a aVar;
        if (menuItem.getItemId() == 2 && (aVar = this.f421752d.f165163y) != null) {
            aVar.B(true);
        }
    }
}
