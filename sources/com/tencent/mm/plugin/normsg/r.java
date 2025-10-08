package com.tencent.mm.plugin.normsg;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Bundle f143589d;

    public r(s sVar, Bundle bundle) {
        this.f143589d = bundle;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.NormsgSourceImpl", "run wkat", null);
        yo3.l.INSTANCE.Tc(this.f143589d.getByteArray("WKWAR"));
    }
}
