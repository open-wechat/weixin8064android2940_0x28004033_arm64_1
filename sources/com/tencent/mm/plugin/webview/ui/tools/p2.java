package com.tencent.mm.plugin.webview.ui.tools;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes6.dex */
public class p2 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SDKOAuthUI f176579d;

    public p2(SDKOAuthUI sDKOAuthUI) {
        this.f176579d = sDKOAuthUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        SDKOAuthUI sDKOAuthUI = this.f176579d;
        sDKOAuthUI.f173665g = i16;
        int i17 = sDKOAuthUI.f173669n.getItem(i16).f412615d;
        if (i17 != 0 && i17 != 1) {
            SDKOAuthUI sDKOAuthUI2 = this.f176579d;
            sDKOAuthUI2.f173670o.g(view, i16, j16, sDKOAuthUI2, sDKOAuthUI2.f173662J, sDKOAuthUI2.f173666h, sDKOAuthUI2.f173667i);
        }
        return true;
    }
}
