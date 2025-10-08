package com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.jsapi;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.MMActivity;
import oh5.f0;
import tw4.e1;

/* loaded from: classes6.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f80740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f80741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f80742f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f80743g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(v vVar, com.tencent.mm.plugin.appbrand.y yVar, int i16, String str) {
        super(1);
        this.f80740d = vVar;
        this.f80741e = yVar;
        this.f80742f = i16;
        this.f80743g = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MMActivity activity = (MMActivity) obj;
        kotlin.jvm.internal.o.g(activity, "activity");
        com.tencent.mm.plugin.appbrand.y yVar = this.f80741e;
        int i16 = this.f80742f;
        v vVar = this.f80740d;
        activity.mmSetOnActivityResultCallback(new t(yVar, i16, vVar, activity));
        e1.P(activity, a3.f181960a.getString(R.string.f46545yv), a3.f181960a.getString(R.string.lbn), true, false, null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f80743g);
        oq4.l.o(activity, "webview", ".ui.tools.WebViewUI", intent, je.a.a(vVar), true);
        return f0.f319900a;
    }
}
