package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.os.AsyncTask;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class pw extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f160298a;

    /* renamed from: b, reason: collision with root package name */
    public final String f160299b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f160300c;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f160301d;

    /* renamed from: e, reason: collision with root package name */
    public final String f160302e;

    public pw(TextView textView, ImageView imageView, String str, String str2, String str3) {
        this.f160298a = str;
        this.f160299b = str2;
        this.f160300c = textView;
        this.f160301d = imageView;
        this.f160302e = str3;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
        long jCurrentTimeMillis = System.currentTimeMillis();
        mx3.k kVarG = mx3.k.g();
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String str = this.f160298a;
        boolean zM = kVarG.m(context, str);
        int i16 = 1;
        if (!zM) {
            int iF = mx3.k.g().f(this.f160299b);
            i16 = iF == 3 ? 2 : iF == 2 ? 3 : iF == 1 ? 4 : 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TimeLineAdView", "pkg is " + str + ", state is " + i16 + ", cost time is " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
        Integer numValueOf = Integer.valueOf(i16);
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
        return numValueOf;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
        Integer num = (Integer) obj;
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
        int iIntValue = num.intValue();
        TextView textView = this.f160300c;
        if (iIntValue == 1) {
            textView.setText(R.string.f48937j64);
        } else if (num.intValue() == 2) {
            textView.setText(R.string.f48936j63);
        } else if (num.intValue() == 3) {
            textView.setText(R.string.j67);
        } else if (num.intValue() == 4) {
            textView.setText(R.string.f48935j62);
        } else {
            textView.setText(this.f160302e);
        }
        int iIntValue2 = num.intValue();
        ImageView imageView = this.f160301d;
        if (iIntValue2 != 1) {
            imageView.setImageResource(R.raw.light_download_icon);
        } else {
            imageView.setImageResource(R.raw.album_advertise_link_icon);
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.TimeLineAdView$DownLoadStateRefreshTask");
    }
}
