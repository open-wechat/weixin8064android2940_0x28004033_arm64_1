package tw4;

import android.os.Bundle;
import android.os.Message;
import com.tencent.mm.ui.base.MMPullDownView;
import com.tencent.mm.ui.chatting.view.MMChattingListView;

/* loaded from: classes7.dex */
public class g5 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final /* synthetic */ MMPullDownView f367635a;

    public g5(MMPullDownView mMPullDownView) {
        this.f367635a = mMPullDownView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        m5 m5Var;
        MMPullDownView mMPullDownView = this.f367635a;
        int i16 = mMPullDownView.B;
        boolean z16 = false;
        if (i16 == 0) {
            o5 o5Var = mMPullDownView.f185930f;
            if (o5Var != null) {
                mMPullDownView.f185939r = o5Var.a();
            }
            if (mMPullDownView.f185939r && mMPullDownView.f185947z.getVisibility() == 0) {
                mMPullDownView.scrollTo(0, mMPullDownView.f185933i);
            }
        } else if (i16 == 1) {
            l5 l5Var = mMPullDownView.f185932h;
            if (l5Var != null) {
                mMPullDownView.f185939r = l5Var.A6();
            }
            if (mMPullDownView.f185939r && mMPullDownView.A.getVisibility() == 0) {
                mMPullDownView.scrollTo(0, mMPullDownView.f185933i);
            }
        } else if (i16 == 2 && (m5Var = mMPullDownView.f185931g) != null) {
            MMChattingListView mMChattingListView = (MMChattingListView) m5Var;
            if (mMChattingListView.V.isLoading()) {
                z16 = true;
            } else {
                mMChattingListView.f190302s1 = mMChattingListView.getCurCount();
                mMChattingListView.l();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMChattingListView", "[onPreTopLoadData] mPreCount:" + mMChattingListView.f190302s1 + " isForceTopLoadDataForPosition:" + mMChattingListView.f190300q1, null);
                if (mMChattingListView.V != null) {
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("IS_PRELOAD", true);
                    mMChattingListView.V.a(hy4.m.ACTION_TOP, false, bundle);
                }
                mMChattingListView.f190301r1 = null;
                mMChattingListView.f190300q1 = false;
            }
            mMPullDownView.f185939r = z16;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMPullDownView", "updateDelayHandler handleMessage loadDataType[%d] loadDataEnd[%b]", Integer.valueOf(mMPullDownView.B), Boolean.valueOf(mMPullDownView.f185939r));
    }
}
