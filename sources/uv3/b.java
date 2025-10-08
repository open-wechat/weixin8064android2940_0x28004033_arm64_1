package uv3;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.SpannableStringBuilder;
import android.widget.TextView;
import bv3.l;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.o;
import wk5.n0;
import y45.n;

/* loaded from: classes4.dex */
public final class b implements l {

    /* renamed from: a, reason: collision with root package name */
    public final String f376266a;

    /* renamed from: b, reason: collision with root package name */
    public final int f376267b;

    /* renamed from: c, reason: collision with root package name */
    public final int f376268c;

    /* renamed from: d, reason: collision with root package name */
    public final int f376269d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f376270e;

    /* renamed from: f, reason: collision with root package name */
    public final WeakReference f376271f;

    public b(TextView textView, String imgUrl, int i16, int i17, int i18, boolean z16) {
        o.g(textView, "textView");
        o.g(imgUrl, "imgUrl");
        this.f376266a = imgUrl;
        this.f376267b = i16;
        this.f376268c = i17;
        this.f376269d = i18;
        this.f376270e = z16;
        this.f376271f = new WeakReference(textView);
    }

    @Override // bv3.l
    public void a(Bitmap bitmap, boolean z16) {
        String str = this.f376266a;
        SnsMethodCalculate.markStartTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$DownloadCallback");
        boolean z17 = this.f376270e;
        try {
        } catch (Throwable th6) {
            m2.e("AdHandleImageSpanLogic", "onDownloadResult, exp=" + th6, null);
        }
        if (bitmap == null || !z16) {
            m2.e("AdHandleImageSpanLogic", "bitmap is null or isSuccess is " + z16 + ", isRefresh is " + z17, null);
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$DownloadCallback");
            return;
        }
        TextView textView = (TextView) this.f376271f.get();
        if (textView == null) {
            m2.s("AdHandleImageSpanLogic", "mTextViewRef getRef is null", null);
            SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$DownloadCallback");
            return;
        }
        Object tag = textView.getTag(R.id.n5q);
        String str2 = tag instanceof String ? (String) tag : null;
        m2.j("AdHandleImageSpanLogic", "imgUrl is " + str + ", tagUrl is " + str2 + ", isRefresh is " + z17, null);
        if (o.b(str, str2)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(textView.getText());
            BitmapDrawable bitmapDrawable = new BitmapDrawable(a3.f181960a.getResources(), bitmap);
            bitmapDrawable.setBounds(0, 0, this.f376267b, this.f376268c);
            n nVar = new n(bitmapDrawable, 1);
            nVar.f429887d = this.f376269d;
            if (!z17 && !n0.B(spannableStringBuilder, '\u2007', false, 2, null)) {
                spannableStringBuilder.append('\u2007');
            }
            spannableStringBuilder.setSpan(nVar, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 34);
            textView.setText(spannableStringBuilder);
        }
        SnsMethodCalculate.markEndTimeMs("onDownloadResult", "com.tencent.mm.plugin.sns.ad.widget.nickname.AdHandleImageSpanLogic$DownloadCallback");
    }
}
