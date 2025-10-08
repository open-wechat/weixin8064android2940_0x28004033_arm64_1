package pw3;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class h0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Context f331476d;

    /* renamed from: e */
    public final /* synthetic */ String f331477e;

    /* renamed from: f */
    public final /* synthetic */ int f331478f;

    /* renamed from: g */
    public final /* synthetic */ String f331479g;

    /* renamed from: h */
    public final /* synthetic */ String f331480h;

    /* renamed from: i */
    public final /* synthetic */ String f331481i;

    /* renamed from: m */
    public final /* synthetic */ String f331482m;

    /* renamed from: n */
    public final /* synthetic */ int f331483n;

    /* renamed from: o */
    public final /* synthetic */ String f331484o;

    public h0(Context context, String str, int i16, String str2, String str3, String str4, String str5, int i17, String str6) {
        this.f331476d = context;
        this.f331477e = str;
        this.f331478f = i16;
        this.f331479g = str2;
        this.f331480h = str3;
        this.f331481i = str4;
        this.f331482m = str5;
        this.f331483n = i17;
        this.f331484o = str6;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdUtil$2");
        Intent launchIntentForPackage = this.f331476d.getPackageManager().getLaunchIntentForPackage(this.f331477e);
        if (this.f331478f != 2) {
            b0.e(this.f331479g, this.f331480h, 0, 2, this.f331481i, this.f331482m, this.f331483n);
        }
        ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ka(this.f331476d, launchIntentForPackage, this.f331484o, this.f331478f, new g0(this), null);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.data.SnsAdUtil$2");
    }
}
