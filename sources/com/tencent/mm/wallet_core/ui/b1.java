package com.tencent.mm.wallet_core.ui;

import android.app.Activity;
import android.view.View;

/* loaded from: classes3.dex */
public class b1 implements z {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Activity f200760a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f200761b;

    public b1(Activity activity, String str) {
        this.f200760a = activity;
        this.f200761b = str;
    }

    @Override // com.tencent.mm.wallet_core.ui.z
    public void onClick(View view) {
        r1.Y(this.f200760a, this.f200761b, true);
    }
}
