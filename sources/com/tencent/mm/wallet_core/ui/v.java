package com.tencent.mm.wallet_core.ui;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes7.dex */
public class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f200882d;

    public v(w wVar) {
        this.f200882d = wVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f200882d.f200897j.announceForAccessibility(a3.j(R.string.l1y));
    }
}
