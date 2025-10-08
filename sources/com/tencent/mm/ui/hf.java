package com.tencent.mm.ui;

import android.content.Intent;
import android.os.Handler;
import com.tencent.mm.ui.conversation.MainUI;

/* loaded from: classes9.dex */
public class hf implements nx4.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f195709d;

    public hf(NewChattingTabUI newChattingTabUI) {
        this.f195709d = newChattingTabUI;
    }

    @Override // android.os.MessageQueue.IdleHandler
    public boolean queueIdle() {
        boolean z16;
        NewChattingTabUI newChattingTabUI = this.f195709d;
        try {
            z16 = true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.LauncherUI.NewChattingTabUI", e16, "", new Object[0]);
            new Handler().post(new gf(this, e16));
        }
        if (!newChattingTabUI.f185436a.isFinishing() && !newChattingTabUI.f185436a.isDestroyed()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "prepare chattingUI logic start", null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (newChattingTabUI.f185438c == null) {
                NewChattingTabUI.e(newChattingTabUI, new Intent().putExtra("Chat_User", ""), true);
                newChattingTabUI.f185438c.setVisibility(8);
                MainUI mainUI = (MainUI) ((HomeUI) newChattingTabUI.f185437b).f185171t.f185362o.get(0);
                if (mainUI != null) {
                    mainUI.Y();
                }
                tw4.m9.a(true, new Intent().putExtra("classname", LauncherUI.class.getName().concat("")));
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "prepare chattingUI logic use %dms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            return false;
        }
        Object[] objArr = new Object[1];
        if (!newChattingTabUI.f185436a.isDestroyed() && !newChattingTabUI.f185436a.isFinishing()) {
            z16 = false;
        }
        objArr[0] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "prepare chattingUI but activity finished isDestroyed[%b]", objArr);
        return false;
    }
}
