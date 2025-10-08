package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;
import android.view.View;

/* loaded from: classes10.dex */
public class w3 implements yd3.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f148690a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI f148691b;

    public w3(RemittanceDetailUI remittanceDetailUI, boolean z16) {
        this.f148691b = remittanceDetailUI;
        this.f148690a = z16;
    }

    @Override // yd3.a
    public void onClick(View view) {
        boolean z16 = this.f148690a;
        RemittanceDetailUI remittanceDetailUI = this.f148691b;
        if (!z16) {
            mq4.z.a(remittanceDetailUI, 0);
            return;
        }
        Intent intent = new Intent();
        int i16 = RemittanceDetailUI.f148028j2;
        remittanceDetailUI.k7(intent, false);
    }
}
