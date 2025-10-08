package cs3;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Activity f205740d;

    /* renamed from: e */
    public final /* synthetic */ e f205741e;

    /* renamed from: f */
    public final /* synthetic */ String f205742f;

    /* renamed from: g */
    public final /* synthetic */ String f205743g;

    /* renamed from: h */
    public final /* synthetic */ String f205744h;

    /* renamed from: i */
    public final /* synthetic */ String f205745i;

    /* renamed from: m */
    public final /* synthetic */ String f205746m;

    /* renamed from: n */
    public final /* synthetic */ long f205747n;

    /* renamed from: o */
    public final /* synthetic */ boolean f205748o;

    /* renamed from: p */
    public final /* synthetic */ int f205749p;

    /* renamed from: q */
    public final /* synthetic */ boolean f205750q;

    /* renamed from: r */
    public final /* synthetic */ String f205751r;

    public c(Activity activity, e eVar, String str, String str2, String str3, String str4, String str5, long j16, boolean z16, int i16, boolean z17, String str6) {
        this.f205740d = activity;
        this.f205741e = eVar;
        this.f205742f = str;
        this.f205743g = str2;
        this.f205744h = str3;
        this.f205745i = str4;
        this.f205746m = str5;
        this.f205747n = j16;
        this.f205748o = z16;
        this.f205749p = i16;
        this.f205750q = z17;
        this.f205751r = str6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$doAction$3");
        Activity activity = this.f205740d;
        String string = activity.getString(R.string.l5x);
        Activity activity2 = this.f205740d;
        String string2 = activity2.getString(R.string.l5y);
        String string3 = activity2.getString(R.string.l5q);
        String string4 = activity2.getString(R.string.sg);
        e eVar = this.f205741e;
        tw4.e1.C(activity, string, string2, string3, string4, false, new a(eVar, this.f205742f, this.f205743g, this.f205744h, this.f205745i, this.f205746m, this.f205747n, this.f205748o, this.f205749p, this.f205750q, this.f205751r), new b(eVar), R.color.aaq);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$doAction$3");
    }
}
