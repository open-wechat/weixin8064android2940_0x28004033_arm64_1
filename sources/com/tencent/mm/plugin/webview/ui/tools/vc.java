package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class vc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ed f176784d;

    public vc(ed edVar) {
        this.f176784d = edVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewUIStyleHelper", "click trans help button", null);
        ed edVar = this.f176784d;
        if (edVar.f174070e.X7()) {
            edVar.f174072g.e(vi4.b0.f382820e);
            HashMap map = new HashMap();
            map.put("translate_to_language", com.tencent.mm.sdk.platformtools.k2.c(edVar.f174070e));
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("translate_btn_in_webview", "view_clk", map, 30223);
        } else {
            edVar.f174070e.p8(new uc(this));
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/WebViewUIStyleHelper$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
