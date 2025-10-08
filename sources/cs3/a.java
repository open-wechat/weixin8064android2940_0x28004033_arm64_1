package cs3;

import android.content.DialogInterface;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e f205723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f205725f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f205726g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f205727h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f205728i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f205729m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f205730n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ int f205731o;

    /* renamed from: p, reason: collision with root package name */
    public final /* synthetic */ boolean f205732p;

    /* renamed from: q, reason: collision with root package name */
    public final /* synthetic */ String f205733q;

    public a(e eVar, String str, String str2, String str3, String str4, String str5, long j16, boolean z16, int i16, boolean z17, String str6) {
        this.f205723d = eVar;
        this.f205724e = str;
        this.f205725f = str2;
        this.f205726g = str3;
        this.f205727h = str4;
        this.f205728i = str5;
        this.f205729m = j16;
        this.f205730n = z16;
        this.f205731o = i16;
        this.f205732p = z17;
        this.f205733q = str6;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$doAction$3$1");
        dialogInterface.dismiss();
        e eVar = this.f205723d;
        String appId = this.f205724e;
        kotlin.jvm.internal.o.f(appId, "$appId");
        String pkg = this.f205725f;
        kotlin.jvm.internal.o.f(pkg, "$pkg");
        String md52 = this.f205726g;
        kotlin.jvm.internal.o.f(md52, "$md5");
        String url = this.f205727h;
        kotlin.jvm.internal.o.f(url, "$url");
        String filename = this.f205728i;
        kotlin.jvm.internal.o.f(filename, "$filename");
        long j16 = this.f205729m;
        boolean z16 = this.f205730n;
        int i17 = this.f205731o;
        boolean z17 = this.f205732p;
        String wxAppId = this.f205733q;
        kotlin.jvm.internal.o.f(wxAppId, "$wxAppId");
        SnsMethodCalculate.markStartTimeMs("access$startDownload", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight");
        long jP = eVar.p(appId, pkg, md52, url, filename, j16, z16, i17, z17, wxAppId);
        SnsMethodCalculate.markEndTimeMs("access$startDownload", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(d4.COL_ID, jP);
        SnsMethodCalculate.markStartTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight");
        e eVar2 = this.f205723d;
        eVar2.m(jSONObject);
        SnsMethodCalculate.markEndTimeMs("access$makeReturnOK", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight");
        eVar2.b(jSONObject);
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.AddDownloadTaskStraight$doAction$3$1");
    }
}
