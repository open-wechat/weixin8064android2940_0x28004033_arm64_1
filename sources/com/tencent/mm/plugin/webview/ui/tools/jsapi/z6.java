package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExtTranslateVoiceEvent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;

/* loaded from: classes7.dex */
public class z6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f175514d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175515e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f175516f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WebViewJSSDKFileItem f175517g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y0 f175518h;

    public z6(y0 y0Var, boolean z16, gj4.y2 y2Var, String str, WebViewJSSDKFileItem webViewJSSDKFileItem) {
        this.f175518h = y0Var;
        this.f175514d = z16;
        this.f175515e = y2Var;
        this.f175516f = str;
        this.f175517g = webViewJSSDKFileItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f175514d) {
            y0 y0Var = this.f175518h;
            Context context = y0Var.f175432d;
            y0Var.f175435g = tw4.e1.P(context, js4.m.a(context).getString(R.string.f46545yv), js4.m.a(y0Var.f175432d).getString(R.string.lba), true, true, new x6(this));
        }
        ExtTranslateVoiceEvent extTranslateVoiceEvent = new ExtTranslateVoiceEvent();
        String str = this.f175516f;
        dl.x8 x8Var = extTranslateVoiceEvent.f51561g;
        x8Var.f214560b = str;
        x8Var.f214559a = this.f175517g.f172709m;
        x8Var.f214561c = 0;
        x8Var.f214564f = 8;
        x8Var.f214563e = new y6(this, extTranslateVoiceEvent);
        extTranslateVoiceEvent.e();
    }
}
