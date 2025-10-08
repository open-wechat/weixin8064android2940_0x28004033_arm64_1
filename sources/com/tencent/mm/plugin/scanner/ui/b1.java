package com.tencent.mm.plugin.scanner.ui;

import android.os.Bundle;

/* loaded from: classes10.dex */
public class b1 implements com.tencent.mm.plugin.scanner.view.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ScanCardUI f150176a;

    public b1(ScanCardUI scanCardUI) {
        this.f150176a = scanCardUI;
    }

    @Override // com.tencent.mm.plugin.scanner.view.q
    public void a(long j16, Bundle bundle) {
        gn3.b bVar = this.f150176a.f149989i;
        if (bVar != null) {
            bVar.b(j16, bundle);
        }
    }
}
