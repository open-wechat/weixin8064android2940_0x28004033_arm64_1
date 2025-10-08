package com.tencent.mm.ui.chatting.component;

import com.tencent.mm.autogen.events.VoiceMsgDownloadFinishEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.o00;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
class VoiceComponent$3 extends IListener<VoiceMsgDownloadFinishEvent> {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vk f186944d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VoiceComponent$3(vk vkVar, androidx.lifecycle.y yVar) {
        super(yVar);
        this.f186944d = vkVar;
        this.__eventId = -1397503360;
    }

    @Override // com.tencent.mm.sdk.event.IListener
    public boolean callback(IEvent iEvent) {
        Object objValueOf;
        VoiceMsgDownloadFinishEvent voiceMsgDownloadFinishEvent = (VoiceMsgDownloadFinishEvent) iEvent;
        if (voiceMsgDownloadFinishEvent != null && this.f186944d.f188261n.containsKey(Long.valueOf(voiceMsgDownloadFinishEvent.f52277g.f213730a))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "voice msg(%s) download finish, success:%s, isReDownload:%s", Long.valueOf(voiceMsgDownloadFinishEvent.f52277g.f213730a), Boolean.valueOf(voiceMsgDownloadFinishEvent.f52277g.f213731b), Boolean.valueOf(voiceMsgDownloadFinishEvent.f52277g.f213732c));
            this.f186944d.f188261n.put(Long.valueOf(voiceMsgDownloadFinishEvent.f52277g.f213730a), Boolean.FALSE);
            o00 o00Var = voiceMsgDownloadFinishEvent.f52277g;
            boolean z16 = false;
            if (o00Var.f213731b && !o00Var.f213732c) {
                long j16 = o00Var.f213730a;
                vk vkVar = this.f186944d;
                long j17 = vkVar.f188259i;
                if (j16 == j17 && vkVar.f188258h) {
                    WeakReference weakReference = vkVar.f188260m;
                    if (weakReference == null || weakReference.get() == null) {
                        Object[] objArr = new Object[2];
                        objArr[0] = Boolean.valueOf(this.f186944d.f188260m == null);
                        WeakReference weakReference2 = this.f186944d.f188260m;
                        if (weakReference2 == null) {
                            objValueOf = "null";
                        } else {
                            objValueOf = Boolean.valueOf(weakReference2.get() == null);
                        }
                        objArr[1] = objValueOf;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VoiceComponent", "autoPlayDownloadView:%s view:%s", objArr);
                    } else {
                        int iJ = this.f186944d.f186947d.j() - this.f186944d.f186947d.m();
                        int iN = this.f186944d.f186947d.n() - this.f186944d.f186947d.m();
                        hx4.w wVar = (hx4.w) this.f186944d.f186947d.f315255c.a(hx4.w.class);
                        while (true) {
                            if (iJ <= iN) {
                                com.tencent.mm.storage.i8 item = ((com.tencent.mm.ui.chatting.adapter.k) wVar).getItem(iJ);
                                if (item != null && item.getMsgId() == voiceMsgDownloadFinishEvent.f52277g.f213730a) {
                                    z16 = true;
                                    break;
                                }
                                iJ++;
                            } else {
                                break;
                            }
                        }
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.VoiceComponent", "msgId:%s showInScreen:%s", Long.valueOf(voiceMsgDownloadFinishEvent.f52277g.f213730a), Boolean.valueOf(z16));
                    }
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingUI.VoiceComponent", "autoPlayDownloadMsgId:%s canAutoPlayDownloadVoice:%s", Long.valueOf(j17), Boolean.valueOf(this.f186944d.f188258h));
                }
            }
            ((rd5.t0) rd5.t0.f344539d).B(new al(this, z16));
        }
        return true;
    }
}
