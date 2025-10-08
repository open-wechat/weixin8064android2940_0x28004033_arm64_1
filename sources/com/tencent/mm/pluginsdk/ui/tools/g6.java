package com.tencent.mm.pluginsdk.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class g6 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ QBFileShareProxyUI f181201d;

    public g6(QBFileShareProxyUI qBFileShareProxyUI) {
        this.f181201d = qBFileShareProxyUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.f181201d.finish();
    }
}
