package com.tencent.mm.ui.contact;

import java.util.HashMap;

/* loaded from: classes7.dex */
public class c7 implements tw4.o9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f193708d;

    public c7(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f193708d = onlyChatContactMgrUI;
    }

    @Override // tw4.o9
    public void Q0(String str) {
        boolean zEquals = "\u2191".equals(str);
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f193708d;
        if (zEquals) {
            onlyChatContactMgrUI.f193577e.setSelection(0);
            return;
        }
        HashMap map = onlyChatContactMgrUI.f193578f.f193883o;
        int iIntValue = map.get(str) == null ? -1 : ((Integer) map.get(str)).intValue();
        if (iIntValue != -1) {
            onlyChatContactMgrUI.f193577e.setSelection(iIntValue);
        }
    }
}
