package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class n4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f96933d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n4(BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f96933d = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseFinderFeed baseFinderFeed = this.f96933d;
        if (it instanceof JSONObject) {
            try {
                int iOptInt = ((JSONObject) it).optInt("warnFlag");
                String strOptString = ((JSONObject) it).optString("warningWording");
                cl2.k kVar = cl2.k.f24702a;
                FinderItem finderItemH = kVar.h(baseFinderFeed.getItemId());
                if (finderItemH != null) {
                    finderItemH.getFeedObject().setWarnFlag(iOptInt);
                    finderItemH.getFeedObject().setWarnWording(strOptString);
                    kVar.n(finderItemH, cl2.j.f24698j);
                    FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                    feedUpdateEvent.f51600g.f213389a = finderItemH.field_id;
                    feedUpdateEvent.e();
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderMenuUtil", "[finishSetWarningWording] warnFlag:" + iOptInt + " warningWording:" + strOptString, null);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("FinderMenuUtil", String.valueOf(e16.getMessage()), null);
            }
        }
        return oh5.f0.f319900a;
    }
}
