package com.tencent.mm.plugin.finder.convert;

import android.content.DialogInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;

/* loaded from: classes2.dex */
public final class u5 implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BottomSheetBehavior f98980d;

    public u5(BottomSheetBehavior bottomSheetBehavior) {
        this.f98980d = bottomSheetBehavior;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        BottomSheetBehavior bottomSheetBehavior = this.f98980d;
        if (bottomSheetBehavior == null) {
            return;
        }
        bottomSheetBehavior.B(3);
    }
}
