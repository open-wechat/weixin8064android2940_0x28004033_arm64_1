package com.tencent.mm.plugin.appbrand.config;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.plugin.appbrand.api.ParcelableMultiTaskData;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.launching.WeAppOpenUICallbackIPCProxy;
import com.tencent.mm.plugin.appbrand.page.web_renderingcache.WebRenderingCacheDirectoryDescriptor;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import h21.g0;
import h21.q0;
import java.util.ArrayList;
import java.util.List;
import rj.v;

/* loaded from: classes8.dex */
public class AppBrandInitConfigWC extends AppBrandInitConfigLU {
    public static final Parcelable.Creator<AppBrandInitConfigWC> CREATOR = new g0();
    public boolean U1;
    public long V1;
    public String W1;
    public String X1;
    public boolean Y1;
    public WebRenderingCacheDirectoryDescriptor Z1;

    /* renamed from: a2 */
    public volatile QualitySession f72862a2;

    /* renamed from: b2 */
    public boolean f72863b2;

    /* renamed from: c2 */
    public boolean f72864c2;

    /* renamed from: d2 */
    public int f72865d2;

    /* renamed from: e2 */
    public final String f72866e2;

    /* renamed from: f2 */
    public AppBrandLaunchFromNotifyReferrer f72867f2;

    /* renamed from: g2 */
    public String f72868g2;

    /* renamed from: h2 */
    public int f72869h2;

    /* renamed from: i2 */
    public int f72870i2;

    /* renamed from: j2 */
    public int f72871j2;

    /* renamed from: k2 */
    public int f72872k2;

    /* renamed from: l2 */
    public boolean f72873l2;

    /* renamed from: m2 */
    public long f72874m2;

    /* renamed from: n2 */
    public List f72875n2;

    /* renamed from: o2 */
    public WeAppOpenDeclarePromptBundle f72876o2;

    /* renamed from: p2 */
    public WeAppOpenUICallbackIPCProxy f72877p2;

    /* renamed from: q2 */
    public boolean f72878q2;

    /* renamed from: r2 */
    public ParcelableMultiTaskData f72879r2;

    /* renamed from: s2 */
    public String f72880s2;

    /* renamed from: t2 */
    public String f72881t2;

    /* renamed from: u2 */
    public q0 f72882u2;

    /* renamed from: v2 */
    public boolean f72883v2;

    /* renamed from: w2 */
    public int f72884w2;

    /* renamed from: x2 */
    public boolean f72885x2;

