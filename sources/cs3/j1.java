package cs3;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Activity f205781d;

    /* renamed from: e */
    public final /* synthetic */ k1 f205782e;

    /* renamed from: f */
    public final /* synthetic */ long f205783f;

    /* renamed from: g */
    public final /* synthetic */ hx.s1 f205784g;

    public j1(Activity activity, k1 k1Var, long j16, hx.s1 s1Var) {
        this.f205781d = activity;
        this.f205782e = k1Var;
        this.f205783f = j16;
        this.f205784g = s1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask$resumeTask$1");
        Activity activity = this.f205781d;
        String string = activity.getString(R.string.l5x);
        Activity activity2 = this.f205781d;
        String string2 = activity2.getString(R.string.l5y);
        String string3 = activity2.getString(R.string.l5q);
        String string4 = activity2.getString(R.string.sg);
        long j16 = this.f205783f;
        hx.s1 s1Var = this.f205784g;
        k1 k1Var = this.f205782e;
        tw4.e1.C(activity, string, string2, string3, string4, false, new h1(k1Var, j16, s1Var), new i1(k1Var), R.color.aaq);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.OperateDownloadTask$resumeTask$1");
    }
}
