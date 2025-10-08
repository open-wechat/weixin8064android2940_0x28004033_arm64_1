package dp2;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import di5.l;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes.dex */
public final class c extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f215278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(WxRecyclerView wxRecyclerView) {
        super(1);
        this.f215278d = wxRecyclerView;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        WxRecyclerView wxRecyclerView = this.f215278d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iIntValue));
        Collections.reverse(arrayList);
        ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/vote/uic/FinderLiveAnchorEditVoteUIC$initView$1$2", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/vote/uic/FinderLiveAnchorEditVoteUIC$initView$1$2", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        return f0.f319900a;
    }
}
