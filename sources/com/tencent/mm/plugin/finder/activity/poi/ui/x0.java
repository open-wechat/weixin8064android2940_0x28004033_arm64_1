package com.tencent.mm.plugin.finder.activity.poi.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.l2;

/* loaded from: classes10.dex */
public final class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPoiNormalLbsListUI f96197d;

    public x0(FinderPoiNormalLbsListUI finderPoiNormalLbsListUI) {
        this.f96197d = finderPoiNormalLbsListUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        l2.c(this.f96197d);
    }
}
