package com.tencent.mm.plugin.wallet_core.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f170768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f170769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z0 f170770f;

    public y0(z0 z0Var, String str, Bitmap bitmap) {
        this.f170770f = z0Var;
        this.f170768d = str;
        this.f170769e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletBankcardBottomSheetHelper", "dancy test get picture finish, notifyKey:%s, finalIconUrl:%s", this.f170768d, this.f170770f.f170782d);
        if (this.f170770f.f170784f.f170133f.containsKey(this.f170768d)) {
            int iIntValue = ((Integer) this.f170770f.f170784f.f170133f.get(this.f170768d)).intValue();
            if (this.f170770f.f170783e.getItem(iIntValue) != null) {
                this.f170770f.f170783e.getItem(iIntValue).setIcon(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.N(this.f170769e, com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelOffset(R.dimen.ae9), com.tencent.mm.sdk.platformtools.a3.f181964e.getDimensionPixelOffset(R.dimen.ae9), true, false)));
                this.f170770f.f170784f.f170134g.j();
            }
        }
    }
}
