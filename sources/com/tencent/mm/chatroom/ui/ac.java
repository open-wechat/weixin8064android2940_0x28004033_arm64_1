package com.tencent.mm.chatroom.ui;

import android.os.Bundle;
import android.util.Pair;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.tencent.mm.accessibility.uitl.AccUtil;
import java.util.HashMap;

/* loaded from: classes12.dex */
public class ac extends AccessibilityNodeProvider {

    /* renamed from: a */
    public final /* synthetic */ bc f61106a;

    public ac(bc bcVar) {
        this.f61106a = bcVar;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int i16) {
        bc bcVar = this.f61106a;
        bcVar.getClass();
        if (AccUtil.INSTANCE.isAccessibilityEnabled()) {
            return bc.b(bcVar, i16);
        }
        return null;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int i16, int i17, Bundle bundle) {
        bc bcVar = this.f61106a;
        bcVar.getClass();
        if (!AccUtil.INSTANCE.isAccessibilityEnabled()) {
            return false;
        }
        HashMap map = (HashMap) bcVar.W;
        if (!map.containsKey(Integer.valueOf(i16))) {
            return false;
        }
        if (i17 == AccessibilityNodeInfo.AccessibilityAction.ACTION_ACCESSIBILITY_FOCUS.getId()) {
            int i18 = bcVar.U;
            if (i16 == i18) {
                return false;
            }
            if (i18 != Integer.MIN_VALUE) {
                bcVar.e(i18, 65536);
            }
            bcVar.U = i16;
            bcVar.invalidate();
            bcVar.e(bcVar.U, 32768);
            return false;
        }
        if (i17 == AccessibilityNodeInfo.AccessibilityAction.ACTION_CLEAR_ACCESSIBILITY_FOCUS.getId()) {
            if (!(i16 == bcVar.U)) {
                return false;
            }
            bcVar.U = Integer.MIN_VALUE;
            bcVar.invalidate();
            bcVar.e(i16, 65536);
        } else {
            if (i17 != AccessibilityNodeInfo.AccessibilityAction.ACTION_CLICK.getId()) {
                return false;
            }
            Pair pair = (Pair) map.get(Integer.valueOf(i16));
            if (pair != null) {
                bcVar.c((km.a) pair.first);
            }
        }
        return true;
    }
}
