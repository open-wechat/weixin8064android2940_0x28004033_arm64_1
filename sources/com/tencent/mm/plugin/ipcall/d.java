package com.tencent.mm.plugin.ipcall;

import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d implements l5 {

    /* renamed from: a */
    public final /* synthetic */ j f133968a;

    public d(j jVar) {
        this.f133968a = jVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        if (i16 == 2) {
            m2.j("MicroMsg.IPCallManager", "system phone call state offhook, stop call", null);
            this.f133968a.l(0, 0);
        }
    }
}
