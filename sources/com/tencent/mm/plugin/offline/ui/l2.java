package com.tencent.mm.plugin.offline.ui;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class l2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f143859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f143860e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f143861f;

    public l2(m2 m2Var, String str, Bitmap bitmap) {
        this.f143861f = m2Var;
        this.f143859d = str;
        this.f143860e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        m2 m2Var = this.f143861f;
        String str = m2Var.f143868d;
        String str2 = this.f143859d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "dancy test get picture finish, notifyKey:%s, finalIconUrl:%s", str2, str);
        if (m2Var.f143870f.f143895e.f143730p2.containsKey(str2)) {
            int iIntValue = ((Integer) m2Var.f143870f.f143895e.f143730p2.get(str2)).intValue();
            if (m2Var.f143869e.getItem(iIntValue) != null) {
                m2Var.f143869e.getItem(iIntValue).setIcon(new BitmapDrawable(com.tencent.mm.sdk.platformtools.x.N(this.f143860e, m2Var.f143870f.f143895e.getResources().getDimensionPixelOffset(R.dimen.ae9), m2Var.f143870f.f143895e.getResources().getDimensionPixelOffset(R.dimen.ae9), true, false)));
                if (m2Var.f143870f.f143895e.isFinishing() || m2Var.f143870f.f143895e.isDestroyed()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WalletOfflineCoinPurseUI", "WalletOfflineCoinPurseUI.this.isFinishing() || WalletOfflineCoinPurseUI.this.isDestroyed()\uff1a%s\uff0c%s", Boolean.valueOf(m2Var.f143870f.f143895e.isFinishing()), Boolean.valueOf(m2Var.f143870f.f143895e.isDestroyed()));
                } else {
                    m2Var.f143870f.f143895e.B1.b();
                }
            }
        }
    }
}
