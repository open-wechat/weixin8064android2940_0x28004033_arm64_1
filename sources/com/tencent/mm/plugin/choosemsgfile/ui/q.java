package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.v9;

/* loaded from: classes13.dex */
public class q implements v9 {

    /* renamed from: d */
    public final /* synthetic */ ln.j f90250d;

    public q(ln.j jVar) {
        this.f90250d = jVar;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        m2.j("MicroMsg.ChooseMsgFileUI", "requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        go1.d.b(i16, i17, intent, this.f90250d);
    }
}
