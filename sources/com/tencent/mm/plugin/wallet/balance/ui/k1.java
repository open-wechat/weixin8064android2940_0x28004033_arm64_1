package com.tencent.mm.plugin.wallet.balance.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class k1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f167883d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f167884e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l1 f167885f;

    public k1(l1 l1Var, String str, Bitmap bitmap) {
        this.f167885f = l1Var;
        this.f167883d = str;
        this.f167884e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        l1 l1Var = this.f167885f;
        String str = l1Var.f167888d;
        String str2 = this.f167883d;
        m2.j("MicroMsg.WalletBalanceSaveUI", "dancy test get picture finish, notifyKey:%s, finalIconUrl:%s", str2, str);
        if (l1Var.f167890f.f168465e.A.containsKey(str2)) {
            int iIntValue = ((Integer) l1Var.f167890f.f168465e.A.get(str2)).intValue();
            if (l1Var.f167889e.getItem(iIntValue) != null) {
                l1Var.f167889e.getItem(iIntValue).setIcon(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.N(this.f167884e, l1Var.f167890f.f168465e.getResources().getDimensionPixelOffset(R.dimen.ae9), l1Var.f167890f.f168465e.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false)));
                l1Var.f167890f.f168465e.f167816u.b();
            }
        }
    }
}
