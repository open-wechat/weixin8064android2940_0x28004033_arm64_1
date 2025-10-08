package com.tencent.mm.chatroom.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes7.dex */
public class RoomClearHistoryPreference extends Preference {
    public boolean K;
    public View L;

    public RoomClearHistoryPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        kq1.a aVar = (kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class));
        aVar.Wc(view);
        aVar.pe(view, "clear_history_room_button");
        aVar.da(view, new g6(this));
        aVar.ae(view, 8, 26501);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        this.L = viewG;
        return viewG;
    }

    public RoomClearHistoryPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public RoomClearHistoryPreference(Context context) {
        super(context);
    }
}
