package com.tencent.mm.ui.conversation;

import android.content.res.Resources;
import com.tencent.mm.ui.LauncherUI;

/* loaded from: classes9.dex */
public class w implements r93.b {
    public w(BaseConversationUI baseConversationUI) {
    }

    @Override // r93.b
    public boolean d() {
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI == null || launcherUI.V6() == null) {
            return false;
        }
        return launcherUI.V6().j();
    }

    @Override // r93.b
    public boolean e() {
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI != null) {
            return launcherUI.Y6() || launcherUI.L6();
        }
        return false;
    }

    @Override // r93.b
    public int f() {
        return LauncherUI.getCurrentTabIndex();
    }

    @Override // r93.b
    public void g(int i16, int i17) throws Resources.NotFoundException {
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI == null || launcherUI.V6() == null) {
            return;
        }
        launcherUI.V6().k(i16, i17);
    }

    @Override // r93.b
    public void h(int i16) throws Resources.NotFoundException {
        LauncherUI launcherUI = LauncherUI.getInstance();
        if (launcherUI == null || launcherUI.V6() == null) {
            return;
        }
        launcherUI.V6().l(i16);
    }
}
