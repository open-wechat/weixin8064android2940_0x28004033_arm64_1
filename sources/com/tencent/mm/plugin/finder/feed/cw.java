package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.jp1;

/* loaded from: classes.dex */
public final class cw extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f100652d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ yx f100653e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cw(BaseFinderFeed baseFinderFeed, yx yxVar) {
        super(1);
        this.f100652d = baseFinderFeed;
        this.f100653e = yxVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        List list = (List) obj;
        BaseFinderFeed baseFinderFeed = this.f100652d;
        if (baseFinderFeed.getFeedObject().isLiveFeed()) {
            JSONObject jSONObject = new JSONObject();
            String strSubstring = "";
            if (list != null) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    strSubstring = strSubstring + ((String) it.next()) + ';';
                }
            }
            if (wk5.i0.m(strSubstring, ";", false, 2, null)) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            }
            jSONObject.put("share_username", strSubstring);
            cc5.a aVar = cc5.a.f22923a;
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            aVar.a(String.valueOf(liveInfo != null ? Long.valueOf(liveInfo.getLong(0)) : null), String.valueOf(baseFinderFeed.getFeedObject().getFeedObject().getId()), baseFinderFeed.getFeedObject().getFeedObject().getUsername(), com.tencent.mm.plugin.finder.convert.xe.f99248x0, "1", "0", jSONObject, baseFinderFeed.c0());
        }
        com.tencent.mm.plugin.finder.assist.r7.M(com.tencent.mm.plugin.finder.assist.r7.f97042a, this.f100653e.f105314g, 0L, 2, null);
        return oh5.f0.f319900a;
    }
}
