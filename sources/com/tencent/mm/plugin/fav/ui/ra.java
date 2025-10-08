package com.tencent.mm.plugin.fav.ui;

import android.app.Dialog;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes13.dex */
public class ra implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Dialog f95736d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f95737e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f95738f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FavoriteIndexUI f95739g;

    public ra(FavoriteIndexUI favoriteIndexUI, Dialog dialog, String str, List list) {
        this.f95739g = favoriteIndexUI;
        this.f95736d = dialog;
        this.f95737e = str;
        this.f95738f = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f95736d.dismiss();
        FavoriteIndexUI favoriteIndexUI = this.f95739g;
        com.tencent.mm.ui.widget.snackbar.j.b(favoriteIndexUI.getString(R.string.c9u), null, favoriteIndexUI, null, null);
        ob.f(favoriteIndexUI, this.f95737e, this.f95738f, true);
    }
}
