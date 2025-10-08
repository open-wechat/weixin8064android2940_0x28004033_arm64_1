package com.tencent.mm.chatroom.ui;

import java.util.HashMap;

/* loaded from: classes9.dex */
public class db implements tw4.o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectServiceNotifySenderUI f61206d;

    public db(SelectServiceNotifySenderUI selectServiceNotifySenderUI) {
        this.f61206d = selectServiceNotifySenderUI;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        boolean zEquals = "\u2191".equals(str);
        SelectServiceNotifySenderUI selectServiceNotifySenderUI = this.f61206d;
        if (zEquals) {
            selectServiceNotifySenderUI.f61048e.setSelection(0);
            return;
        }
        HashMap map = selectServiceNotifySenderUI.f61052i.f61395m;
        int iIntValue = map.containsKey(str) ? ((Integer) map.get(str)).intValue() : -1;
        if (iIntValue != -1) {
            selectServiceNotifySenderUI.f61048e.setSelection(iIntValue);
        }
    }
}
