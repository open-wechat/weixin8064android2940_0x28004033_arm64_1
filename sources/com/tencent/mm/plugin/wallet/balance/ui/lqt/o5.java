package com.tencent.mm.plugin.wallet.balance.ui.lqt;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class o5 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f168287d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f168288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p5 f168289f;

    public o5(p5 p5Var, String str, Bitmap bitmap) {
        this.f168289f = p5Var;
        this.f168287d = str;
        this.f168288e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue;
        p5 p5Var = this.f168289f;
        String str = p5Var.f168306d;
        String str2 = this.f168287d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletLqtSaveFetchUI", "dancy test get picture finish, notifyKey:%s, finalIconUrl:%s", str2, str);
        if (!p5Var.f168308f.f168349d.a() || !p5Var.f168308f.f168350e.E1.containsKey(str2) || (iIntValue = ((Integer) p5Var.f168308f.f168350e.E1.get(str2)).intValue()) >= p5Var.f168307e.size() || p5Var.f168307e.getItem(iIntValue) == null) {
            return;
        }
        p5Var.f168307e.getItem(iIntValue).setIcon(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.N(this.f168288e, p5Var.f168308f.f168350e.getResources().getDimensionPixelOffset(R.dimen.ae9), p5Var.f168308f.f168350e.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false)));
        p5Var.f168308f.f168349d.b();
    }
}
