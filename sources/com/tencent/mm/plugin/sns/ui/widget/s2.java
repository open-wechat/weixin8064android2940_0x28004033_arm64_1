package com.tencent.mm.plugin.sns.ui.widget;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public class s2 implements mx3.e0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f161397a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ImageView f161398b;

    public s2(String str, ImageView imageView) {
        this.f161397a = str;
        this.f161398b = imageView;
    }

    @Override // mx3.e0
    public void b(String str) {
        Bitmap bitmapC;
        ImageView imageView = this.f161398b;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil$2");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "trySetAdBossCommentAvater onDownloadedSucc, url=" + this.f161397a, null);
            String str2 = (String) imageView.getTag(R.id.nae);
            String strL = TextUtils.isEmpty(str2) ? "" : mx3.t0.l("adId", str2);
            if (!TextUtils.isEmpty(str) && str.equals(strL) && (bitmapC = mt3.m1.f306743c.c(str)) != null) {
                imageView.setImageBitmap(bitmapC);
                com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "trySetAdBossCommentAvater setImageBitmap", null);
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsCommentUtil", "trySetAdBossCommentAvater, download decode, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil$2");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil$2");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil$2");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil$2");
        com.tencent.mm.sdk.platformtools.m2.j("SnsCommentUtil", "trySetAdBossCommentAvater onDownloadError, url=" + this.f161397a, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentUtil$2");
    }
}
