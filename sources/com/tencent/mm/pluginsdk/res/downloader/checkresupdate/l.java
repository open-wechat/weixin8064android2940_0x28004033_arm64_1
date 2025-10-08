package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.app.l2;
import rd5.t0;

/* loaded from: classes7.dex */
public class l implements l2 {
    public l(n nVar) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        ((t0) t0.f344539d).h(new k(this), "checkResUpdate");
    }
}
