package vv3;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class a implements Handler.Callback {

    /* renamed from: d */
    public final Handler f386954d;

    /* renamed from: e */
    public final WeakReference f386955e;

    public a(Context context, CardLayoutManager cardLayoutManager) {
        this.f386954d = new Handler(context.getMainLooper(), this);
        this.f386955e = new WeakReference(cardLayoutManager);
    }

    public void a() {
        SnsMethodCalculate.markStartTimeMs("cancel", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
        Handler handler = this.f386954d;
        if (handler != null) {
            handler.removeMessages(0);
        }
        SnsMethodCalculate.markEndTimeMs("cancel", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
    }

    public final boolean b() {
        CardLayoutManager cardLayoutManager;
        RecyclerView recyclerView;
        SnsMethodCalculate.markStartTimeMs("handleScrollMessage", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
        WeakReference weakReference = this.f386955e;
        if (weakReference == null || (cardLayoutManager = (CardLayoutManager) weakReference.get()) == null) {
            SnsMethodCalculate.markEndTimeMs("handleScrollMessage", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("notifyAutoScrollNextItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
        SnsMethodCalculate.markStartTimeMs("getScrollStateChangedListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        c cVar = cardLayoutManager.f154008u;
        SnsMethodCalculate.markEndTimeMs("getScrollStateChangedListener", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        if (cVar != null) {
            cVar.c((cardLayoutManager.p() + 1) % cardLayoutManager.getItemCount());
        }
        SnsMethodCalculate.markEndTimeMs("notifyAutoScrollNextItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
        SnsMethodCalculate.markStartTimeMs("smoothScrollToNextItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        if (cardLayoutManager.f154009v && (recyclerView = cardLayoutManager.f154007t) != null && recyclerView.isAttachedToWindow()) {
            int i16 = cardLayoutManager.f154000m + 1;
            cardLayoutManager.f154011x = 1;
            RecyclerView recyclerView2 = cardLayoutManager.f154007t;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(recyclerView2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ad/widget/recyclerview/CardLayoutManager", "smoothScrollToNextItem", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
            recyclerView2.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(recyclerView2, "com/tencent/mm/plugin/sns/ad/widget/recyclerview/CardLayoutManager", "smoothScrollToNextItem", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("smoothScrollToNextItem", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager");
        SnsMethodCalculate.markEndTimeMs("handleScrollMessage", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
        return true;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        SnsMethodCalculate.markStartTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
        if (message == null) {
            SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
            return false;
        }
        if (message.what == 0) {
            try {
                boolean zB = b();
                SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
                return zB;
            } catch (Throwable unused) {
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleMessage", "com.tencent.mm.plugin.sns.ad.widget.recyclerview.CardLayoutManager$CardRecyclerViewScrollHelper");
        return false;
    }
}
