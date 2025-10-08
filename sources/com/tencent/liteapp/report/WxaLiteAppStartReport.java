package com.tencent.liteapp.report;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.liteapp.gen.LiteAppReporter;
import com.tencent.liteapp.gen.StartAction;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONException;
import org.json.JSONObject;
import sc.e;
import sc.f;

/* loaded from: classes12.dex */
public class WxaLiteAppStartReport implements Parcelable {
    public static final Parcelable.Creator<WxaLiteAppStartReport> CREATOR = new e();
    public final long A;
    public final long B;
    public int C;
    public long D;
    public long E;
    public long F;
    public long G;
    public LiteAppCenter.PageShowInfo H;
    public LiteAppReporter I;

    /* renamed from: d, reason: collision with root package name */
    public String f27524d;

    /* renamed from: e, reason: collision with root package name */
    public String f27525e;

    /* renamed from: f, reason: collision with root package name */
    public String f27526f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f27527g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f27528h;

    /* renamed from: i, reason: collision with root package name */
    public long f27529i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f27530m;

    /* renamed from: n, reason: collision with root package name */
    public long f27531n;

    /* renamed from: o, reason: collision with root package name */
    public long f27532o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f27533p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f27534q;

    /* renamed from: r, reason: collision with root package name */
    public final long f27535r;

    /* renamed from: s, reason: collision with root package name */
    public final long f27536s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f27537t;

    /* renamed from: u, reason: collision with root package name */
    public long f27538u;

    /* renamed from: v, reason: collision with root package name */
    public long f27539v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f27540w;

    /* renamed from: x, reason: collision with root package name */
    public long f27541x;

    /* renamed from: y, reason: collision with root package name */
    public long f27542y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f27543z;

    public WxaLiteAppStartReport() {
        this.f27524d = "";
        this.f27525e = "";
        this.f27526f = "";
        this.f27527g = false;
        this.f27528h = false;
        this.f27529i = 0L;
        this.f27530m = false;
        this.f27531n = 0L;
        this.f27532o = 0L;
        this.f27533p = false;
        this.f27534q = false;
        this.f27535r = 0L;
        this.f27536s = 0L;
        this.f27537t = false;
        this.f27538u = 0L;
        this.f27539v = 0L;
        this.f27540w = false;
        this.f27541x = 0L;
        this.f27542y = 0L;
        this.f27543z = false;
        this.A = 0L;
        this.B = 0L;
        this.C = 0;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.G = 0L;
        this.H = null;
        this.I = null;
    }

    public static void a(LiteAppReporter liteAppReporter, WxaLiteAppStartReport wxaLiteAppStartReport) {
        if (wxaLiteAppStartReport == null || wxaLiteAppStartReport.H == null) {
            liteAppReporter.logStart(StartAction.LOAD_HOME_PAGE_SUCCESS);
        } else {
            liteAppReporter.logStart(StartAction.LOAD_HOME_PAGE_SUCCESS, new f(wxaLiteAppStartReport));
        }
    }

    public String b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appId", this.f27524d);
        jSONObject.put(WxaLiteAppInfo.KEY_PAGE, this.f27526f);
        jSONObject.put("query", this.f27525e);
        jSONObject.put("preloadEngineCost", this.f27539v);
        jSONObject.put("preloadBaseLibCost", this.f27542y);
        jSONObject.put("isPreloadPage", this.f27543z);
        jSONObject.put("checkCost", this.f27532o);
        jSONObject.put("showPageCost", this.E);
        jSONObject.put("appCost", this.F);
        jSONObject.put("renderPageCost", this.G);
        jSONObject.put("showPageResult", this.C);
        LiteAppCenter.PageShowInfo pageShowInfo = this.H;
        if (pageShowInfo != null) {
            jSONObject.put("codeCacheSwitch", pageShowInfo.codeCacheSwitch);
            jSONObject.put("codeCacheResult", this.H.codeCacheResult);
            jSONObject.put("compilePageCost", this.H.compilePageCost);
            jSONObject.put("evalPageCost", this.H.evalPageCost);
            jSONObject.put("evalBaseLibCost", this.H.evalBaseLibCost);
            jSONObject.put("hitSnapshotSwitch", this.H.hitSnapshotSwitch);
            jSONObject.put("snapshotRuntimeType", this.H.snapshotRuntimeType);
            jSONObject.put(TPReportKeys.LiveExKeys.LIVE_EX_EXTRA_INFO, this.H.extraInfo);
        }
        return jSONObject.toString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        parcel.writeString(this.f27524d);
        parcel.writeString(this.f27525e);
        parcel.writeString(this.f27526f);
        parcel.writeByte(this.f27527g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f27528h ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f27529i);
        parcel.writeByte(this.f27530m ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f27531n);
        parcel.writeLong(this.f27532o);
        parcel.writeByte(this.f27533p ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f27534q ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f27535r);
        parcel.writeLong(this.f27536s);
        parcel.writeByte(this.f27537t ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f27538u);
        parcel.writeLong(this.f27539v);
        parcel.writeByte(this.f27540w ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f27541x);
        parcel.writeLong(this.f27542y);
        parcel.writeByte(this.f27543z ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.A);
        parcel.writeLong(this.B);
        parcel.writeInt(this.C);
        parcel.writeLong(this.D);
        parcel.writeLong(this.E);
        parcel.writeLong(this.F);
        parcel.writeLong(this.G);
    }

    public WxaLiteAppStartReport(Parcel parcel) {
        this.f27524d = "";
        this.f27525e = "";
        this.f27526f = "";
        this.f27527g = false;
        this.f27528h = false;
        this.f27529i = 0L;
        this.f27530m = false;
        this.f27531n = 0L;
        this.f27532o = 0L;
        this.f27533p = false;
        this.f27534q = false;
        this.f27535r = 0L;
        this.f27536s = 0L;
        this.f27537t = false;
        this.f27538u = 0L;
        this.f27539v = 0L;
        this.f27540w = false;
        this.f27541x = 0L;
        this.f27542y = 0L;
        this.f27543z = false;
        this.A = 0L;
        this.B = 0L;
        this.C = 0;
        this.D = 0L;
        this.E = 0L;
        this.F = 0L;
        this.G = 0L;
        this.H = null;
        this.I = null;
        this.f27524d = parcel.readString();
        this.f27525e = parcel.readString();
        this.f27526f = parcel.readString();
        this.f27527g = parcel.readByte() != 0;
        this.f27528h = parcel.readByte() != 0;
        this.f27529i = parcel.readLong();
        this.f27530m = parcel.readByte() != 0;
        this.f27531n = parcel.readLong();
        this.f27532o = parcel.readLong();
        this.f27533p = parcel.readByte() != 0;
        this.f27534q = parcel.readByte() != 0;
        this.f27535r = parcel.readLong();
        this.f27536s = parcel.readLong();
        this.f27537t = parcel.readByte() != 0;
        this.f27538u = parcel.readLong();
        this.f27539v = parcel.readLong();
        this.f27540w = parcel.readByte() != 0;
        this.f27541x = parcel.readLong();
        this.f27542y = parcel.readLong();
        this.f27543z = parcel.readByte() != 0;
        this.A = parcel.readLong();
        this.B = parcel.readLong();
        this.C = parcel.readInt();
        this.D = parcel.readLong();
        this.E = parcel.readLong();
        this.F = parcel.readLong();
        this.G = parcel.readLong();
    }
}
