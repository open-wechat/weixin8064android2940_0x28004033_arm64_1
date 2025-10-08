package com.tencent.luggage.sdk.jsapi.component;

import android.view.View;
import e65.u;

/* loaded from: classes8.dex */
public class h implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ b f28874a;

    public h(b bVar) {
        this.f28874a = bVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        b bVar = this.f28874a;
        View contentView = bVar.L.getContentView();
        if (contentView == null) {
            return null;
        }
        int width = bVar.L.getWidth();
        int height = bVar.L.getHeight();
        int webScrollX = bVar.L.getWebScrollX();
        int webScrollY = bVar.L.getWebScrollY();
        if (width == 0 || height == 0) {
            return null;
        }
        contentView.scrollTo(0, 0);
        bVar.L.k0(new g(this, width, height, u.c(), contentView, webScrollX, webScrollY));
        return null;
    }
}
