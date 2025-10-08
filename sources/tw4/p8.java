package tw4;

import android.os.Message;
import com.tencent.mm.ui.base.MMViewPager;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public class p8 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a */
    public final WeakReference f367756a;

    /* renamed from: b */
    public long f367757b;

    public p8(WeakReference weakReference) {
        this.f367756a = weakReference;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        MMViewPager mMViewPager;
        removeMessages(message.what);
        WeakReference weakReference = this.f367756a;
        if (weakReference == null || (mMViewPager = (MMViewPager) weakReference.get()) == null || message.what != 1) {
            return;
        }
        z7 z7Var = mMViewPager.E;
        if (z7Var == null || z7Var.f367889a) {
            mMViewPager.f186018m.removeMessages(1);
        } else {
            z7Var.a();
            sendEmptyMessageDelayed(message.what, this.f367757b);
        }
    }
}
