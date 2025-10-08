package tv1;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import tw4.t4;

/* loaded from: classes.dex */
public class f implements t4 {

    /* renamed from: d */
    public final /* synthetic */ MMActivity f367161d;

    public f(MMActivity mMActivity) {
        this.f367161d = mMActivity;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            Intent intent = new Intent();
            intent.putExtra("query_source_type", 9);
            intent.putExtra("query_media_type", 1);
            intent.putExtra("max_select_count", 1);
            oq4.l.n(this.f367161d, "gallery", ".ui.AlbumPreviewUI", intent, 1001);
        }
    }
}
