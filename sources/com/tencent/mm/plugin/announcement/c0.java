package com.tencent.mm.plugin.announcement;

import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.tools.w3;

/* loaded from: classes6.dex */
public class c0 implements w3 {

    /* renamed from: d */
    public final /* synthetic */ RoomCardUI f70345d;

    public c0(RoomCardUI roomCardUI) {
        this.f70345d = roomCardUI;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        RoomCardUI roomCardUI = this.f70345d;
        if (i16 <= 0) {
            ViewGroup viewGroup = (ViewGroup) roomCardUI.findViewById(R.id.mcm);
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -1;
            viewGroup.requestLayout();
            return;
        }
        ViewGroup viewGroup2 = (ViewGroup) roomCardUI.findViewById(R.id.mcm);
        ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
        if (-1 == layoutParams2.height) {
            layoutParams2.width = -1;
            layoutParams2.height = viewGroup2.getHeight() - i16;
            viewGroup2.requestLayout();
        }
    }
}
