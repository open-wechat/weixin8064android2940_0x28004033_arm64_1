package com.tencent.mm.plugin.remittance.mobile.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements d30.l0 {

    /* renamed from: a */
    public final /* synthetic */ ImageView f147328a;

    public a(BankMobileRemitChooseMMHeaderPreference bankMobileRemitChooseMMHeaderPreference, ImageView imageView) {
        this.f147328a = imageView;
    }

    @Override // d30.l0
    public void a(String str, Bitmap bitmap, String str2) {
        m2.j("MicroMsg.mobileRemit.BankMobileRemitChooseMMHeaderPreference", "icon url: %s", str);
        this.f147328a.setImageBitmap(bitmap);
    }
}
