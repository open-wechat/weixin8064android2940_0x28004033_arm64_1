package com.tencent.mm.plugin.voip.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class i implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f166917d;

    public i(j jVar) {
        this.f166917d = jVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f166917d.f166922g.finish();
    }
}
