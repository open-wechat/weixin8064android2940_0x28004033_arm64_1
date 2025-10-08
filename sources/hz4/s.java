package hz4;

import android.os.Bundle;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f265948d;

    /* renamed from: e */
    public final /* synthetic */ int f265949e;

    /* renamed from: f */
    public final /* synthetic */ MMChattingListView f265950f;

    /* renamed from: g */
    public final /* synthetic */ r f265951g;

    public s(r rVar, Bundle bundle, int i16, MMChattingListView mMChattingListView) {
        this.f265951g = rVar;
        this.f265948d = bundle;
        this.f265949e = i16;
        this.f265950f = mMChattingListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        r rVar = this.f265951g;
        hx4.w wVar = (hx4.w) rVar.f265891b.f315255c.a(hx4.w.class);
        int i16 = this.f265949e;
        Bundle bundle = this.f265948d;
        if (bundle != null && bundle.getInt("SCENE", 0) == 1) {
            boolean z16 = bundle.getBoolean("IS_IDLE_VISBLE", false);
            int i17 = bundle.getInt("SELECTION_TOP_OFFSET", 0);
            boolean z17 = bundle.getBoolean("IS_SMOOTH_SCROLL", false);
            rVar.f265891b.f315267o = i16;
            rVar.g(i16, z16, i17, z17);
            if (i16 < 0 || !rVar.f265891b.f315264l.getBooleanExtra("need_hight_item", false).booleanValue()) {
                return;
            }
            this.f265951g.e(this.f265950f, this.f265949e, rVar.f265891b.f315264l.getLongExtra("msg_local_id", -1L), false, i17, false);
            return;
        }
        if (bundle == null || bundle.getInt("SCENE", 0) != 2) {
            rVar.f265891b.f315267o = i16;
            rVar.g(i16, false, 0, false);
            return;
        }
        ((com.tencent.mm.ui.chatting.adapter.k) wVar).R0(i16);
        nx4.c cVar = rVar.f265891b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/source/presenter/ChattingSingleNotifyMsgPresenter$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        cVar.K(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/source/presenter/ChattingSingleNotifyMsgPresenter$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
