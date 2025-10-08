package com.tencent.mm.plugin.sns.ui;

import android.os.AsyncTask;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class da extends AsyncTask {

    /* renamed from: a, reason: collision with root package name */
    public final String f158365a;

    /* renamed from: b, reason: collision with root package name */
    public final String f158366b;

    /* renamed from: c, reason: collision with root package name */
    public final Button f158367c;

    /* renamed from: d, reason: collision with root package name */
    public final String f158368d;

    public da(Button button, String str, String str2, String str3) {
        this.f158365a = str;
        this.f158366b = str2;
        this.f158367c = button;
        this.f158368d = str3;
    }

    @Override // android.os.AsyncTask
    public Object doInBackground(Object[] objArr) {
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
        SnsMethodCalculate.markStartTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
        int i16 = 1;
        if (!mx3.k.g().m(com.tencent.mm.sdk.platformtools.a3.f181960a, this.f158365a)) {
            int iF = mx3.k.g().f(this.f158366b);
            i16 = iF == 3 ? 2 : iF == 2 ? 3 : iF == 1 ? 4 : 0;
        }
        Integer numValueOf = Integer.valueOf(i16);
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
        SnsMethodCalculate.markEndTimeMs("doInBackground", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
        return numValueOf;
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(Object obj) {
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
        Integer num = (Integer) obj;
        SnsMethodCalculate.markStartTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
        int iIntValue = num.intValue();
        Button button = this.f158367c;
        if (iIntValue == 1) {
            button.setText(R.string.f48937j64);
        } else if (num.intValue() == 2) {
            button.setText(R.string.f48936j63);
        } else if (num.intValue() == 3) {
            button.setText(R.string.j67);
        } else if (num.intValue() == 4) {
            button.setText(R.string.f48935j62);
        } else {
            button.setText(this.f158368d);
        }
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
        SnsMethodCalculate.markEndTimeMs("onPostExecute", "com.tencent.mm.plugin.sns.ui.SnsAdCardActionBtnCtrl$DownLoadStateRefreshTask");
    }
}
