package tt2;

import android.os.Message;
import com.tencent.mm.plugin.gallery.view.MultiGestureImageView;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;

/* loaded from: classes13.dex */
public class o extends q3 {

    /* renamed from: a */
    public final WeakReference f366985a;

    /* renamed from: b */
    public long f366986b;

    /* renamed from: c */
    public final /* synthetic */ MultiGestureImageView f366987c;

    public o(MultiGestureImageView multiGestureImageView, WeakReference weakReference) {
        this.f366987c = multiGestureImageView;
        this.f366985a = weakReference;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        MultiGestureImageView multiGestureImageView;
        removeMessages(message.what);
        WeakReference weakReference = this.f366985a;
        if (weakReference == null || (multiGestureImageView = (MultiGestureImageView) weakReference.get()) == null) {
            return;
        }
        int i16 = message.what;
        MultiGestureImageView multiGestureImageView2 = this.f366987c;
        if (i16 == 0) {
            multiGestureImageView2.f130246e = 0;
        } else if (i16 == 1) {
            multiGestureImageView2.getClass();
            multiGestureImageView.f130259u.removeMessages(1);
        } else {
            removeMessages(2);
            int i17 = MultiGestureImageView.f130244z;
        }
    }
}
