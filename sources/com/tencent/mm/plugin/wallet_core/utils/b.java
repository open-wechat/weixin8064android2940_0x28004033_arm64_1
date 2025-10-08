package com.tencent.mm.plugin.wallet_core.utils;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f170814d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f170815e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Bitmap f170816f;

    public b(m mVar, l lVar, ImageView imageView, Bitmap bitmap) {
        this.f170814d = lVar;
        this.f170815e = imageView;
        this.f170816f = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        Bankcard bankcard = this.f170814d.f170880d;
        ImageView imageView = this.f170815e;
        String str = (String) imageView.getTag(R.id.pbo);
        if (x8.K0(str) || ((nt0.w1.J() || !str.equals(bankcard.field_bankcardType)) && !(nt0.w1.J() && str.equals(bankcard.field_bankName)))) {
            String str2 = bankcard.field_bankcardType;
        } else {
            imageView.setImageBitmap(this.f170816f);
        }
    }
}
