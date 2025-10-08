package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.st2;

/* loaded from: classes6.dex */
public final class r extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f176806d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f176807e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(String str, di5.l lVar) {
        super(1);
        this.f176806d = str;
        this.f176807e = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper result = (WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper) obj;
        kotlin.jvm.internal.o.g(result, "result");
        StringBuilder sb6 = new StringBuilder("getFinderPlayInfo callback localFeedId: ");
        sb6.append(this.f176806d);
        sb6.append(", finderVideoInfo.mediaId: ");
        st2 st2Var = result.f176794d;
        sb6.append(st2Var != null ? st2Var.getString(1) : null);
        m2.j("MicroMsg.WebViewVideoFinderActionHandler", sb6.toString(), null);
        st2 st2Var2 = result.f176794d;
        di5.l lVar = this.f176807e;
        if (st2Var2 == null) {
            lVar.invoke(null);
        } else {
            lVar.invoke(st2Var2);
        }
        return f0.f319900a;
    }
}
