package hz4;

import android.os.Bundle;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f265926d;

    /* renamed from: e */
    public final /* synthetic */ int f265927e;

    /* renamed from: f */
    public final /* synthetic */ MMChattingListView f265928f;

    /* renamed from: g */
    public final /* synthetic */ q f265929g;

    public p(q qVar, Bundle bundle, int i16, MMChattingListView mMChattingListView) {
        this.f265929g = qVar;
        this.f265926d = bundle;
        this.f265927e = i16;
        this.f265928f = mMChattingListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f265929g;
        hx4.w wVar = (hx4.w) qVar.f265891b.f315255c.a(hx4.w.class);
        int i16 = this.f265927e;
        Bundle bundle = this.f265926d;
        if (bundle != null && bundle.getInt("SCENE", 0) == 1) {
            boolean z16 = bundle.getBoolean("IS_IDLE_VISBLE", false);
            int i17 = bundle.getInt("SELECTION_TOP_OFFSET", 0);
            boolean z17 = bundle.getBoolean("IS_SMOOTH_SCROLL", false);
            qVar.f265891b.f315267o = i16;
            qVar.g(i16, z16, i17, z17);
            if (i16 < 0 || !qVar.f265891b.f315264l.getBooleanExtra("need_hight_item", false).booleanValue()) {
                return;
            }
            this.f265929g.e(this.f265928f, this.f265927e, qVar.f265891b.f315264l.getLongExtra("msg_local_id", -1L), false, i17, false);
            return;
        }
        if (bundle == null || bundle.getInt("SCENE", 0) != 2) {
            return;
        }
        ((com.tencent.mm.ui.chatting.adapter.k) wVar).R0(i16);
        nx4.c cVar = qVar.f265891b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/source/presenter/ChattingServiceNotifyDataPresenter$2", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
        cVar.K(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(cVar, "com/tencent/mm/ui/chatting/source/presenter/ChattingServiceNotifyDataPresenter$2", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
    }
}
