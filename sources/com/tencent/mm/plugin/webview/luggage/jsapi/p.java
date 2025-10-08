package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.plugin.webview.ui.tools.widget.v6;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f172390d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f172391e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172392f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q f172393g;

    public p(q qVar, LinkedList linkedList, String str, String str2) {
        this.f172393g = qVar;
        this.f172390d = linkedList;
        this.f172391e = str;
        this.f172392f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        q qVar = this.f172393g;
        v6 v6Var = new v6(((com.tencent.mm.plugin.webview.luggage.e0) qVar.f172406a.f443391a).f443406d);
        o oVar = new o(this);
        zc.b bVar = qVar.f172406a;
        LinkedList linkedList = this.f172390d;
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "scopeInfoList is empty!", null);
            bVar.c("fail", null);
        } else {
            if (v6Var.a(linkedList, this.f172391e, this.f172392f, null, oVar)) {
                return;
            }
            bVar.c("fail", null);
        }
    }
}
