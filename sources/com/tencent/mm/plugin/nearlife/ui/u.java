package com.tencent.mm.plugin.nearlife.ui;

import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes10.dex */
public class u implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f143523d;

    public u(v vVar) {
        this.f143523d = vVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f143523d.f143524d.f143451r);
    }
}
