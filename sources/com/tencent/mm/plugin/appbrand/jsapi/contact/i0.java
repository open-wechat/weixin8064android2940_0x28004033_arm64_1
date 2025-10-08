package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.ze3;

/* loaded from: classes8.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ze3 f75841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f75842e;

    public i0(j0 j0Var, ze3 ze3Var) {
        this.f75842e = j0Var;
        this.f75841d = ze3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        j0 j0Var = this.f75842e;
        n0 n0Var = j0Var.f75845c;
        n0Var.f75861q = this.f75841d.f415958d;
        h7 h7Var = j0Var.f75844b;
        m0 m0Var = j0Var.f75843a;
        n0Var.getClass();
        JsApiChattingTask jsApiChattingTask = new JsApiChattingTask();
        String str = n0Var.f75860p;
        jsApiChattingTask.f75763g = str;
        String str2 = n0Var.f75861q;
        if (!x8.K0(str2)) {
            str = str2;
        } else if (x8.K0(str)) {
            m2.e("MicroMsg.JsApiPrivateEnterContact", "username & subBusinessUsername is null, err", null);
            str = "";
        }
        jsApiChattingTask.f75764h = str;
        jsApiChattingTask.f75762f = n0Var.f75854g;
        jsApiChattingTask.f75766m = new l0(n0Var, jsApiChattingTask, h7Var, m0Var);
        jsApiChattingTask.d();
    }
}
