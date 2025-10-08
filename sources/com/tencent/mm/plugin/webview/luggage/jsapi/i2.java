package com.tencent.mm.plugin.webview.luggage.jsapi;

import com.tencent.mm.plugin.webview.ui.tools.widget.v6;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class i2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f172307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LinkedList f172308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f172309f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f172310g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j2 f172311h;

    public i2(j2 j2Var, String str, LinkedList linkedList, String str2, String str3) {
        this.f172311h = j2Var;
        this.f172307d = str;
        this.f172308e = linkedList;
        this.f172309f = str2;
        this.f172310g = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        j2 j2Var = this.f172311h;
        v6 v6Var = new v6(((com.tencent.mm.plugin.webview.luggage.e0) j2Var.f172322a.f443391a).f443406d);
        h2 h2Var = new h2(this);
        zc.b bVar = j2Var.f172322a;
        LinkedList linkedList = this.f172308e;
        if (linkedList == null || linkedList.size() <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "scopeInfoList is empty!", null);
            bVar.c("fail", null);
        } else {
            if (v6Var.a(linkedList, this.f172309f, this.f172310g, null, h2Var)) {
                return;
            }
            bVar.c("fail", null);
        }
    }
}
