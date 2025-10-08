package com.tencent.mm.pluginsdk.ui.tools;

import android.widget.Toast;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class e6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ QBFileShareProxyUI f181149d;

    public e6(QBFileShareProxyUI qBFileShareProxyUI) {
        this.f181149d = qBFileShareProxyUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        QBFileShareProxyUI qBFileShareProxyUI = this.f181149d;
        Toast.makeText(qBFileShareProxyUI, qBFileShareProxyUI.getString(R.string.lch), 0).show();
    }
}
