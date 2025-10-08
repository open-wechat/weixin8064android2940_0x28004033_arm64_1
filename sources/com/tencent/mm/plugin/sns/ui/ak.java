package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes.dex */
public class ak implements bv3.l {

    /* renamed from: a, reason: collision with root package name */
    public final WeakReference f158013a;

    /* renamed from: b, reason: collision with root package name */
    public final int f158014b;

    /* renamed from: c, reason: collision with root package name */
    public final String f158015c;

    public ak(TextView textView, String str) {
        this.f158013a = new WeakReference(textView);
        this.f158014b = is4.a.b(textView.getContext(), 16);
        this.f158015c = str;
    }

    @Override // bv3.l
    public void a(Bitmap bitmap, boolean z16) {
        WeakReference weakReference;
        String str = this.f158015c;
        SnsMethodCalculate.markStartTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$DownloadCallback");
        try {
            weakReference = this.f158013a;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMsgUI", "onDownloadResult, exp=" + th6.toString(), null);
        }
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$DownloadCallback");
            return;
        }
        TextView textView = (TextView) weakReference.get();
        if (textView == null) {
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$DownloadCallback");
            return;
        }
        Object tag = textView.getTag(R.id.n5q);
        if (tag instanceof String) {
            String str2 = (String) tag;
            if (!TextUtils.isEmpty(str) && str.equals(str2) && z16 && bitmap != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsMsgUI", "onDownloadResult: success", null);
                BitmapDrawable bitmapDrawable = new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), bitmap);
                int i16 = this.f158014b;
                bitmapDrawable.setBounds(0, 0, i16, i16);
                textView.setCompoundDrawables(bitmapDrawable, null, null, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsMsgUI$DownloadCallback");
    }
}
