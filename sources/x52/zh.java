package x52;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class zh implements tw4.t4 {
    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        s00.x0 x0Var = (s00.x0) bv4.n0.c(s00.x0.class);
        StringBuilder sb6 = new StringBuilder("{\"liveEntryScene\":");
        sb6.append(menuItem != null ? Integer.valueOf(menuItem.getItemId()) : null);
        sb6.append(",\"liveObjectExportId\":\"\"}");
        ((com.tencent.mm.feature.finder.live.v4) x0Var).hc("nativeShareToGameLive", "wx95a3a4d7c627e07d", sb6.toString(), true);
    }
}
