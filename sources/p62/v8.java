package p62;

import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class v8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x8 f325178d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v8(x8 x8Var) {
        super(1);
        this.f325178d = x8Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        ib ibVar = this.f325178d.f325226h;
        kotlin.jvm.internal.o.e(ibVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.component.FinderLiveVisitorMusicSingSongViewCallback");
        WxRecyclerView wxRecyclerView = ((e9) ibVar).f324733s;
        if (wxRecyclerView != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(iIntValue));
            Collections.reverse(arrayList);
            ie0.a.d(wxRecyclerView, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongPresenter$onAttach$1$2", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
            wxRecyclerView.b1(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(wxRecyclerView, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorMusicSingSongPresenter$onAttach$1$2", "invoke", "(I)V", "Undefined", "smoothScrollToPosition", "(I)V");
        }
        return oh5.f0.f319900a;
    }
}
