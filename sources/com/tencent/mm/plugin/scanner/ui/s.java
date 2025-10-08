package com.tencent.mm.plugin.scanner.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class s implements tw4.d1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ t f150282a;

    public s(t tVar) {
        this.f150282a = tVar;
    }

    @Override // tw4.d1
    public void a(int i16, int i17) {
        if (i17 != 0) {
            return;
        }
        t tVar = this.f150282a;
        if (x8.K0(tVar.f150306d.f149957i)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", tVar.f150306d.f149957i);
        oq4.l.j(tVar.f150306d.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
