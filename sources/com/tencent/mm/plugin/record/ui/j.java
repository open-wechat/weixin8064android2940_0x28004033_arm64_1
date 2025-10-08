package com.tencent.mm.plugin.record.ui;

import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r3 f146198d;

    /* renamed from: e */
    public final /* synthetic */ k f146199e;

    public j(k kVar, r3 r3Var) {
        this.f146199e = kVar;
        this.f146198d = r3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146198d.dismiss();
        k kVar = this.f146199e;
        long j16 = kVar.f146206d.f146220d.f146226d.f146040w;
        kVar.f146206d.f146220d.f146226d.finish();
    }
}
