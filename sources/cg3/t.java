package cg3;

import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;
import com.tencent.mm.msgsubscription.SubscribeMsgTmpItem;
import com.tencent.mm.plugin.profile.ui.newbizinfo.NewBizInfoSettingUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class t implements mw0.j {

    /* renamed from: a */
    public final /* synthetic */ NewBizInfoSettingUI f23700a;

    public t(NewBizInfoSettingUI newBizInfoSettingUI) {
        this.f23700a = newBizInfoSettingUI;
    }

    @Override // mw0.j
    public void a(String str, SubscribeMsgRequestResult subscribeMsgRequestResult) {
        m2.j("MicroMsg.NewBizInfoSettingUI", "updateSubscribeMsgList success", null);
        NewBizInfoSettingUI newBizInfoSettingUI = this.f23700a;
        SubscribeMsgRequestResult subscribeMsgRequestResult2 = newBizInfoSettingUI.f145130r;
        if (subscribeMsgRequestResult2 == null) {
            return;
        }
        int i16 = 0;
        while (true) {
            ArrayList arrayList = subscribeMsgRequestResult2.f67665h;
            if (i16 >= arrayList.size()) {
                newBizInfoSettingUI.f145130r.f67669o = subscribeMsgRequestResult.f67669o;
                return;
            }
            SubscribeMsgTmpItem subscribeMsgTmpItem = (SubscribeMsgTmpItem) arrayList.get(i16);
            if (subscribeMsgTmpItem != null) {
                for (int i17 = 0; i17 < subscribeMsgRequestResult.f67665h.size(); i17++) {
                    SubscribeMsgTmpItem subscribeMsgTmpItem2 = (SubscribeMsgTmpItem) subscribeMsgRequestResult.f67665h.get(i17);
                    if (subscribeMsgTmpItem2 != null && subscribeMsgTmpItem.f67683f.equals(subscribeMsgTmpItem2.f67683f)) {
                        subscribeMsgTmpItem.f67687m = subscribeMsgTmpItem2.f67687m;
                    }
                }
            }
            i16++;
        }
    }

    @Override // mw0.j
    public void j(int i16, int i17, String str) {
        m2.e("MicroMsg.NewBizInfoSettingUI", "updateSubscribeMsgList onError errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
    }
}
