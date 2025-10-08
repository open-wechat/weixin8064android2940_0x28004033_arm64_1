package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

/* loaded from: classes8.dex */
public class w1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f90688d;

    public w1(o2 o2Var) {
        this.f90688d = o2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceService", "wechat VoIP call is coming and broken. exit room if in room", null);
        this.f90688d.k(vw.g.ReasonInCommingCall);
    }
}
