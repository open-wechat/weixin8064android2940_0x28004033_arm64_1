package cg3;

import android.app.Activity;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.base.preference.h0;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class y implements mw0.j {

    /* renamed from: a */
    public final WeakReference f23706a;

    public y(Activity activity) {
        this.f23706a = new WeakReference(activity);
    }

    @Override // mw0.j
    public void a(String str, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        NewBizInfoSettingUI newBizInfoSettingUI;
        WeakReference weakReference = this.f23706a;
        if (weakReference.get() == null || (newBizInfoSettingUI = (NewBizInfoSettingUI) weakReference.get()) == null || newBizInfoSettingUI.isFinishing() || newBizInfoSettingUI.isDestroyed()) {
            return;
        }
        boolean z16 = subscribeMsgRequestResult.f67671q;
        m2.j("MicroMsg.NewBizInfoSettingUI", "initSubscribeMsgEntry getSubscribeMsgList onSuccess size: %d, showEntry: %b", Integer.valueOf(subscribeMsgRequestResult.f67665h.size()), Boolean.valueOf(subscribeMsgRequestResult.f67670p));
        ((h0) newBizInfoSettingUI.f145120e).m("contact_info_subscribe_msg", !z16);
        newBizInfoSettingUI.f145130r = subscribeMsgRequestResult;
    }

    @Override // mw0.j
    public void j(int i16, int i17, String str) {
        NewBizInfoSettingUI newBizInfoSettingUI;
        WeakReference weakReference = this.f23706a;
        if (weakReference.get() == null || (newBizInfoSettingUI = (NewBizInfoSettingUI) weakReference.get()) == null || newBizInfoSettingUI.isFinishing() || newBizInfoSettingUI.isDestroyed()) {
            return;
        }
        m2.e("MicroMsg.NewBizInfoSettingUI", "initSubscribeMsgEntry getSubscribeMsgList onError errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        ((h0) newBizInfoSettingUI.f145120e).m("contact_info_subscribe_msg", true);
    }
}
