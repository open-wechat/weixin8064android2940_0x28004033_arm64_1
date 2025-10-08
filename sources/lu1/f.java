package lu1;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.emoji.ui.v3.banner.EmojiStoreV3BannerLayoutManager;
import com.tencent.mm.plugin.emoji.ui.v3.banner.EmojiStoreV3BannerView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class f extends Handler {

    /* renamed from: a */
    public final WeakReference f300599a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(EmojiStoreV3BannerView view, Looper looper) {
        super(looper);
        o.g(view, "view");
        o.g(looper, "looper");
        this.f300599a = new WeakReference(view);
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        EmojiStoreV3BannerLayoutManager emojiStoreV3BannerLayoutManager;
        int iM;
        o.g(msg, "msg");
        EmojiStoreV3BannerView emojiStoreV3BannerView = (EmojiStoreV3BannerView) this.f300599a.get();
        if (emojiStoreV3BannerView != null && msg.what == 1 && (iM = (emojiStoreV3BannerLayoutManager = emojiStoreV3BannerView.f92974e).m()) >= 0) {
            RecyclerView recyclerView = emojiStoreV3BannerView.f92978i;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iM + 1));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/v3/banner/EmojiStoreV3BannerView$TimerHandler", "handleMessage", "(Landroid/os/Message;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView, "com/tencent/mm/plugin/emoji/ui/v3/banner/EmojiStoreV3BannerView$TimerHandler", "handleMessage", "(Landroid/os/Message;)V", "Undefined", "smoothScrollToPosition", "(I)V");
            sendEmptyMessageDelayed(1, emojiStoreV3BannerLayoutManager.f92967f + emojiStoreV3BannerView.f92973d.f300595d);
        }
    }
}
