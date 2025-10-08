package com.tencent.mm.plugin.wallet_core.utils;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes10.dex */
public class l implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public Bankcard f170880d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f170881e;

    /* renamed from: i, reason: collision with root package name */
    public String f170885i;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f170882f = null;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f170883g = null;

    /* renamed from: h, reason: collision with root package name */
    public WeakReference f170884h = null;

    /* renamed from: m, reason: collision with root package name */
    public boolean f170886m = false;

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        Bankcard bankcard;
        if (TextUtils.isEmpty(this.f170885i)) {
            m2.e("MicroMsg.BankcardLogoHelper", "mBankcardLogoUrl is empty", null);
            return;
        }
        WeakReference weakReference = this.f170881e;
        if (weakReference != null) {
            ImageView imageView = (ImageView) weakReference.get();
            if (imageView != null) {
                imageView.getTag();
            }
            if (imageView == null || str == null || !str.equals(this.f170885i)) {
                return;
            }
            if (!this.f170886m) {
                imageView.post(new k(this, imageView, bitmap));
                imageView.setTag(R.id.pbo, null);
            } else {
                if (imageView.getTag(R.id.pbo) == null || (bankcard = this.f170880d) == null || bankcard.field_bankcardType == null) {
                    return;
                }
                String str2 = (String) imageView.getTag(R.id.pbo);
                if (x8.K0(str2) || !str2.equals(this.f170880d.field_bankcardType)) {
                    return;
                }
                imageView.post(new j(this, imageView, bitmap));
                imageView.setTag(R.id.pbo, null);
            }
        }
    }
}
