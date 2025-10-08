package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;
import oh5.f0;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176801d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f176802e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f176803f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(gj4.j jVar, y2 y2Var, String str) {
        super(1);
        this.f176801d = jVar;
        this.f176802e = y2Var;
        this.f176803f = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderFeedInfoForVideoPlugin finderFeedInfo = (FinderFeedInfoForVideoPlugin) obj;
        kotlin.jvm.internal.o.g(finderFeedInfo, "finderFeedInfo");
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", "getFinderFeedInfo callback result: %s", finderFeedInfo);
        boolean z16 = finderFeedInfo.f176787d.length() == 0;
        gj4.j jVar = this.f176801d;
        y2 y2Var = this.f176802e;
        if (z16) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        } else {
            gj4.g gVar = jVar.f247399d;
            String str = y2Var.f247558c;
            String str2 = y2Var.f247564i + ":ok";
            HashMap map = new HashMap();
            map.put("localFeedId", this.f176803f);
            map.put("isLike", Boolean.valueOf(finderFeedInfo.f176788e));
            map.put("likeCount", Integer.valueOf(finderFeedInfo.f176790g));
            map.put("isFav", Boolean.valueOf(finderFeedInfo.f176789f));
            map.put("favCount", Integer.valueOf(finderFeedInfo.f176791h));
            gVar.c(str, str2, map);
        }
        return f0.f319900a;
    }
}
