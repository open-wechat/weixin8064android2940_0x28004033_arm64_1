package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.messenger.foundation.PluginMessengerFoundation;

/* loaded from: classes.dex */
public class g7 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ String f175022a;

    /* renamed from: b */
    public final /* synthetic */ gj4.y2 f175023b;

    /* renamed from: c */
    public final /* synthetic */ String f175024c;

    /* renamed from: d */
    public final /* synthetic */ String f175025d;

    /* renamed from: e */
    public final /* synthetic */ String f175026e;

    /* renamed from: f */
    public final /* synthetic */ boolean f175027f;

    /* renamed from: g */
    public final /* synthetic */ y0 f175028g;

    public g7(y0 y0Var, String str, gj4.y2 y2Var, String str2, String str3, String str4, boolean z16) {
        this.f175028g = y0Var;
        this.f175022a = str;
        this.f175023b = y2Var;
        this.f175024c = str2;
        this.f175025d = str3;
        this.f175026e = str4;
        this.f175027f = z16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        y0 y0Var = this.f175028g;
        if (!z16) {
            y0Var.j5(this.f175023b, "send_app_msg:cancel", null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f175022a)) {
            ma5.h.a().i(new f7(this, new a7(this))).s(new d7(this, str));
            return;
        }
        this.f175028g.R5(null, "", this.f175024c, this.f175022a, this.f175025d, this.f175026e, str, null);
        Context context = y0Var.f175432d;
        if (context instanceof Activity) {
            tw4.u7.h(context, js4.m.a(context).getString(R.string.yi));
            ((Activity) y0Var.f175432d).finish();
            y0Var.f175455x = y0Var.f175457y;
        }
        ((PluginMessengerFoundation) bv4.n0.c(PluginMessengerFoundation.class)).da().g(this.f175024c);
    }
}
