package com.tencent.mm.plugin.product.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class x0 implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f144568d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f144569e;

    /* renamed from: f, reason: collision with root package name */
    public nf3.u f144570f;

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        nf3.u uVar = this.f144570f;
        if (uVar == null || x8.K0(uVar.f310957b) || !str.equals(this.f144570f.f310957b)) {
            return;
        }
        this.f144568d.post(new w0(this, bitmap));
    }
}
