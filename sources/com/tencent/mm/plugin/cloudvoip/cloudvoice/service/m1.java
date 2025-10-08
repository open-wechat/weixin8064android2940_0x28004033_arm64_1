package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.media.AudioManager;
import com.tencent.live.TXLivePluginDef;

/* loaded from: classes13.dex */
public class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f90505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f90506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ o2 f90507f;

    public m1(o2 o2Var, b bVar, boolean z16) {
        this.f90507f = o2Var;
        this.f90505d = bVar;
        this.f90506e = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        o2 o2Var = this.f90507f;
        n2 n2Var = o2Var.f90570n;
        n2 n2Var2 = n2.InRoom;
        b bVar = this.f90505d;
        if (n2Var != n2Var2) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "hy: not in room!", null);
            if (bVar != null) {
                bVar.a(-10086, TXLivePluginDef.ErrorCode.CODE_PARAMNOTFOUND, "not in room", "");
                return;
            }
        }
        p pVar = o2Var.f90565g.f90530a;
        pVar.getClass();
        StringBuilder sb6 = new StringBuilder("MyshiftSpeaker beSpeakerphoneOn: ");
        boolean z16 = this.f90506e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", sb6.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", "MyshiftSpeaker ignoreBluetooth: false", null);
        StringBuilder sb7 = new StringBuilder("MyshiftSpeaker isAvailable: ");
        mo1.a aVar = pVar.f90599c;
        sb7.append(aVar.f306053l != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", sb7.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", "MyshiftSpeaker isSpeakerSetFailed: " + aVar.f306052k, null);
        StringBuilder sb8 = new StringBuilder("MyshiftSpeaker isBluetoothScoAvailable: ");
        AudioManager audioManager = aVar.c();
        kotlin.jvm.internal.o.g(audioManager, "audioManager");
        sb8.append(audioManager.isBluetoothScoAvailableOffCall());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", sb8.toString(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", "MyshiftSpeaker isBluetoothScoOn: " + aVar.j(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", "MyshiftSpeaker isHeadsetPlugged: " + aVar.k(), null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceAudioPlayer", "MyshiftSpeaker isSpeakerphoneOn: " + aVar.m(), null);
        boolean zB = (z16 && (aVar.j() || aVar.k())) ? false : aVar.B(z16, false);
        if (bVar != null) {
            if (zB) {
                bVar.a(0, 0, "ok", "");
            } else {
                bVar.a(-10086, -15, "set handsFree failed", "");
            }
        }
    }
}
