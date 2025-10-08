package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.util.ArrayList;

/* loaded from: classes13.dex */
public class i2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j2 f140807d;

    public i2(j2 j2Var, ArrayList arrayList) {
        this.f140807d = j2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i4 i4Var = this.f140807d.f140862a;
        if (i4Var.f140832n != 1) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Multitalk.ILinkService", "hy: onSpeakerListChanged but not in room!", null);
        } else {
            i4Var.getClass();
        }
    }
}
