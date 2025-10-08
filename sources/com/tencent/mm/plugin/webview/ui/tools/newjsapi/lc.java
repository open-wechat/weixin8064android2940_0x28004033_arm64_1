package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class lc extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final lc f176212d = new lc();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        ic icVar = new ic(env, msg);
        jc jcVar = new jc(env);
        gc gcVar = new gc(env);
        Objects.toString(((HashMap) msg.f247333a).get("hidden"));
        mc.a(env);
        boolean zY = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) msg.f247333a).get("hidden"), false);
        boolean zY2 = com.tencent.mm.sdk.platformtools.x8.y((String) ((HashMap) msg.f247333a).get("supportEmoticon"), false);
        wj.g gVar = (wj.g) bv4.n0.c(wj.g.class);
        if (zY) {
            if (!(mc.a(env) != null)) {
                e(env, msg);
                return false;
            }
            wj.e eVarA = mc.a(env);
            if (eVarA == null) {
                e(env, msg);
                return false;
            }
            pq.g gVar2 = (pq.g) eVarA;
            di5.a aVar = gVar2.f329751f;
            if (aVar != null) {
                aVar.invoke();
            }
            ah0.v.V(new pq.c(gVar2));
            ah0.v.V(new pq.a(gVar2, new kc(env, msg)));
            return true;
        }
        if (!(mc.a(env) != null)) {
            Context context = env.f247396a;
            Map params = msg.f247333a;
            kotlin.jvm.internal.o.f(params, "params");
            ((xt.g2) gVar).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            ChatFooterPanel chatFooterPanelAa = ((gz.b0) com.tencent.mm.pluginsdk.ui.chat.t5.a()).aa(context);
            SmileyPanel smileyPanel = (SmileyPanel) chatFooterPanelAa;
            int i16 = ChatFooterPanel.f179466e;
            smileyPanel.setEntranceScene(112);
            smileyPanel.setSearchSource(6500);
            smileyPanel.setShowSmiley(true);
            smileyPanel.setShowSend(true);
            smileyPanel.p(zY2, zY2);
            smileyPanel.o(false, false);
            smileyPanel.setShowStore(zY2);
            smileyPanel.setShowSend(true);
            smileyPanel.setShowClose(false);
            smileyPanel.setShowSearch(zY2);
            smileyPanel.setShowGame(false);
            smileyPanel.i();
            chatFooterPanelAa.k();
            chatFooterPanelAa.j();
            Context context2 = env.f247396a;
            MMWebView mMWebView = env.f247400e;
            kotlin.jvm.internal.o.g(context2, "context");
            pq.g gVar3 = new pq.g(context2, mMWebView, chatFooterPanelAa, gcVar, jcVar);
            gVar3.f329751f = new xt.e2(icVar);
            ah0.v.V(new pq.f(gVar3, new xt.f2(icVar, gVar3), context2));
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 238;
    }

    @Override // gj4.q2
    public String c() {
        return d51.i.NAME;
    }

    public final boolean e(gj4.j jVar, gj4.y2 y2Var) {
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
        return false;
    }
}
