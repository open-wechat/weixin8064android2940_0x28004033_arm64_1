package com.tencent.mm.plugin.fav.ui;

import android.os.Bundle;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class o5 implements ds2.x {

    /* renamed from: a */
    public final /* synthetic */ w02.g f95631a;

    /* renamed from: b */
    public final /* synthetic */ FavSelectUI f95632b;

    public o5(FavSelectUI favSelectUI, w02.g gVar) {
        this.f95632b = favSelectUI;
        this.f95631a = gVar;
    }

    @Override // ds2.x
    public void a(boolean z16, String str, Bundle bundle) {
        FavSelectUI favSelectUI = this.f95632b;
        favSelectUI.hideVKB();
        if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(favSelectUI.getContext(), "", favSelectUI.getString(R.string.cax), true, false, null);
            q5.i(favSelectUI.getContext(), favSelectUI.P, str, bundle.getBoolean("is_group_to_do", false), this.f95631a.f388165a, new n5(this, r3VarP));
        }
    }
}
