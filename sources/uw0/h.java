package uw0;

import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.msgsubscription.ui.BizSubscribeMsgManagerUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes13.dex */
public final class h implements y45.u1 {

    /* renamed from: a */
    public final /* synthetic */ BizSubscribeMsgManagerUI f376319a;

    public h(BizSubscribeMsgManagerUI bizSubscribeMsgManagerUI) {
        this.f376319a = bizSubscribeMsgManagerUI;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        Object[] objArr = new Object[1];
        BizSubscribeMsgManagerUI bizSubscribeMsgManagerUI = this.f376319a;
        MMSwitchBtn mMSwitchBtn = bizSubscribeMsgManagerUI.f67733h;
        objArr[0] = mMSwitchBtn != null ? Boolean.valueOf(mMSwitchBtn.f197967x) : null;
        m2.j("MicroMsg.BizSubscribeMsgManagerUI", "SubscribeMsg onSwitchChanged %s", objArr);
        qw0.a aVar = bizSubscribeMsgManagerUI.f67734i;
        if (aVar != null) {
            MMSwitchBtn mMSwitchBtn2 = bizSubscribeMsgManagerUI.f67733h;
            aVar.b(mMSwitchBtn2 != null ? mMSwitchBtn2.f197967x : false);
        }
        MMSwitchBtn mMSwitchBtn3 = bizSubscribeMsgManagerUI.f67733h;
        if (mMSwitchBtn3 != null && mMSwitchBtn3.f197967x) {
            bizSubscribeMsgManagerUI.L6(true);
            LinearLayout linearLayout = bizSubscribeMsgManagerUI.f67736n;
            if (linearLayout == null) {
                kotlin.jvm.internal.o.o("ll");
                throw null;
            }
            linearLayout.setContentDescription(bizSubscribeMsgManagerUI.getResources().getString(R.string.aki) + ',' + bizSubscribeMsgManagerUI.getResources().getString(R.string.akg));
            return;
        }
        bizSubscribeMsgManagerUI.L6(false);
        LinearLayout linearLayout2 = bizSubscribeMsgManagerUI.f67736n;
        if (linearLayout2 == null) {
            kotlin.jvm.internal.o.o("ll");
            throw null;
        }
        linearLayout2.setContentDescription(bizSubscribeMsgManagerUI.getResources().getString(R.string.aki) + ',' + bizSubscribeMsgManagerUI.getResources().getString(R.string.akd));
    }
}
