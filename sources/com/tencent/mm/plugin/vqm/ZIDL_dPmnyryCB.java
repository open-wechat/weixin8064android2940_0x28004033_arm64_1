package com.tencent.mm.plugin.vqm;

import android.content.Intent;
import android.content.IntentFilter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.zidl2.ZidlBaseBridge;
import z75.j0;

/* loaded from: classes14.dex */
class ZIDL_dPmnyryCB extends ZidlBaseBridge {

    /* renamed from: a, reason: collision with root package name */
    public final g f167285a;

    public ZIDL_dPmnyryCB(Object obj) {
        this.f167285a = (g) obj;
    }

    public long ZIDL_A() {
        ((j0) this.f167285a).getClass();
        return a.f167286b.c();
    }

    public void ZIDL_B() {
        j0 j0Var = (j0) this.f167285a;
        j0Var.getClass();
        m2.j("vqm", "didPoll ...", null);
        xg.b bVarA = xg.b.a();
        i iVar = i.VQMProfileInfoAppStateActive;
        if (j0Var.f442611a) {
            iVar = i.VQMProfileInfoAppStateBackground;
        }
        q qVar = q.VQMProfileInfoMatrixBatteryStateUnplugged;
        if (bVarA.g()) {
            qVar = q.VQMProfileInfoMatrixBatteryStateCharging;
        }
        int i16 = bVarA.d() == 4 ? 1 : 0;
        Intent intentRegisterReceiver = a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            int intExtra = intentRegisterReceiver.getIntExtra("temperature", 0) / 10;
            int intExtra2 = (intentRegisterReceiver.getIntExtra(oa.b.LEVEL, -1) * 100) / intentRegisterReceiver.getIntExtra("scale", -1);
            m2.j("vqm", "get batteryinfo when begin ... (battery_temp=" + intExtra + ";battery_percent=" + intExtra2 + ')', null);
            a aVar = a.f167286b;
            b0 b0Var = b0.Matrix;
            p pVar = new p();
            pVar.A = (long) intExtra;
            boolean[] zArr = pVar.f167411J;
            zArr[21] = true;
            pVar.F = qVar;
            zArr[26] = true;
            pVar.f167419n = intExtra2;
            zArr[8] = true;
            pVar.H = i16;
            zArr[28] = true;
            aVar.e(b0Var, pVar.toByteArrayOrNull());
            b0 b0Var2 = b0.App;
            h hVar = new h();
            hVar.f167324e = iVar;
            hVar.f167329m[2] = true;
            aVar.e(b0Var2, hVar.toByteArrayOrNull());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0109  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ZIDL_C() {
        /*
            Method dump skipped, instructions count: 298
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vqm.ZIDL_dPmnyryCB.ZIDL_C():void");
    }

    public void ZIDL_D() {
        ((j0) this.f167285a).getClass();
        m2.j("vqm", "willEnd ...", null);
    }

    public void ZIDL_E(int i16, byte[] bArr, byte[] bArr2) {
        this.f167285a.getClass();
    }

    public void ZIDL_F(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7, byte[] bArr8) {
        this.f167285a.getClass();
    }
}
