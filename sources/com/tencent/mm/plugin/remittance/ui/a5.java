package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;
import com.tencent.mm.plugin.remittance.ui.RemittanceDetailUI;

/* loaded from: classes10.dex */
public class a5 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceDetailUI.AnonymousClass4 f148312d;

    public a5(RemittanceDetailUI.AnonymousClass4 anonymousClass4) {
        this.f148312d = anonymousClass4;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        RemittanceDetailUI.this.finish();
    }
}
