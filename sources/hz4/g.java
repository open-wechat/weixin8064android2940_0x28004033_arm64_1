package hz4;

import android.os.Bundle;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.view.MMChattingListView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f265899d;

    /* renamed from: e */
    public final /* synthetic */ int f265900e;

    /* renamed from: f */
    public final /* synthetic */ List f265901f;

    /* renamed from: g */
    public final /* synthetic */ MMChattingListView f265902g;

    /* renamed from: h */
    public final /* synthetic */ h f265903h;

    public g(h hVar, Bundle bundle, int i16, List list, MMChattingListView mMChattingListView) {
        this.f265903h = hVar;
        this.f265899d = bundle;
        this.f265900e = i16;
        this.f265901f = list;
        this.f265902g = mMChattingListView;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        h hVar = this.f265903h;
        hx4.w wVar = (hx4.w) hVar.f265891b.f315255c.a(hx4.w.class);
        int i17 = this.f265900e;
        Bundle bundle = this.f265899d;
        if (bundle == null || bundle.getInt("SCENE", 0) != 1) {
            if (bundle == null || bundle.getInt("SCENE", 0) != 2) {
                return;
            }
            ((com.tencent.mm.ui.chatting.adapter.k) wVar).R0(i17);
            nx4.c cVar = hVar.f265891b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            Collections.reverse(arrayList);
            ie0.a.d(cVar, arrayList.toArray(), "com/tencent/mm/ui/chatting/source/presenter/ChattingBrandEcsNoticeMsgDataPresenter$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            cVar.K(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(cVar, "com/tencent/mm/ui/chatting/source/presenter/ChattingBrandEcsNoticeMsgDataPresenter$1", "run", "()V", "Undefined", "scrollToPosition", "(I)V");
            return;
        }
        boolean z16 = bundle.getBoolean("IS_HIGHLIGHT_ITEM", false);
        boolean z17 = bundle.getBoolean("IS_IDLE_VISBLE", false);
        int i18 = bundle.getInt("SELECTION_TOP_OFFSET", 0);
        boolean z18 = bundle.getBoolean("IS_SMOOTH_SCROLL", false);
        hVar.f265891b.f315267o = i17;
        List list = this.f265901f;
        if (list.size() > i17 && i17 != -1) {
            ((i8) list.get(i17)).getClass();
        }
        hVar.g(i17, z17, i18, z18);
        if (!z16 || (i16 = this.f265900e) < 0) {
            return;
        }
        this.f265903h.e(this.f265902g, i16, -1L, z17, i18, z18);
    }
}
