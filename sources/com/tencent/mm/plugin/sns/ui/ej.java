package com.tencent.mm.plugin.sns.ui;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.lang.ref.WeakReference;

/* loaded from: classes4.dex */
public class ej implements bv3.l {

    /* renamed from: a */
    public final WeakReference f158478a;

    /* renamed from: b */
    public final int f158479b;

    public ej(SnsLikesTextView snsLikesTextView) {
        this.f158478a = new WeakReference(snsLikesTextView);
        this.f158479b = is4.a.b(snsLikesTextView.getContext(), 16);
    }

    @Override // bv3.l
    public void a(Bitmap bitmap, boolean z16) {
        WeakReference weakReference;
        SnsMethodCalculate.markStartTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$DownloadCallback");
        try {
            weakReference = this.f158478a;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsLikesTextView", "onDownloadResult, exp=" + th6.toString(), null);
        }
        if (weakReference == null) {
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$DownloadCallback");
            return;
        }
        SnsLikesTextView snsLikesTextView = (SnsLikesTextView) weakReference.get();
        if (snsLikesTextView == null) {
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$DownloadCallback");
            return;
        }
        SpannableStringBuilder spannableStringBuilder = snsLikesTextView.f157473m;
        Object tag = snsLikesTextView.f157472i.getTag(R.id.n5q);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        String str = snsLikesTextView.f157483w;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
        if (tag instanceof String) {
            String str2 = (String) tag;
            if (!TextUtils.isEmpty(str) && str.equals(str2) && spannableStringBuilder != null) {
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
                Drawable bitmapDrawable = snsLikesTextView.f157482v;
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
                if (z16 && bitmap != null) {
                    bitmapDrawable = new BitmapDrawable(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), bitmap);
                    int i16 = this.f158479b;
                    bitmapDrawable.setBounds(0, 0, i16, i16);
                    SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
                    snsLikesTextView.f157484x = bitmapDrawable;
                    SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView");
                }
                spannableStringBuilder.setSpan(new y45.n(bitmapDrawable, 1), 0, 1, 33);
                snsLikesTextView.f157472i.setText(spannableStringBuilder, TextView.BufferType.SPANNABLE);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsLikesTextView", "onDownloadResult, set likeicon " + str2, null);
            }
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ui.SnsLikesTextView$DownloadCallback");
    }
}
