package com.tencent.mm.plugin.finder.feed;

import android.text.TextUtils;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;

/* loaded from: classes2.dex */
public final class hv extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ yx f101086d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv(yx yxVar) {
        super(2);
        this.f101086d = yxVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        String str;
        String description;
        String invokeSource = (String) obj;
        BaseFinderFeed feed = (BaseFinderFeed) obj2;
        kotlin.jvm.internal.o.g(invokeSource, "invokeSource");
        kotlin.jvm.internal.o.g(feed, "feed");
        String str2 = this.f101086d.T;
        StringBuilder sb6 = new StringBuilder("onGetFirstFeed ");
        sb6.append(invokeSource);
        sb6.append(' ');
        FinderObject feedObject = feed.getFeedObject().getFeedObject();
        if (feedObject != null) {
            FinderObjectDesc objectDesc = feedObject.getObjectDesc();
            String strSubstring = "";
            if (objectDesc == null || (description = objectDesc.getDescription()) == null) {
                description = "";
            }
            String strT = ah0.v.t(feedObject.getId());
            if (!TextUtils.isEmpty(description)) {
                strSubstring = description.substring(0, Math.min(4, description.length()));
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
            str = strT + '.' + strSubstring;
        } else {
            str = "INVALID-FEED";
        }
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j(str2, sb6.toString(), null);
        int i16 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Qd().I;
        return oh5.f0.f319900a;
    }
}
