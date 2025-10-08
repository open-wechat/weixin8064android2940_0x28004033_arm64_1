package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.l2;

/* loaded from: classes10.dex */
public final class z implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiLbsListUI f96200d;

    public z(FinderPoiLbsListUI finderPoiLbsListUI) {
        this.f96200d = finderPoiLbsListUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        l2.c(this.f96200d);
    }
}
