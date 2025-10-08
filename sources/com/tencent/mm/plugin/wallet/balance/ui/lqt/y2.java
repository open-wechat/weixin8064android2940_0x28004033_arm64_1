package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f168430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f168431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ z2 f168432f;

    public y2(z2 z2Var, String str, Bitmap bitmap) {
        this.f168432f = z2Var;
        this.f168430d = str;
        this.f168431e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        z2 z2Var = this.f168432f;
        String str = z2Var.f168447d;
        String str2 = this.f168430d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtPlanAddUI", "dancy test get picture finish, notifyKey:%s, finalIconUrl:%s", str2, str);
        if (z2Var.f168449f.f168086e.f167976x0.containsKey(str2)) {
            int iIntValue = ((Integer) z2Var.f168449f.f168086e.f167976x0.get(str2)).intValue();
            if (z2Var.f168448e.getItem(iIntValue) != null) {
                z2Var.f168448e.getItem(iIntValue).setIcon(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.N(this.f168431e, z2Var.f168449f.f168086e.getResources().getDimensionPixelOffset(R.dimen.ae9), z2Var.f168449f.f168086e.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false)));
                z2Var.f168449f.f168086e.f167967p0.b();
            }
        }
    }
}
