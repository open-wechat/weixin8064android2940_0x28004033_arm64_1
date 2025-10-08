package com.tencent.mm.plugin.finder.activity.uic;

import android.content.Intent;
import android.view.MenuItem;
import org.json.JSONException;
import tw4.t4;

/* loaded from: classes2.dex */
public final class x implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderActivityParticipateUIC f96481d;

    public x(FinderActivityParticipateUIC finderActivityParticipateUIC) {
        this.f96481d = finderActivityParticipateUIC;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws JSONException {
        Intent intent = new Intent();
        int itemId = menuItem.getItemId();
        FinderActivityParticipateUIC finderActivityParticipateUIC = this.f96481d;
        if (itemId == 1001) {
            intent.putExtra("key_finder_post_router", 2);
        } else if (itemId == 1002) {
            intent.putExtra("key_finder_post_router", 3);
        } else if (itemId == 1031) {
            finderActivityParticipateUIC.M3();
            return;
        }
        finderActivityParticipateUIC.O3(intent);
    }
}
