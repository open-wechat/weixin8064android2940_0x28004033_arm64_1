package com.tencent.mm.plugin.finder.feed.model;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f101855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e4 f101856e;

    public b4(LinkedList linkedList, e4 e4Var) {
        this.f101855d = linkedList;
        this.f101856e = e4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = this.f101855d;
        if (linkedList2 != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : linkedList2) {
                if (obj instanceof BaseFinderFeed) {
                    arrayList2.add(obj);
                }
            }
            ArrayList<BaseFinderFeed> arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                BaseFinderFeed baseFinderFeed = (BaseFinderFeed) obj2;
                boolean z16 = j1.f102216a.d(baseFinderFeed.getFeedObject().getUserName()) != null;
                if (z16) {
                    linkedList.add(baseFinderFeed.getFeedObject().getUserName());
                }
                if (!z16) {
                    arrayList3.add(obj2);
                }
            }
            arrayList = new ArrayList(ph5.d0.q(arrayList3, 10));
            for (BaseFinderFeed baseFinderFeed2 : arrayList3) {
                kotlin.jvm.internal.o.e(baseFinderFeed2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                FinderItem feedObject = baseFinderFeed2.getFeedObject();
                Long lValueOf = Long.valueOf(feedObject.getExpectId());
                String objectNonceId = feedObject.getObjectNonceId();
                String str = "";
                if (objectNonceId == null) {
                    objectNonceId = "";
                }
                String str2 = feedObject.field_username;
                if (str2 != null) {
                    str = str2;
                }
                arrayList.add(new oh5.o(lValueOf, objectNonceId, str));
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            if ((true ^ arrayList.isEmpty() ? arrayList : null) != null) {
                LinkedList linkedList3 = new LinkedList(arrayList);
                e4 e4Var = this.f101856e;
                com.tencent.mm.sdk.platformtools.q3 q3VarT0 = e4Var.t0();
                int i16 = e4Var.f101965t;
                q3VarT0.removeMessages(i16);
                e4Var.t0().sendMessage(e4Var.t0().obtainMessage(i16, linkedList3));
            }
        }
    }
}
