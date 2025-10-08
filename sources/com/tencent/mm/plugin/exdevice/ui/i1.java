package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class i1 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ j1 f93955d;

    public i1(j1 j1Var) {
        this.f93955d = j1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f93955d.f93980d.f93996a.S6(s1.TIMEOUT);
    }
}
