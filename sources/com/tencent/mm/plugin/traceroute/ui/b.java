package com.tencent.mm.plugin.traceroute.ui;

import com.tencent.mm.plugin.traceroute.ui.NetworkDiagnoseAllInOneUI;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f165344d;

    /* renamed from: e */
    public final /* synthetic */ NetworkDiagnoseAllInOneUI.AnonymousClass1 f165345e;

    public b(NetworkDiagnoseAllInOneUI.AnonymousClass1 anonymousClass1, int i16) {
        this.f165345e = anonymousClass1;
        this.f165344d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        NetworkDiagnoseAllInOneUI networkDiagnoseAllInOneUI = NetworkDiagnoseAllInOneUI.this;
        networkDiagnoseAllInOneUI.f165309e = this.f165344d;
        networkDiagnoseAllInOneUI.K6();
    }
}
