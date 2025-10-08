package com.tencent.mm.plugin.transvoice.model;

import com.tencent.mm.sdk.platformtools.m2;
import gw0.u;

/* loaded from: classes7.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f165383d;

    /* renamed from: e */
    public final /* synthetic */ int f165384e;

    /* renamed from: f */
    public final /* synthetic */ int f165385f;

    /* renamed from: g */
    public final /* synthetic */ e f165386g;

    public d(e eVar, int i16, int i17, int i18) {
        this.f165386g = eVar;
        this.f165383d = i16;
        this.f165384e = i17;
        this.f165385f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.SceneVoiceInputAddr2", "error localCode = %s, errType = %s, errCode = %s.", Integer.valueOf(this.f165383d), Integer.valueOf(this.f165384e), Integer.valueOf(this.f165385f));
        e eVar = this.f165386g;
        u uVar = eVar.f165389e;
        if (uVar != null) {
            uVar.f(this.f165383d, this.f165384e, this.f165385f, -1L);
        }
        eVar.c(false, true);
    }
}
