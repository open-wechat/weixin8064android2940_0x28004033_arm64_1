package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public class c2 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f95110a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f95111b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ FavoriteVideoPlayUI f95112c;

    public c2(FavoriteVideoPlayUI favoriteVideoPlayUI, String str, Context context) {
        this.f95112c = favoriteVideoPlayUI;
        this.f95110a = str;
        this.f95111b = context;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        m2.j("MicroMsg.FavoriteVideoPlayUI", "save video now video path %s out path %s", this.f95110a, str2);
        co.a.makeText(this.f95112c.getContext(), this.f95111b.getString(R.string.k7b, mt4.c.c(str2)), 1).show();
        mt4.c.f(str2, this.f95112c.getContext());
        ((rd5.t0) rd5.t0.f344539d).g(new b2(this, str2));
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        m2.j("MicroMsg.FavoriteVideoPlayUI", "save video now video path %s out path %s", this.f95110a, str2);
        Context context = this.f95111b;
        co.a.makeText(context, context.getString(R.string.k7a), 1).show();
    }
}
