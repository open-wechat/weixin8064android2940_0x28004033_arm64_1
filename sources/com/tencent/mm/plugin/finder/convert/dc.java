package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import java.util.ArrayList;
import java.util.Map;
import wq4.zd2;

/* loaded from: classes.dex */
public final class dc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f97613d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f97614e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97615f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97616g;

    public dc(View view, Map map, BaseFinderFeed baseFinderFeed, c75.s0 s0Var) {
        this.f97613d = view;
        this.f97614e = map;
        this.f97615f = baseFinderFeed;
        this.f97616g = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Html5Info html5_info;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshRead$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).hc("view_clk", this.f97613d, this.f97614e, 25496);
        FinderJumpInfo finderJumpInfo = (FinderJumpInfo) k12.b.f285577e.u1().d().getCustom(27);
        String url = (finderJumpInfo == null || (html5_info = finderJumpInfo.getHtml5_info()) == null) ? null : html5_info.getUrl();
        zd2 object_extend = this.f97615f.getFeedObject().getFeedObject().getObject_extend();
        String string = object_extend != null ? object_extend.getString(25) : null;
        if (url != null && string != null) {
            Intent intent = new Intent();
            String strSubstring = url.substring(0, wk5.n0.I(url, "=", 0, false, 6, null) + 1);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            String strD = j42.q0.d(strSubstring.concat(string), 2, false, "");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "rawUrl=".concat(strD), null);
            intent.putExtra("rawUrl", strD);
            oq4.l.j(this.f97616g.f20431e, "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshRead$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
