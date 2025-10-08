package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import java.util.LinkedList;
import wq4.hs3;

/* loaded from: classes8.dex */
public class c2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hs3 f174903d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174904e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d2 f174905f;

    public c2(d2 d2Var, hs3 hs3Var, String str) {
        this.f174905f = d2Var;
        this.f174903d = hs3Var;
        this.f174904e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        hs3 hs3Var = this.f174903d;
        LinkedList linkedList = hs3Var.f400996f;
        String str = hs3Var.f400997g;
        String str2 = hs3Var.f400998h;
        d2 d2Var = this.f174905f;
        com.tencent.mm.plugin.webview.ui.tools.widget.v6 v6Var = new com.tencent.mm.plugin.webview.ui.tools.widget.v6(d2Var.f174936d.f175432d);
        b2 b2Var = new b2(this);
        b8 b8Var = d2Var.f174934b;
        if (linkedList != null && linkedList.size() > 0) {
            if (v6Var.a(linkedList, str, str2, null, b2Var)) {
                return;
            }
            ((y1) b8Var).a();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "scopeInfoList is empty!", null);
            d2Var.f174936d.j5(d2Var.f174933a, "login:fail", null);
            ((y1) b8Var).a();
        }
    }
}
