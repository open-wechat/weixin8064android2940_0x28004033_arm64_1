package com.tencent.mm.plugin.ipcall;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ipcall.model.r;
import com.tencent.mm.plugin.voip.widget.BaseSmallView;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class g implements com.tencent.mm.plugin.voip.ui.e {

    /* renamed from: a */
    public final /* synthetic */ j f133970a;

    public g(j jVar) {
        this.f133970a = jVar;
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public boolean a() {
        return r.Ia().d();
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void b() {
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void c(Intent intent, BaseSmallView baseSmallView) {
        if (!r.Ia().c()) {
            baseSmallView.k(a3.f181960a.getString(R.string.h3d));
            return;
        }
        int iH1 = (int) x8.H1(this.f133970a.f133986s);
        if (iH1 <= 0) {
            iH1 = 0;
        }
        baseSmallView.l(String.format("%02d:%02d", Integer.valueOf(iH1 / 60), Integer.valueOf(iH1 % 60)));
    }

    @Override // com.tencent.mm.plugin.voip.ui.e
    public void d() {
    }
}
