package com.tencent.mm.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class pd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qd f196351d;

    public pd(qd qdVar) {
        this.f196351d = qdVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f196351d.f196392d.getResources().getString(R.string.c1s), 1).show();
    }
}
