package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;
import tw4.e1;

/* loaded from: classes8.dex */
public final class x extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f80748d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f80749e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f80750f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f80751g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(Intent intent, y yVar, c0 c0Var, int i16) {
        super(1);
        this.f80748d = intent;
        this.f80749e = yVar;
        this.f80750f = c0Var;
        this.f80751g = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMActivity activity = (MMActivity) obj;
        kotlin.jvm.internal.o.g(activity, "activity");
        c0 c0Var = this.f80750f;
        int i16 = this.f80751g;
        y yVar = this.f80749e;
        activity.mmSetOnActivityResultCallback(new w(c0Var, i16, yVar, activity));
        e1.P(activity, a3.f181960a.getString(R.string.f46545yv), a3.f181960a.getString(R.string.lbn), true, false, null);
        oq4.l.o(activity, "webview", ".ui.tools.WebViewUI", this.f80748d, je.a.a(yVar), true);
        return f0.f319900a;
    }
}
