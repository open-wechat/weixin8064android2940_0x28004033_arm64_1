package com.tencent.mm.plugin.appbrand.jsapi.coverview;

import android.graphics.BitmapFactory;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import nt0.i2;

/* loaded from: classes8.dex */
public class f extends m5 implements w71.i {
    private static final int CTRL_INDEX = 677;
    public static final String NAME = "onImageViewLoad";

    /* renamed from: i, reason: collision with root package name */
    public final i2 f75962i;

    /* renamed from: m, reason: collision with root package name */
    public final com.tencent.mm.plugin.appbrand.jsapi.t f75963m;

    public f(int i16, i2 i2Var, com.tencent.mm.plugin.appbrand.jsapi.t tVar) {
        s("viewId", Integer.valueOf(i16));
        this.f75962i = i2Var;
        this.f75963m = tVar;
    }

    public void u(BitmapFactory.Options options) {
        if (options != null) {
            s("errMsg", "ok");
            s("size", new e(this, options));
        } else {
            s("errMsg", "fail");
        }
        com.tencent.mm.plugin.appbrand.jsapi.t tVar = this.f75963m;
        i2 i2Var = this.f75962i;
        if (i2Var == null || !"webview".equals(i2Var.f("sendTo", null))) {
            tVar.j(this, null);
        } else {
            tVar.w(this);
        }
    }
}
