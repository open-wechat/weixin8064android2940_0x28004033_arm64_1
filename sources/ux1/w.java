package ux1;

import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes14.dex */
public final class w {

    /* renamed from: a */
    public final e0 f376794a;

    /* renamed from: b */
    public final HashMap f376795b;

    /* renamed from: c */
    public final v f376796c;

    public w(e0 mRLCallback) {
        kotlin.jvm.internal.o.g(mRLCallback, "mRLCallback");
        this.f376794a = mRLCallback;
        HashMap map = new HashMap();
        this.f376795b = map;
        ArrayList arrayList = new ArrayList();
        arrayList.add(Pair.create("onFetchDone", "(Lcom/tencent/mm/plugin/finder/feed/model/internal/IResponse;)V"));
        map.put("com/tencent/mm/plugin/finder/feed/model/internal/BaseFeedLoader", arrayList);
        this.f376796c = new v(this);
    }
}
