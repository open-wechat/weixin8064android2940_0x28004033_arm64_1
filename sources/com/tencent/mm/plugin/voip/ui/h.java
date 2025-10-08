package com.tencent.mm.plugin.voip.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class h implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f166911d;

    public h(j jVar) {
        this.f166911d = jVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f166911d.f166922g.finish();
    }
}