    public AppBrandInitConfigWC(Parcel parcel) {
        super(parcel);
        this.Y1 = false;
        this.f72873l2 = false;
        this.f72874m2 = 0L;
        this.f72875n2 = new ArrayList();
        this.f72878q2 = false;
        this.f72879r2 = null;
        this.f72880s2 = "";
        this.f72881t2 = "";
        q0 q0Var = q0.f258333d;
        this.f72882u2 = q0Var;
        this.f72883v2 = false;
        this.f72884w2 = 0;
        this.f72885x2 = false;
        this.U1 = parcel.readByte() != 0;
        this.f72863b2 = parcel.readByte() != 0;
        this.f72864c2 = parcel.readByte() != 0;
        this.f72865d2 = parcel.readInt();
        this.V1 = parcel.readLong();
        this.W1 = parcel.readString();
        this.f72862a2 = (QualitySession) parcel.readParcelable(QualitySession.class.getClassLoader());
        this.Y1 = parcel.readByte() > 0;
        this.X1 = parcel.readString();
        this.Z1 = (WebRenderingCacheDirectoryDescriptor) parcel.readParcelable(WebRenderingCacheDirectoryDescriptor.class.getClassLoader());
        this.f72866e2 = parcel.readString();
        this.f72867f2 = (AppBrandLaunchFromNotifyReferrer) parcel.readParcelable(AppBrandLaunchFromNotifyReferrer.class.getClassLoader());
        this.f72868g2 = parcel.readString();
        this.f72869h2 = parcel.readInt();
        this.f72870i2 = parcel.readInt();
        this.f72871j2 = parcel.readInt();
        this.f72873l2 = parcel.readByte() > 0;
        this.f72876o2 = (WeAppOpenDeclarePromptBundle) parcel.readParcelable(WeAppOpenDeclarePromptBundle.class.getClassLoader());
        parcel.readStringList(this.f72875n2);
        this.f72877p2 = (WeAppOpenUICallbackIPCProxy) parcel.readParcelable(WeAppOpenUICallbackIPCProxy.class.getClassLoader());
        this.f72878q2 = parcel.readByte() > 0;
        this.f72879r2 = (ParcelableMultiTaskData) parcel.readParcelable(ParcelableMultiTaskData.class.getClassLoader());
        this.f72880s2 = parcel.readString();
        this.f72881t2 = parcel.readString();
        String string = parcel.readString();
        this.f72882u2 = TextUtils.isEmpty(string) ? q0Var : q0.valueOf(string);
        this.f72883v2 = parcel.readByte() > 0;
        this.f72874m2 = parcel.readLong();
        if (parcel.dataAvail() > 0) {
            this.K = parcel.readDouble();
        }
        if (parcel.dataAvail() > 0) {
            this.S1 = parcel.readString();
            this.f28812x1 = parcel.readString();
        }
        if (parcel.dataAvail() > 0) {
            this.f28814y0 = parcel.readString();
            this.f28815y1 = parcel.readInt();
        }
        if (parcel.dataAvail() > 0) {
            this.f72884w2 = parcel.readInt();
        }
        if (parcel.dataAvail() > 0) {
            this.T1 = (AppBrandLaunchModeParams) parcel.readParcelable(AppBrandLaunchModeParams.class.getClassLoader());
        }
        if (parcel.dataAvail() > 0) {
            this.f72885x2 = parcel.readByte() != 0;
        }
        if (parcel.dataAvail() > 0) {
            this.f72872k2 = parcel.readInt();
        }
        if (parcel.dataAvail() > 0) {
            this.T = parcel.readString();
        }
        if (parcel.dataAvail() > 0) {
            this.f28802s1 = parcel.readByte() > 0;
        }
        if (parcel.dataAvail() > 0) {
            this.P1 = parcel.readString();
        }
    }

    @Override // com.tencent.luggage.sdk.config.AppBrandInitConfigLU, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig
    /* renamed from: a */
    public AppBrandInitConfig clone() {
        Parcel parcelB = b();
        AppBrandInitConfigWC appBrandInitConfigWC = new AppBrandInitConfigWC(parcelB);
        parcelB.recycle();
        return appBrandInitConfigWC;
    }

    @Override // com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig
    public Parcel b() {
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.setDataPosition(0);
        writeToParcel(parcelObtain, 0);
        parcelObtain.setDataPosition(0);
        return parcelObtain;
    }

    @Override // com.tencent.luggage.sdk.config.AppBrandInitConfigLU, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig
    public Object clone() {
        Parcel parcelB = b();
        AppBrandInitConfigWC appBrandInitConfigWC = new AppBrandInitConfigWC(parcelB);
        parcelB.recycle();
        return appBrandInitConfigWC;
    }

    @Override // com.tencent.luggage.sdk.config.AppBrandInitConfigLU
    /* renamed from: e */
    public AppBrandInitConfigLU clone() {
        Parcel parcelB = b();
        AppBrandInitConfigWC appBrandInitConfigWC = new AppBrandInitConfigWC(parcelB);
        parcelB.recycle();
        return appBrandInitConfigWC;
    }

