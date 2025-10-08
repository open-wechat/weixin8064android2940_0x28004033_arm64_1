package com.tencent.mm.plugin.traceroute.ui;

import nt0.n8;
import nt0.z9;

/* loaded from: classes11.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NetworkDiagnoseUI f165362d;

    public u(NetworkDiagnoseUI networkDiagnoseUI) {
        this.f165362d = networkDiagnoseUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = NetworkDiagnoseUI.f165334o;
        NetworkDiagnoseUI networkDiagnoseUI = this.f165362d;
        networkDiagnoseUI.getClass();
        n8.e().g(new z9(new z(networkDiagnoseUI), null));
    }
}
