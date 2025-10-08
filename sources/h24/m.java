package h24;

import android.view.MenuItem;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.plugin.story.ui.album.StoryAlbumUI;

/* loaded from: classes4.dex */
public final class m implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StoryAlbumUI f258560d;

    public m(StoryAlbumUI storyAlbumUI) {
        this.f258560d = storyAlbumUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        FragmentActivity activity = this.f258560d.getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }
}