    @Override // com.tencent.luggage.sdk.config.AppBrandInitConfigLU
    public String toString() {
        StringBuilder sb6 = new StringBuilder("AppBrandInitConfigWC {visitingSessionId='");
        sb6.append(this.f28806v);
        sb6.append("', wxaLaunchInstanceId=");
        sb6.append(this.f28808w);
        sb6.append(", clickTimestamp=");
        sb6.append(this.I);
        sb6.append(", username='");
        sb6.append(this.f28810x);
        sb6.append("', appId='");
        sb6.append(this.f72848d);
        sb6.append("', brandName='");
        sb6.append(this.f72849e);
        sb6.append("', debugType=");
        sb6.append(this.f72851g);
        sb6.append(", uin=");
        sb6.append(v.a(this.f28811x0));
        sb6.append(", isPluginApp=");
        sb6.append(this.U1);
        sb6.append(", appServiceType=");
        sb6.append(this.f28816z);
        sb6.append(", isAdContact=");
        sb6.append(this.f72863b2);
        sb6.append(", isGameAdContact=");
        sb6.append(this.f72864c2);
        sb6.append(", performanceValue=");
        sb6.append(this.f72865d2);
        sb6.append(", orientation='");
        sb6.append(this.f72852h);
        sb6.append("', enterPath='");
        sb6.append(this.f72853i);
        sb6.append("', shareName='");
        sb6.append(this.B);
        sb6.append("', shareKey='");
        sb6.append(this.C);
        sb6.append("', startTime=");
        sb6.append(this.I);
        sb6.append(", attrsFromCgi=");
        sb6.append(this.K1);
        sb6.append(", referrer=");
        sb6.append(this.D);
        sb6.append(", extInfo=");
        sb6.append(this.F);
        sb6.append(", appVersion=");
        sb6.append(this.L);
        sb6.append(", launchMode=");
        sb6.append(this.C1);
        sb6.append(", reloadIfExists=");
        sb6.append(this.f28801r1);
        sb6.append("\uff0c triggerServiceName=");
        sb6.append(this.X1);
        sb6.append("\uff0c createdAsHalfScreen=");
        sb6.append(this.E1);
        sb6.append(", halfScreenConfig=");
        sb6.append(this.D1.c() ? this.D1.toString() : "dummy");
        sb6.append(", secFlagForSinglePageMode=");
        sb6.append(this.F1);
        sb6.append(", showRelievedBuyFlag=");
        sb6.append(this.f72869h2);
        sb6.append(", showFlagshipFlag=");
        sb6.append(this.f72870i2);
        sb6.append(", showFinancialLicenseFlag=");
        sb6.append(this.f72872k2);
        sb6.append(", dependLibBitFlag=");
        sb6.append(this.f72874m2);
        sb6.append(", wxAppWeakNetTypeFlags=");
        sb6.append(this.O1);
        sb6.append(", wxAppLibServerMode=");
        sb6.append(this.N1);
        sb6.append(", useAndroid12PluginAdapter=");
        sb6.append(this.f72885x2);
        sb6.append('}');
        return sb6.toString();
    }

    @Override // com.tencent.luggage.sdk.config.AppBrandInitConfigLU, com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        super.writeToParcel(parcel, i16);
        parcel.writeByte(this.U1 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f72863b2 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f72864c2 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f72865d2);
        parcel.writeLong(this.V1);
        parcel.writeString(this.W1);
        parcel.writeParcelable(this.f72862a2, i16);
        parcel.writeByte(this.Y1 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.X1);
        parcel.writeParcelable(this.Z1, i16);
        parcel.writeString(this.f72866e2);
        parcel.writeParcelable(this.f72867f2, i16);
        parcel.writeString(this.f72868g2);
        parcel.writeInt(this.f72869h2);
        parcel.writeInt(this.f72870i2);
        parcel.writeInt(this.f72871j2);
        parcel.writeByte(this.f72873l2 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f72876o2, i16);
        parcel.writeStringList(this.f72875n2);
        parcel.writeParcelable(this.f72877p2, i16);
        parcel.writeByte(this.f72878q2 ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f72879r2, i16);
        parcel.writeString(this.f72880s2);
        parcel.writeString(this.f72881t2);
        parcel.writeString(this.f72882u2.name());
        parcel.writeByte(this.f72883v2 ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f72874m2);
        parcel.writeDouble(this.K);
        parcel.writeString(this.S1);
        parcel.writeString(this.f28812x1);
        parcel.writeString(this.f28814y0);
        parcel.writeInt(this.f28815y1);
        parcel.writeInt(this.f72884w2);
        parcel.writeParcelable(this.T1, i16);
        parcel.writeByte(this.f72885x2 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f72872k2);
        parcel.writeString(this.T);
        parcel.writeByte(this.f28802s1 ? (byte) 1 : (byte) 0);
        parcel.writeString(this.P1);
    }
}
