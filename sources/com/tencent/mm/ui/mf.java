package com.tencent.mm.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.OnLayoutChangedLinearLayout;
import com.tencent.mm.ui.tools.TestTimeForChatting;

/* loaded from: classes9.dex */
public class mf extends nx4.m {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NewChattingTabUI f195992d;

    public mf(NewChattingTabUI newChattingTabUI) {
        this.f195992d = newChattingTabUI;
    }

    @Override // nx4.m
    public void a() throws Resources.NotFoundException {
        NewChattingTabUI newChattingTabUI = this.f195992d;
        if (!newChattingTabUI.f185446k) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LauncherUI.NewChattingTabUI", "start chatting but last chatting does't be close!", null);
            newChattingTabUI.f(false);
        }
        if (newChattingTabUI.f185436a.isFinishing() || newChattingTabUI.f185436a.isPaused() || !newChattingTabUI.f185446k || !rg0.j1.b().m()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.LauncherUI.NewChattingTabUI", "[mStartChattingRunnable] pass! isPause:%s mChattingClosed:%s, account:%s", Boolean.valueOf(newChattingTabUI.f185436a.isPaused()), Boolean.valueOf(newChattingTabUI.f185446k), Boolean.valueOf(rg0.j1.b().m()));
            newChattingTabUI.f185453r = true;
            return;
        }
        newChattingTabUI.f185446k = false;
        Intent intentPutExtra = new Intent().putExtra("Chat_User", newChattingTabUI.f185443h);
        Bundle bundle = newChattingTabUI.f185444i;
        if (bundle != null) {
            intentPutExtra.putExtras(bundle);
        }
        intentPutExtra.putExtra("img_gallery_enter_from_chatting_ui", true);
        NewChattingTabUI.e(newChattingTabUI, intentPutExtra, false);
        if (newChattingTabUI.f185441f == null) {
            newChattingTabUI.f185441f = (OnLayoutChangedLinearLayout) newChattingTabUI.f185448m.getView().findViewById(R.id.bkb);
        }
        OnLayoutChangedLinearLayout onLayoutChangedLinearLayout = newChattingTabUI.f185441f;
        if (onLayoutChangedLinearLayout != null) {
            onLayoutChangedLinearLayout.setOnChattingLayoutChangedListener(newChattingTabUI.f185455t);
        }
        Object[] objArr = new Object[3];
        TestTimeForChatting testTimeForChatting = newChattingTabUI.f185438c;
        objArr[0] = Boolean.valueOf(testTimeForChatting == null ? false : testTimeForChatting.isShown());
        objArr[1] = Boolean.valueOf(newChattingTabUI.f185441f == null);
        objArr[2] = Integer.valueOf(newChattingTabUI.f185438c.getVisibility());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LauncherUI.NewChattingTabUI", "ashutest::startChatting, ishow:%b, cfv is null:%s, visibility:%s", objArr);
        newChattingTabUI.f185438c.setVisibility(0);
        newChattingTabUI.f185438c.setTranslationX((newChattingTabUI.f185436a.getWindow().getDecorView().getWidth() == 0 ? newChattingTabUI.f185436a.getResources().getDisplayMetrics().widthPixels : newChattingTabUI.f185436a.getWindow().getDecorView().getWidth()) - 0.1f);
        com.tencent.mm.sdk.platformtools.x8.i1();
        newChattingTabUI.getClass();
        ((ca4.i0) ((ab0.u) bv4.n0.c(ab0.u.class))).da("ChattingUI", 3);
        if (newChattingTabUI.n()) {
            y45.p2.d(newChattingTabUI.f185436a);
        }
    }

    public String toString() {
        return super.toString() + "|startChattingRunnable";
    }
}
