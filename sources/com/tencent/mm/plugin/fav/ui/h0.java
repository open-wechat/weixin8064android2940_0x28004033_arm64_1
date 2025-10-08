package com.tencent.mm.plugin.fav.ui;

import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FavBaseUI f95474d;

    public h0(FavBaseUI favBaseUI) {
        this.f95474d = favBaseUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fav/ui/FavBaseUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavoriteBaseUI", "favoriteLV ouTouch happen", null);
        FavBaseUI favBaseUI = this.f95474d;
        favBaseUI.hideVKB();
        favBaseUI.B.c();
        ie0.a.i(false, this, "com/tencent/mm/plugin/fav/ui/FavBaseUI$5", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
