package jy1;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes14.dex */
public final class m {

    /* renamed from: a */
    public px1.k f284645a;

    /* renamed from: b */
    public final Map f284646b;

    /* renamed from: c */
    public f f284647c;

    /* renamed from: d */
    public final List f284648d;

    /* renamed from: e */
    public final Map f284649e;

    /* renamed from: f */
    public final Map f284650f;

    /* renamed from: g */
    public final ie0.d f284651g = new k(this);

    /* renamed from: h */
    public final ie0.b f284652h = new l(this);

    public m() {
        HashMap map = new HashMap();
        this.f284650f = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onScrollStateChanged", "(Landroid/widget/AbsListView;I)V"));
        arrayList.add(Pair.create("onScroll", "(Landroid/widget/AbsListView;III)V"));
        new HashMap();
        map.put("android/widget/AbsListView$OnScrollListener", arrayList);
        this.f284646b = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Pair.create("resetStoryHeader", "()V"));
        map.put("com/tencent/mm/plugin/sns/ui/SnsUIAction", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        this.f284648d = arrayList3;
        arrayList3.add(Pair.create("smoothScrollToPosition", "(I)V"));
        arrayList3.add(Pair.create("smoothScrollToPositionFromTop", "(II)V"));
        arrayList3.add(Pair.create("scrollToPositionWithOffset", "(II)V"));
        arrayList3.add(Pair.create("scrollToPosition", "(I)V"));
        arrayList3.add(Pair.create("smoothScrollToPosition", "(I)V"));
        HashMap map2 = new HashMap();
        this.f284649e = map2;
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Pair.create("scrollToTop", "(Landroid/widget/ListView;)V"));
        map2.put("com/tencent/mm/sdk/platformtools/BackwardSupportUtil$SmoothScrollFactory", arrayList4);
    }
}
