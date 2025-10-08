package com.tencent.mm.plugin.finder.live.view;

import android.content.Context;
import android.content.Intent;

/* loaded from: classes6.dex */
public final class b7 implements bd1.c {

    /* renamed from: a */
    public final /* synthetic */ FinderLiveGameWelfareTaskProgressItemView f109804a;

    public b7(FinderLiveGameWelfareTaskProgressItemView finderLiveGameWelfareTaskProgressItemView) {
        this.f109804a = finderLiveGameWelfareTaskProgressItemView;
    }

    @Override // bd1.c
    public final void a(String str) {
        Context context = this.f109804a.getContext();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("forceHideShare", true);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
