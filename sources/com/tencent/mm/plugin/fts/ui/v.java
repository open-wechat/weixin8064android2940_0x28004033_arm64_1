package com.tencent.mm.plugin.fts.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.OpenIMSearchFriendtLogStruct;

/* loaded from: classes9.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSAddWw f129860d;

    public v(FTSAddWw fTSAddWw) {
        this.f129860d = fTSAddWw;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        OpenIMSearchFriendtLogStruct openIMSearchFriendtLogStruct = new OpenIMSearchFriendtLogStruct();
        FTSAddWw fTSAddWw = this.f129860d;
        openIMSearchFriendtLogStruct.p(fTSAddWw.G);
        openIMSearchFriendtLogStruct.f56873e = 2L;
        openIMSearchFriendtLogStruct.k();
        fTSAddWw.finish();
        return true;
    }
}
