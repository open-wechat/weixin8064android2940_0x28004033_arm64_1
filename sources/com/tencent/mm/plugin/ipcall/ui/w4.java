package com.tencent.mm.plugin.ipcall.ui;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import wq4.ii3;

/* loaded from: classes10.dex */
public class w4 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x4 f134584a;

    public w4(x4 x4Var) {
        this.f134584a = x4Var;
    }

    @Override // tw4.c1
    public void l(int i16) throws UnsupportedEncodingException {
        IPCallShareCouponUI iPCallShareCouponUI = this.f134584a.f134600d;
        if (!iPCallShareCouponUI.H) {
            i16++;
        }
        if (i16 != 0) {
            if (i16 == 1) {
                IPCallShareCouponUI.K6(iPCallShareCouponUI);
                return;
            } else {
                if (i16 != 2) {
                    return;
                }
                IPCallShareCouponUI.L6(iPCallShareCouponUI);
                return;
            }
        }
        iPCallShareCouponUI.getClass();
        ii3 ii3VarE = cz2.f.e();
        if (ii3VarE == null || x8.K0(ii3VarE.f401619t)) {
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("rawUrl", ii3VarE.f401619t);
        intent.putExtra("showShare", false);
        oq4.l.j(iPCallShareCouponUI, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
