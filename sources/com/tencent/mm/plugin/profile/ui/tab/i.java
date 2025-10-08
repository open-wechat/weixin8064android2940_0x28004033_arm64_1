package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.d5;

/* loaded from: classes13.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f145241d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f145242e;

    public i(c cVar, String str) {
        this.f145241d = cVar;
        this.f145242e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String url = this.f145242e;
        kotlin.jvm.internal.o.f(url, "$url");
        kg3.r rVar = (kg3.r) this.f145241d;
        rVar.getClass();
        if (x8.K0(url)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("useJs", true);
        intent.putExtra("vertical_scroll", true);
        intent.putExtra("geta8key_scene", 3);
        intent.putExtra("geta8key_username", rVar.f289329a.f269966f.h1());
        d5 d5Var = rVar.f289330b;
        intent.putExtra("webpageTitle", d5Var.f397101d);
        String str = d5Var.f397109n;
        intent.putExtra("thumbUrl", str == null || wk5.n0.K(str) ? d5Var.f397108m : d5Var.f397109n);
        intent.putExtra("prePublishId", "brand_profile");
        intent.putExtra("KPublisherId", "brand_profile");
        intent.putExtra("preChatTYPE", intent.getIntExtra("preChatTYPE", 0));
        intent.putExtra("key_enable_fts_quick", true);
        oq4.l.j(rVar.f289331c, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
