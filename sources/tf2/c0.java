package tf2;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.plugin.finder.music.FinderQQMusicFollowHeaderView;
import com.tencent.mm.protocal.protobuf.FinderObject;
import tw4.t4;

/* loaded from: classes2.dex */
public final class c0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ FinderQQMusicFollowHeaderView f364197d;

    public c0(FinderQQMusicFollowHeaderView finderQQMusicFollowHeaderView) {
        this.f364197d = finderQQMusicFollowHeaderView;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        if (itemId == 1001) {
            intent.putExtra("key_finder_post_router", 2);
        } else if (itemId == 1002) {
            intent.putExtra("key_finder_post_router", 3);
        }
        FinderObject finderObject = this.f364197d.f114532h;
        if (finderObject != null) {
            finderObject.getRefObjectId();
        }
    }
}
