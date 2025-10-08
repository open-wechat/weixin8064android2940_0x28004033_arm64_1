package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import com.tencent.mm.ui.base.preference.NormalIconPreference;

/* loaded from: classes.dex */
public class v9 extends NormalIconPreference {
    public final /* synthetic */ com.tencent.mm.storage.d3 Q1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v9(SeeRoomOwnerManagerUI seeRoomOwnerManagerUI, Context context, com.tencent.mm.storage.d3 d3Var) {
        super(context, null);
        this.Q1 = d3Var;
    }

    @Override // com.tencent.mm.ui.base.preference.IconPreference, com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(this.D1, this.Q1.h1(), 0.15f);
        this.D1.setVisibility(0);
    }
}
