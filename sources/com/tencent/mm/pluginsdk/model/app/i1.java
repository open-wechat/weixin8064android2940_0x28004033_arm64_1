package com.tencent.mm.pluginsdk.model.app;

import android.app.Activity;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* loaded from: classes.dex */
public class i1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f178692d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f178693e;

    public i1(Activity activity, String str) {
        this.f178692d = activity;
        this.f178693e = str;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        String strEncode;
        Activity activity = this.f178692d;
        if (activity == null || activity.isFinishing()) {
            return;
        }
        try {
            String strC = k1.c(activity);
            boolean zK0 = x8.K0(strC);
            String str = this.f178693e;
            if (zK0 && x8.K0(str)) {
                return;
            }
            if (x8.K0(str)) {
                strEncode = "";
            } else {
                try {
                    strEncode = URLEncoder.encode(str, rv.f32703b);
                } catch (UnsupportedEncodingException unused) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppUtil", "reportLaunchWechat parse fail", null);
                }
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17591, "", strC, strEncode, 0);
            Boolean bool = Boolean.FALSE;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppUtil", "reportLaunchWechat callPackage=%s, isCategoryHome = %b, url=%s, isCategoryHome= %b", strC, bool, strEncode, bool);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppUtil", "reportLaunchWechat ex:%s", e16.getMessage());
        }
    }
}
