package hz4;

import android.os.Bundle;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f265910d;

    /* renamed from: e */
    public final /* synthetic */ int f265911e;

    /* renamed from: f */
    public final /* synthetic */ MMChattingListView f265912f;

    /* renamed from: g */
    public final /* synthetic */ List f265913g;

    /* renamed from: h */
    public final /* synthetic */ m f265914h;

    public l(m mVar, Bundle bundle, int i16, MMChattingListView mMChattingListView, List list) {
        this.f265914h = mVar;
        this.f265910d = bundle;
        this.f265911e = i16;
        this.f265912f = mMChattingListView;
        this.f265913g = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        m mVar = this.f265914h;
        hx4.w wVar = (hx4.w) mVar.f265891b.f315255c.a(hx4.w.class);
        int i16 = this.f265911e;
        Bundle bundle = this.f265910d;
        if (bundle == null || bundle.getInt("SCENE", 0) != 1) {
            if (bundle == null || bundle.getInt("SCENE", 0) != 2) {
                return;
            }
            ((com.tencent.mm.ui.chatting.adapter.k) wVar).R0(i16);
            nx4.c cVar = mVar.f265891b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/source/presenter/ChattingNormalDataPresenter$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            cVar.K(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(cVar, "com/tencent/mm/ui/chatting/source/presenter/ChattingNormalDataPresenter$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            return;
        }
        int headerViewsCount = i16 + this.f265912f.getListView().getHeaderViewsCount();
        boolean z16 = bundle.getBoolean("IS_HIGHLIGHT_ITEM", false);
        boolean z17 = bundle.getBoolean("IS_IDLE_VISBLE", false);
        int i17 = bundle.getInt("SELECTION_TOP_OFFSET", 0);
        boolean z18 = bundle.getBoolean("IS_SMOOTH_SCROLL", false);
        int i18 = bundle.getInt("locate_start", -1);
        int i19 = bundle.getInt("locate_end", -1);
        mVar.f265891b.f315267o = headerViewsCount;
        List list = this.f265913g;
        if (list.size() > headerViewsCount && headerViewsCount != -1) {
            ((i8) list.get(headerViewsCount)).getClass();
        }
        mVar.g(headerViewsCount, z17, i17, z18);
        wn4.d dVar = (i18 == -1 || i19 == -1) ? null : new wn4.d(i18, i19);
        if (!z16 || headerViewsCount < 0) {
            return;
        }
        this.f265914h.f(this.f265912f, headerViewsCount, -1L, z17, i17, z18, dVar);
    }
}
