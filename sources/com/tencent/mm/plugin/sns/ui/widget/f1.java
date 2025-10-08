package com.tencent.mm.plugin.sns.ui.widget;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public class f1 implements mx3.e0 {

    /* renamed from: a */
    public final /* synthetic */ WeImageView f161268a;

    /* renamed from: b */
    public final /* synthetic */ String f161269b;

    /* renamed from: c */
    public final /* synthetic */ TextView f161270c;

    public f1(WeImageView weImageView, String str, TextView textView) {
        this.f161268a = weImageView;
        this.f161269b = str;
        this.f161270c = textView;
    }

    @Override // mx3.e0
    public void b(String str) {
        WeImageView weImageView = this.f161268a;
        SnsMethodCalculate.markStartTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils$1");
        try {
            String str2 = (String) weImageView.getTag(R.id.n1z);
            String strL = TextUtils.isEmpty(str2) ? "" : mx3.t0.l("adId", str2);
            if (!TextUtils.isEmpty(str) && str.equals(strL)) {
                Bitmap bitmapF = com.tencent.mm.sdk.platformtools.x.F(str, null);
                if (bitmapF != null) {
                    weImageView.setImageBitmap(bitmapF);
                    weImageView.setVisibility(0);
                    TextView textView = this.f161270c;
                    if (textView != null && (textView.getLayoutParams() instanceof LinearLayout.LayoutParams)) {
                        ((LinearLayout.LayoutParams) textView.getLayoutParams()).leftMargin = 0;
                    }
                    weImageView.hashCode();
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("SnsCardAdTagUtils", "onDownloaded, bitmap==null", null);
                }
            }
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsCardAdTagUtils", "onDownloaded, exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloaded", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils$1");
    }

    @Override // mx3.e0
    public void c() {
        SnsMethodCalculate.markStartTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils$1");
        SnsMethodCalculate.markEndTimeMs("onStartDownload", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils$1");
    }

    @Override // mx3.e0
    public void d() {
        SnsMethodCalculate.markStartTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils$1");
        WeImageView weImageView = this.f161268a;
        weImageView.setTag(R.id.n1z, "");
        weImageView.setVisibility(8);
        com.tencent.mm.sdk.platformtools.m2.e("SnsCardAdTagUtils", "onDownloadError, hash=" + weImageView.hashCode() + ", url=" + this.f161269b, null);
        SnsMethodCalculate.markEndTimeMs("onDownloadError", "com.tencent.mm.plugin.sns.ui.widget.SnsCardAdTagUtils$1");
    }
}
