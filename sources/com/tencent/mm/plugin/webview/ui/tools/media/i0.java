package com.tencent.mm.plugin.webview.ui.tools.media;

import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.w6;
import wq4.gd;

/* loaded from: classes7.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gd f175729d;

    public i0(gd gdVar) {
        this.f175729d = gdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r4 r4VarI = r4.I("MpShareVideoImage", 2, null);
        gd gdVar = this.f175729d;
        byte[] bArrJ = r4VarI.j(gdVar.f399816f);
        String strB = au.a.b(gdVar.f399818h);
        if (bArrJ != null) {
            w6.T(strB, bArrJ, 0, bArrJ.length);
        }
        r4VarI.d();
    }
}
