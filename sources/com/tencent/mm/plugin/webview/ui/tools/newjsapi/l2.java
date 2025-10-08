package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.graphics.Rect;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class l2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f176192d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176193e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176194f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l2(Activity activity, gj4.j jVar, gj4.y2 y2Var) {
        super(0);
        this.f176192d = activity;
        this.f176193e = jVar;
        this.f176194f = y2Var;
    }

    @Override // di5.a
    public Object invoke() {
        Rect rectM = oj.m(this.f176192d);
        gj4.j jVar = this.f176193e;
        MMWebView mMWebView = jVar.f247400e;
        kotlin.jvm.internal.o.d(mMWebView);
        float mMDensity = mMWebView.getMMDensity();
        gj4.g gVar = jVar.f247399d;
        gj4.y2 y2Var = this.f176194f;
        if (rectM == null || mMDensity <= 0.0f) {
            StringBuilder sb6 = new StringBuilder("getSafeAreaInsets fail, rect is null");
            sb6.append(rectM == null);
            sb6.append(", density=");
            sb6.append(mMDensity);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandleDeviceInfo", sb6.toString(), null);
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":fail invalid params", null);
        } else {
            HashMap map = new HashMap();
            map.put("left", Float.valueOf(rectM.left / mMDensity));
            map.put("top", Float.valueOf(rectM.top / mMDensity));
            map.put("right", Float.valueOf(rectM.right / mMDensity));
            map.put("bottom", Float.valueOf(rectM.bottom / mMDensity));
            gVar.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
            StringBuilder sb7 = new StringBuilder("getSafeAreaInsets, rect=");
            sb7.append(rectM.toShortString());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandleDeviceInfo", sb7.toString(), null);
        }
        return oh5.f0.f319900a;
    }
}
