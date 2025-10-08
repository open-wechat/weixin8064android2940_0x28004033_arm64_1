package com.tencent.mm.plugin.traceroute.ui;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes11.dex */
public class r extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NetworkDiagnoseUI f165359a;

    public r(NetworkDiagnoseUI networkDiagnoseUI) {
        this.f165359a = networkDiagnoseUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        NetworkDiagnoseUI networkDiagnoseUI = this.f165359a;
        if (i16 == 1) {
            networkDiagnoseUI.f165340m.d();
            ba4.m mVar = networkDiagnoseUI.f165337g;
            if (mVar != null) {
                mVar.d();
            }
            if (networkDiagnoseUI.f165336f < 95) {
                networkDiagnoseUI.f165338h.setProgress(95);
            }
            ba4.m mVar2 = networkDiagnoseUI.f165337g;
            synchronized (mVar2) {
                ba4.h hVar = mVar2.f13945b;
                if (hVar != null) {
                    hVar.a();
                }
            }
            return;
        }
        if (i16 == 2) {
            if (networkDiagnoseUI.f165336f < 95) {
                networkDiagnoseUI.f165338h.setProgress(95);
            }
            ba4.m mVar3 = networkDiagnoseUI.f165337g;
            synchronized (mVar3) {
                ba4.h hVar2 = mVar3.f13945b;
                if (hVar2 != null) {
                    hVar2.a();
                }
            }
            return;
        }
        if (i16 == 3) {
            networkDiagnoseUI.f165338h.setProgress(100);
            NetworkDiagnoseUI.K6(networkDiagnoseUI, false);
        } else {
            if (i16 != 4) {
                return;
            }
            networkDiagnoseUI.f165338h.setProgress(100);
            NetworkDiagnoseUI.K6(networkDiagnoseUI, true);
        }
    }
}
