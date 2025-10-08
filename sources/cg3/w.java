package cg3;

import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;

/* loaded from: classes7.dex */
public class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewBizInfoSettingUI f23705d;

    public w(NewBizInfoSettingUI newBizInfoSettingUI) {
        this.f23705d = newBizInfoSettingUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        NewBizInfoSettingUI newBizInfoSettingUI = this.f23705d;
        if (newBizInfoSettingUI.isFinishing()) {
            return;
        }
        qi1.c.c(newBizInfoSettingUI, newBizInfoSettingUI.f145121f.h1(), true);
        qi1.c.l(newBizInfoSettingUI);
    }
}
