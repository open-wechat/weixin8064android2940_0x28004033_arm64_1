package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes.dex */
public final class yc0 implements oj0.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f109122a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f109123b;

    public yc0(String str, View view) {
        this.f109122a = str;
        this.f109123b = view;
    }

    @Override // oj0.e
    public void a(sj0.a aVar, mj0.n nVar, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        if (!kotlin.jvm.internal.o.b(((oe2.q3) aVar.f356742a).getUrl(), this.f109122a) || bitmap == null) {
            return;
        }
        ah0.v.V(new xc0(this.f109123b, com.tencent.mm.sdk.platformtools.x.o0(bitmap, false, is4.a.b(r2.getContext(), 22))));
    }
}
