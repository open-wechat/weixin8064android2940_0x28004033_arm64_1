package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ m f140248d;

    public l(m mVar) {
        this.f140248d = mVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(this.f140248d.f140254a, R.string.gw9, 1).show();
    }
}
