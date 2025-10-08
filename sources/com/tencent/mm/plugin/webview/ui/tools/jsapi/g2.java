package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.LinkedList;
import wq4.ds3;

/* loaded from: classes8.dex */
public class g2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ds3 f175014d;

    /* renamed from: e */
    public final /* synthetic */ h2 f175015e;

    public g2(h2 h2Var, ds3 ds3Var) {
        this.f175015e = h2Var;
        this.f175014d = ds3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ds3 ds3Var = this.f175014d;
        LinkedList linkedList = ds3Var.f397598e;
        String str = ds3Var.f397599f;
        String str2 = ds3Var.f397600g;
        h2 h2Var = this.f175015e;
        com.tencent.mm.plugin.webview.ui.tools.widget.v6 v6Var = new com.tencent.mm.plugin.webview.ui.tools.widget.v6(h2Var.f175045d.f175432d);
        f2 f2Var = new f2(this);
        b8 b8Var = h2Var.f175043b;
        if (linkedList != null && linkedList.size() > 0) {
            if (v6Var.a(linkedList, str, str2, null, f2Var)) {
                return;
            }
            ((y1) b8Var).a();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "scopeInfoList is empty!", null);
            h2Var.f175045d.j5(h2Var.f175042a, "authorize:fail", null);
            ((y1) b8Var).a();
        }
    }
}
