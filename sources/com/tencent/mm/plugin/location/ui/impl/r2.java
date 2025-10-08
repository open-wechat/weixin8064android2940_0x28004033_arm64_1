package com.tencent.mm.plugin.location.ui.impl;

import android.content.DialogInterface;
import com.tencent.mm.autogen.events.DeleteFavoriteEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x3;

/* loaded from: classes9.dex */
public class r2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ p2 f136221d;

    public r2(p2 p2Var) {
        this.f136221d = p2Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        p2 p2Var = this.f136221d;
        long longExtra = p2Var.n().getLongExtra("kFavInfoLocalId", -1L);
        DeleteFavoriteEvent deleteFavoriteEvent = new DeleteFavoriteEvent();
        x3 x3Var = deleteFavoriteEvent.f51431g;
        x3Var.f214546a = longExtra;
        x3Var.f214548c = 9;
        deleteFavoriteEvent.e();
        if (x8.m1(Boolean.valueOf(deleteFavoriteEvent.f51432h.f214624a), false)) {
            p2Var.f136058d.finish();
        }
    }
}
