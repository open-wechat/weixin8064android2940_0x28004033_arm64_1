package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Arrays;
import wq4.al2;

/* loaded from: classes.dex */
public final class e00 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ wq4.ua0 f126171d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f126172e;

    /* renamed from: f */
    public final /* synthetic */ al2 f126173f;

    /* renamed from: g */
    public final /* synthetic */ String f126174g;

    /* renamed from: h */
    public final /* synthetic */ String f126175h;

    /* renamed from: i */
    public final /* synthetic */ h00 f126176i;

    /* renamed from: m */
    public final /* synthetic */ c75.s0 f126177m;

    public e00(wq4.ua0 ua0Var, BaseFinderFeed baseFinderFeed, al2 al2Var, String str, String str2, h00 h00Var, c75.s0 s0Var) {
        this.f126171d = ua0Var;
        this.f126172e = baseFinderFeed;
        this.f126173f = al2Var;
        this.f126174g = str;
        this.f126175h = str2;
        this.f126176i = h00Var;
        this.f126177m = s0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String sessionBuffer;
        FinderItem feedObject;
        FinderObject feedObject2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC$checkShowClickSelfReadTips$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
        oh5.l[] lVarArr = new oh5.l[4];
        wq4.ua0 ua0Var = this.f126171d;
        lVarArr[0] = new oh5.l("main_status_interactive_icon_type", Integer.valueOf(ua0Var != null ? ua0Var.getInteger(2) : 0));
        BaseFinderFeed baseFinderFeed = this.f126172e;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (feedObject2 = feedObject.getFeedObject()) == null || (sessionBuffer = feedObject2.getSessionBuffer()) == null) {
            sessionBuffer = "";
        }
        lVarArr[1] = new oh5.l("session_buffer", sessionBuffer);
        lVarArr[2] = new oh5.l("feedid", ah0.v.t(baseFinderFeed != null ? baseFinderFeed.getItemId() : 0L));
        lVarArr[3] = new oh5.l("commentscene", Integer.valueOf(this.f126173f.getInteger(5)));
        ((kq1.a) vVar).gc("profile_feed_vv", "view_clk", ph5.c1.j(lVarArr), 1, false);
        Intent intent = new Intent();
        StringBuilder sb6 = new StringBuilder();
        String str = this.f126174g;
        String strSubstring = str.substring(0, wk5.n0.I(str, "=", 0, false, 6, null) + 1);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        sb6.append(strSubstring);
        sb6.append(this.f126175h);
        String str2 = String.format(sb6.toString() + "&from_page=2", Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str2, "format(...)");
        com.tencent.mm.sdk.platformtools.m2.j(this.f126176i.f126506d, "rawUrl=".concat(str2), null);
        intent.putExtra("rawUrl", str2);
        oq4.l.j(this.f126177m.f20431e, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderSelfReadClickGuideUIC$checkShowClickSelfReadTips$1$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
