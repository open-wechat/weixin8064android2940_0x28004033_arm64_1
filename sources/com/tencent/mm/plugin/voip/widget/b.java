package com.tencent.mm.plugin.voip.widget;

import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ BaseSmallView f167091d;

    public b(BaseSmallView baseSmallView) {
        this.f167091d = baseSmallView;
    }

    @Override // java.lang.Runnable
    public void run() {
        x3.h(new a(this));
    }
}
