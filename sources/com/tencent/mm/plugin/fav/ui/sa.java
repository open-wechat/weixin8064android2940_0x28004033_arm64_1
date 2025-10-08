package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class sa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f95762d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95763e;

    public sa(FavoriteIndexUI favoriteIndexUI, ArrayList arrayList) {
        this.f95763e = favoriteIndexUI;
        this.f95762d = arrayList;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        this.f95763e.f94729f = true;
        w3.b(this.f95762d);
    }
}
