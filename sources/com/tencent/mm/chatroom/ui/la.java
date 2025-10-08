package com.tencent.mm.chatroom.ui;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class la implements tw4.o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectMemberUI f61369d;

    public la(SelectMemberUI selectMemberUI) {
        this.f61369d = selectMemberUI;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        boolean zEquals = "\u2191".equals(str);
        SelectMemberUI selectMemberUI = this.f61369d;
        if (zEquals) {
            selectMemberUI.f61031e.setSelection(0);
            return;
        }
        HashMap map = selectMemberUI.f61037n.f61104n;
        int iIntValue = map.containsKey(str) ? ((Integer) map.get(str)).intValue() : -1;
        if (iIntValue != -1) {
            selectMemberUI.f61031e.setSelection(iIntValue);
        }
    }
}
