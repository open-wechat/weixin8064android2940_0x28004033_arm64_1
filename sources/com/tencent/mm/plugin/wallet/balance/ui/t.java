package com.tencent.mm.plugin.wallet.balance.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f168486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f168487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f168488f;

    public t(u uVar, String str, Bitmap bitmap) {
        this.f168488f = uVar;
        this.f168486d = str;
        this.f168487e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iIntValue;
        u uVar = this.f168488f;
        String str = uVar.f168492d;
        String str2 = this.f168486d;
        m2.j("MicroMsg.WalletBalanceFetchUI", "dancy test get picture finish, notifyKey:%s, finalIconUrl:%s", str2, str);
        if (!uVar.f168494f.f168505f.Q.a() || !uVar.f168494f.f168505f.V.containsKey(str2) || (iIntValue = ((Integer) uVar.f168494f.f168505f.V.get(str2)).intValue()) >= uVar.f168493e.size() || uVar.f168493e.getItem(iIntValue) == null) {
            return;
        }
        uVar.f168493e.getItem(iIntValue).setIcon(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.N(this.f168487e, uVar.f168494f.f168505f.getResources().getDimensionPixelOffset(R.dimen.ae9), uVar.f168494f.f168505f.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false)));
        uVar.f168494f.f168505f.Q.b();
    }
}
