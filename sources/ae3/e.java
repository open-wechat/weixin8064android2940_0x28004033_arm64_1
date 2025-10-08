package ae3;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import tq4.lf;

/* loaded from: classes6.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2701d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f2702e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f2703f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f2704g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f2705h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f2706i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f2707m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f2708n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f2709o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ String f2710p;

    public e(int i16, String str, Activity activity, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.f2701d = i16;
        this.f2702e = str;
        this.f2703f = activity;
        this.f2704g = str2;
        this.f2705h = str3;
        this.f2706i = str4;
        this.f2707m = str5;
        this.f2708n = str6;
        this.f2709o = str7;
        this.f2710p = str8;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("[doReturnAndFinish] errorCode\uff1a");
        int i16 = this.f2701d;
        sb6.append(i16);
        sb6.append(", errorMsg\uff1a");
        String str = this.f2702e;
        sb6.append(str);
        m2.j("MicroMsg.PalmPrintHelper", sb6.toString(), null);
        Intent intent = new Intent();
        intent.putExtra("palm_error_code", i16);
        if (str == null) {
            str = "88888";
        }
        intent.putExtra("palm_error_msg", str);
        String str2 = this.f2704g;
        if (str2 == null) {
            str2 = "";
        }
        intent.putExtra("palm_stats_file_path", str2);
        String str3 = this.f2705h;
        if (str3 == null) {
            str3 = "";
        }
        intent.putExtra("palm_register_image_path", str3);
        String str4 = this.f2706i;
        if (str4 == null) {
            str4 = "";
        }
        intent.putExtra("palm_register_image_md5", str4);
        String str5 = this.f2707m;
        if (str5 == null) {
            str5 = "";
        }
        intent.putExtra("palm_live_image_path", str5);
        String str6 = this.f2708n;
        if (str6 == null) {
            str6 = "";
        }
        intent.putExtra("palm_live_image_md5", str6);
        String str7 = this.f2709o;
        if (str7 == null) {
            str7 = "";
        }
        intent.putExtra("palm_video_path", str7);
        String str8 = this.f2710p;
        intent.putExtra("palm_video_md5", str8 != null ? str8 : "");
        intent.putExtra("phone_type", lf.f366621b + '_' + lf.f366622c);
        Activity activity = this.f2703f;
        activity.setResult(-1, intent);
        activity.finish();
    }
}
