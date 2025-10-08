package com.tencent.mm.ui.conversation.banner;

import android.graphics.drawable.Drawable;

/* loaded from: classes10.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public final vp4.b f194606a;

    /* renamed from: b, reason: collision with root package name */
    public Drawable f194607b;

    public g(vp4.b bVar) {
        this.f194606a = bVar;
    }

    public int a(h hVar) {
        nh5.a.g(null, hVar != null);
        nh5.a.g(null, hVar.f194610b != null);
        Drawable drawable = this.f194607b;
        if (drawable == null) {
            return -1;
        }
        hVar.f194609a.setBackgroundDrawable(drawable);
        hVar.f194610b.setVisibility(this.f194606a.f385377d ? 0 : 8);
        return 0;
    }
}
