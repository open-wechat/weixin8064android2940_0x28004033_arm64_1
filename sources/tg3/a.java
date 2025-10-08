package tg3;

import android.os.Message;
import com.tencent.mm.plugin.pwdgroup.ui.widget.MMCallBackScrollView;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes13.dex */
public class a extends q3 {

    /* renamed from: a */
    public final /* synthetic */ MMCallBackScrollView f364348a;

    public a(MMCallBackScrollView mMCallBackScrollView) {
        this.f364348a = mMCallBackScrollView;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        MMCallBackScrollView mMCallBackScrollView = this.f364348a;
        int scrollY = mMCallBackScrollView.getScrollY();
        if (scrollY == mMCallBackScrollView.f145562d) {
            mMCallBackScrollView.a(0);
            return;
        }
        mMCallBackScrollView.f145562d = scrollY;
        q3 q3Var = mMCallBackScrollView.f145565g;
        q3Var.sendMessageDelayed(q3Var.obtainMessage(), 5L);
        mMCallBackScrollView.a(1);
    }
}
