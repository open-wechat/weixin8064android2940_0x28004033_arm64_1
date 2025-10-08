package com.tencent.mm.plugin.appbrand.config;

import android.content.Context;
import android.graphics.Color;
import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import h21.a2;
import h21.b2;
import h21.c2;
import h21.d2;
import h21.e2;
import h21.f2;
import h21.q0;
import h21.z1;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001:\f\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u00a8\u0006\u000e"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/HalfScreenConfig;", "Landroid/os/Parcelable;", "h21/z1", "BackgroundShapeConfig", "com/tencent/mm/plugin/appbrand/config/k", "h21/a2", "CloseWhenClickEmptyAreaConfig", "CustomSubjectInfo", "h21/c2", "HalfScreenHeaderTipsListenerProxy", "h21/d2", "h21/e2", "ShareActionConfig", "h21/f2", "data-model_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class HalfScreenConfig implements Parcelable {
    public static final Parcelable.Creator<HalfScreenConfig> CREATOR = new b2();
    public static final HalfScreenConfig Y = new HalfScreenConfig(false, 0, null, false, null, false, null, null, false, false, null, null, false, false, null, false, 0, null, 0, 0, 0, false, false, false, null, false, null, 0, false, null, false, 0, false, false, false, false, null, null, null, false, null, null, false, -4, 2047, null);
    public static final int Z = Color.parseColor("#66000000");
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final e2 D;
    public final boolean E;
    public final CustomSubjectInfo F;
    public final int G;
    public final boolean H;
    public final String I;

    /* renamed from: J, reason: collision with root package name */
    public final boolean f72935J;
    public final int K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean P;
    public final c2 Q;
    public String R;
    public WeAppHalfScreenHeaderTipsListener S;
    public final boolean T;
    public final String U;
    public final String V;
    public final boolean W;
    public final boolean X;

    /* renamed from: d, reason: collision with root package name */
    public final int f72936d;

    /* renamed from: e, reason: collision with root package name */
    public final z1 f72937e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f72938f;

    /* renamed from: g, reason: collision with root package name */
    public final BackgroundShapeConfig f72939g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f72940h;

    /* renamed from: i, reason: collision with root package name */
    public final CloseWhenClickEmptyAreaConfig f72941i;

    /* renamed from: m, reason: collision with root package name */
    public final a2 f72942m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f72943n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f72944o;

    /* renamed from: p, reason: collision with root package name */
    public WeAppHalfScreenStatusChangeListener f72945p;

    /* renamed from: q, reason: collision with root package name */
    public final f2 f72946q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f72947r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f72948s;

    /* renamed from: t, reason: collision with root package name */
    public final q0 f72949t;

    /* renamed from: u, reason: collision with root package name */
    public final boolean f72950u;

    /* renamed from: v, reason: collision with root package name */
    public final int f72951v;

    /* renamed from: w, reason: collision with root package name */
    public final ShareActionConfig f72952w;

    /* renamed from: x, reason: collision with root package name */
    public final int f72953x;

    /* renamed from: y, reason: collision with root package name */
    public final int f72954y;

    /* renamed from: z, reason: collision with root package name */
    public final int f72955z;

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/HalfScreenConfig$CloseWhenClickEmptyAreaConfig;", "Landroid/os/Parcelable;", "data-model_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes3.dex */
    public static final /* data */ class CloseWhenClickEmptyAreaConfig implements Parcelable {
        public static final Parcelable.Creator<CloseWhenClickEmptyAreaConfig> CREATOR = new l();

        /* renamed from: f, reason: collision with root package name */
        public static final CloseWhenClickEmptyAreaConfig f72962f = new CloseWhenClickEmptyAreaConfig("", z1.f258424d);

        /* renamed from: d, reason: collision with root package name */
        public final String f72963d;

        /* renamed from: e, reason: collision with root package name */
        public final z1 f72964e;

        public CloseWhenClickEmptyAreaConfig(String activityClassName, z1 closeAnimStyle) {
            kotlin.jvm.internal.o.g(activityClassName, "activityClassName");
            kotlin.jvm.internal.o.g(closeAnimStyle, "closeAnimStyle");
            this.f72963d = activityClassName;
            this.f72964e = closeAnimStyle;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CloseWhenClickEmptyAreaConfig)) {
                return false;
            }
            CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig = (CloseWhenClickEmptyAreaConfig) obj;
            return kotlin.jvm.internal.o.b(this.f72963d, closeWhenClickEmptyAreaConfig.f72963d) && this.f72964e == closeWhenClickEmptyAreaConfig.f72964e;
        }

        public int hashCode() {
            return (this.f72963d.hashCode() * 31) + this.f72964e.hashCode();
        }

        public String toString() {
            return "CloseWhenClickEmptyAreaConfig(activityClassName=" + this.f72963d + ", closeAnimStyle=" + this.f72964e + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            kotlin.jvm.internal.o.g(parcel, "parcel");
            parcel.writeString(this.f72963d);
            parcel.writeString(this.f72964e.name());
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/HalfScreenConfig$CustomSubjectInfo;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/config/m", "data-model_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes3.dex */
    public static final /* data */ class CustomSubjectInfo implements Parcelable {
        public static final m CREATOR = new m(null);

        /* renamed from: f, reason: collision with root package name */
        public static final CustomSubjectInfo f72965f = new CustomSubjectInfo("", "");

        /* renamed from: d, reason: collision with root package name */
        public final String f72966d;

        /* renamed from: e, reason: collision with root package name */
        public final String f72967e;

        public CustomSubjectInfo(String name, String iconUrl) {
            kotlin.jvm.internal.o.g(name, "name");
            kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
            this.f72966d = name;
            this.f72967e = iconUrl;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CustomSubjectInfo)) {
                return false;
            }
            CustomSubjectInfo customSubjectInfo = (CustomSubjectInfo) obj;
            return kotlin.jvm.internal.o.b(this.f72966d, customSubjectInfo.f72966d) && kotlin.jvm.internal.o.b(this.f72967e, customSubjectInfo.f72967e);
        }

        public int hashCode() {
            return (this.f72966d.hashCode() * 31) + this.f72967e.hashCode();
        }

        public String toString() {
            return "CustomSubjectInfo(name=" + this.f72966d + ", iconUrl=" + this.f72967e + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            kotlin.jvm.internal.o.g(parcel, "parcel");
            parcel.writeString(this.f72966d);
            parcel.writeString(this.f72967e);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/HalfScreenConfig$HalfScreenHeaderTipsListenerProxy;", "Landroid/os/Parcelable;", "CREATOR", "com/tencent/mm/plugin/appbrand/config/n", "data-model_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes14.dex */
    public static final class HalfScreenHeaderTipsListenerProxy implements Parcelable {
        public static final n CREATOR = new n(null);

        public HalfScreenHeaderTipsListenerProxy(d2 d2Var) {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            kotlin.jvm.internal.o.g(parcel, "parcel");
            parcel.writeStrongBinder(null);
        }
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/HalfScreenConfig$ShareActionConfig;", "Landroid/os/Parcelable;", "data-model_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes.dex */
    public static final /* data */ class ShareActionConfig implements Parcelable {

        /* renamed from: d, reason: collision with root package name */
        public final boolean f72969d;

        /* renamed from: e, reason: collision with root package name */
        public final String f72970e;

        /* renamed from: f, reason: collision with root package name */
        public static final ShareActionConfig f72968f = new ShareActionConfig(false, "");
        public static final Parcelable.Creator<ShareActionConfig> CREATOR = new o();

        public ShareActionConfig(boolean z16, String token) {
            kotlin.jvm.internal.o.g(token, "token");
            this.f72969d = z16;
            this.f72970e = token;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShareActionConfig)) {
                return false;
            }
            ShareActionConfig shareActionConfig = (ShareActionConfig) obj;
            return this.f72969d == shareActionConfig.f72969d && kotlin.jvm.internal.o.b(this.f72970e, shareActionConfig.f72970e);
        }

        public int hashCode() {
            return (Boolean.hashCode(this.f72969d) * 31) + this.f72970e.hashCode();
        }

        public String toString() {
            return "ShareActionConfig(showShare=" + this.f72969d + ", token=" + this.f72970e + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            kotlin.jvm.internal.o.g(parcel, "parcel");
            parcel.writeByte(this.f72969d ? (byte) 1 : (byte) 0);
            parcel.writeString(this.f72970e);
        }
    }

    public HalfScreenConfig(boolean z16, int i16, z1 activityAnimStyle, boolean z17, BackgroundShapeConfig bgShapeConf, boolean z18, CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig, a2 capsuleType, boolean z19, boolean z26, WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener, f2 splashLoadingType, boolean z27, boolean z28, q0 loadingDarkModeStyle, boolean z29, int i17, ShareActionConfig shareActionConfig, int i18, int i19, int i26, boolean z36, boolean z37, boolean z38, e2 mode, boolean z39, CustomSubjectInfo customSubjectInfo, int i27, boolean z46, String headerIndicatorColor, boolean z47, int i28, boolean z48, boolean z49, boolean z56, boolean z57, c2 embedHost, String headerTips, WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener, boolean z58, String externalWidgetClassName, String externalWidgetData, boolean z59) {
        kotlin.jvm.internal.o.g(activityAnimStyle, "activityAnimStyle");
        kotlin.jvm.internal.o.g(bgShapeConf, "bgShapeConf");
        kotlin.jvm.internal.o.g(closeWhenClickEmptyAreaConfig, "closeWhenClickEmptyAreaConfig");
        kotlin.jvm.internal.o.g(capsuleType, "capsuleType");
        kotlin.jvm.internal.o.g(splashLoadingType, "splashLoadingType");
        kotlin.jvm.internal.o.g(loadingDarkModeStyle, "loadingDarkModeStyle");
        kotlin.jvm.internal.o.g(shareActionConfig, "shareActionConfig");
        kotlin.jvm.internal.o.g(mode, "mode");
        kotlin.jvm.internal.o.g(customSubjectInfo, "customSubjectInfo");
        kotlin.jvm.internal.o.g(headerIndicatorColor, "headerIndicatorColor");
        kotlin.jvm.internal.o.g(embedHost, "embedHost");
        kotlin.jvm.internal.o.g(headerTips, "headerTips");
        kotlin.jvm.internal.o.g(externalWidgetClassName, "externalWidgetClassName");
        kotlin.jvm.internal.o.g(externalWidgetData, "externalWidgetData");
        this.f72936d = i16;
        this.f72937e = activityAnimStyle;
        this.f72938f = z17;
        this.f72939g = bgShapeConf;
        this.f72940h = z18;
        this.f72941i = closeWhenClickEmptyAreaConfig;
        this.f72942m = capsuleType;
        this.f72943n = z19;
        this.f72944o = z26;
        this.f72945p = weAppHalfScreenStatusChangeListener;
        this.f72946q = splashLoadingType;
        this.f72947r = z27;
        this.f72948s = z28;
        this.f72949t = loadingDarkModeStyle;
        this.f72950u = z29;
        this.f72951v = i17;
        this.f72952w = shareActionConfig;
        this.f72953x = i18;
        this.f72954y = i19;
        int i29 = i26;
        this.f72955z = i29;
        this.A = z36;
        this.B = z37;
        this.C = z38;
        this.D = mode;
        this.E = z39;
        this.F = customSubjectInfo;
        this.G = i27;
        this.H = z46;
        this.I = headerIndicatorColor;
        this.f72935J = z47;
        this.K = i28;
        this.L = z48;
        this.M = z49;
        this.N = z56;
        this.P = z57;
        this.Q = embedHost;
        this.R = headerTips;
        this.S = weAppHalfScreenHeaderTipsListener;
        this.T = z58;
        this.U = externalWidgetClassName;
        this.V = externalWidgetData;
        this.W = z59;
        this.X = z16;
        this.f72955z = z39 ? -1 : i29;
        this.f72954y = z39 ? -1 : i19;
    }

    public final z1 a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return context.getResources().getConfiguration().orientation == 2 ? z1.f258425e : this.f72937e;
    }

    public final q0 b() {
        q0 q0Var = q0.f258333d;
        q0 q0Var2 = this.f72949t;
        return (q0Var2 == q0Var && this.f72940h) ? q0.f258334e : q0Var2;
    }

    public final boolean c() {
        return this.X && this.f72936d != 0;
    }

    public final boolean d() {
        if (c()) {
            if ((this.D == e2.f258155d || this.T) && this.H) {
                return true;
            }
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final k e() {
        k kVar = new k();
        kVar.f73098a = c();
        kVar.f73099b = this.f72936d;
        kVar.f73100c = this.f72953x;
        kVar.f73101d = this.f72954y;
        kVar.f73102e = this.f72955z;
        z1 activityAnimStyle = this.f72937e;
        kotlin.jvm.internal.o.g(activityAnimStyle, "activityAnimStyle");
        kVar.f73103f = activityAnimStyle;
        kVar.f73104g = this.f72938f;
        CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig = this.f72941i;
        kotlin.jvm.internal.o.g(closeWhenClickEmptyAreaConfig, "closeWhenClickEmptyAreaConfig");
        kVar.f73105h = closeWhenClickEmptyAreaConfig;
        BackgroundShapeConfig bgShapeConf = this.f72939g;
        kotlin.jvm.internal.o.g(bgShapeConf, "bgShapeConf");
        kVar.f73106i = bgShapeConf;
        kVar.f73107j = this.f72940h;
        kVar.f73105h = closeWhenClickEmptyAreaConfig;
        a2 capsuleType = this.f72942m;
        kotlin.jvm.internal.o.g(capsuleType, "capsuleType");
        kVar.f73108k = capsuleType;
        kVar.f73109l = this.f72943n;
        kVar.f73111n = this.f72944o;
        kVar.f73112o = this.f72945p;
        f2 splashLoadingType = this.f72946q;
        kotlin.jvm.internal.o.g(splashLoadingType, "splashLoadingType");
        kVar.f73113p = splashLoadingType;
        kVar.f73114q = this.f72947r;
        kVar.f73110m = this.f72948s;
        q0 loadingDarkModeStyle = this.f72949t;
        kotlin.jvm.internal.o.g(loadingDarkModeStyle, "loadingDarkModeStyle");
        kVar.f73115r = loadingDarkModeStyle;
        kVar.f73116s = this.f72950u;
        ShareActionConfig shareActionConfig = this.f72952w;
        kotlin.jvm.internal.o.g(shareActionConfig, "shareActionConfig");
        kVar.f73118u = shareActionConfig;
        kVar.f73119v = this.A;
        kVar.f73120w = this.B;
        kVar.f73121x = this.C;
        e2 mode = this.D;
        kotlin.jvm.internal.o.g(mode, "mode");
        kVar.f73122y = mode;
        kVar.f73123z = this.E;
        CustomSubjectInfo customSubjectInfo = this.F;
        kotlin.jvm.internal.o.g(customSubjectInfo, "customSubjectInfo");
        kVar.A = customSubjectInfo;
        kVar.B = this.G;
        kVar.C = this.H;
        String headerIndicatorColor = this.I;
        kotlin.jvm.internal.o.g(headerIndicatorColor, "headerIndicatorColor");
        kVar.D = headerIndicatorColor;
        kVar.E = this.f72935J;
        kVar.F = this.K;
        kVar.G = this.L;
        kVar.H = this.M;
        kVar.I = this.N;
        kVar.f73097J = this.P;
        String headerTips = this.R;
        kotlin.jvm.internal.o.g(headerTips, "headerTips");
        kVar.L = headerTips;
        kVar.M = this.S;
        kVar.N = this.T;
        String externalWidgetClassName = this.U;
        kotlin.jvm.internal.o.g(externalWidgetClassName, "externalWidgetClassName");
        kVar.O = externalWidgetClassName;
        String externalWidgetData = this.V;
        kotlin.jvm.internal.o.g(externalWidgetData, "externalWidgetData");
        kVar.P = externalWidgetData;
        kVar.Q = this.W;
        return kVar;
    }

    public String toString() {
        return "HalfScreenConfig(height=" + this.f72936d + ", activityAnimStyle=" + this.f72937e + ", closeWhenClickEmptyArea=" + this.f72938f + ", bgShapeConf=" + this.f72939g + ", forceLightMode=" + this.f72940h + ", closeWhenClickEmptyAreaConfig=" + this.f72941i + ", capsuleType=" + this.f72942m + ", supportGesture=" + this.f72943n + ", showHalfScreenCommonHeader=" + this.f72944o + ", halfScreenStatusChangeListener=" + this.f72945p + ", splashLoadingType=" + this.f72946q + ", showHalfScreenCustomHeader=" + this.f72947r + ", forbidSlidingUpGesture=" + this.f72948s + ", loadingDarkModeStyle=" + this.f72949t + ", showBgMask=" + this.f72950u + ", shareActionConfig=" + this.f72952w + ", autoFullScreenWhenTap=" + this.A + ", consumeNavigationBarHeight=" + this.C + ", enableExpandToStatusBarTop: " + this.W + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeInt(c() ? 1 : 0);
        parcel.writeInt(this.f72936d);
        parcel.writeString(this.f72937e.name());
        parcel.writeByte(this.f72938f ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f72939g, i16);
        parcel.writeByte(this.f72940h ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f72941i, i16);
        parcel.writeString(this.f72942m.name());
        parcel.writeByte(this.f72943n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f72944o ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f72945p, i16);
        parcel.writeString(this.f72946q.name());
        parcel.writeByte(this.f72947r ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f72948s ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f72949t.name());
        parcel.writeByte(this.f72950u ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f72951v);
        parcel.writeParcelable(this.f72952w, i16);
        parcel.writeInt(this.f72953x);
        parcel.writeInt(this.f72954y);
        parcel.writeInt(this.f72955z);
        parcel.writeByte(this.A ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.B ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.C ? (byte) 1 : (byte) 0);
        parcel.writeString(this.D.name());
        parcel.writeByte(this.E ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.F, i16);
        parcel.writeInt(this.G);
        parcel.writeByte(this.H ? (byte) 1 : (byte) 0);
        parcel.writeString(this.I);
        parcel.writeByte(this.f72935J ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.K);
        parcel.writeByte(this.L ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.M ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.N ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.P ? (byte) 1 : (byte) 0);
        parcel.writeString(this.Q.name());
        parcel.writeString(this.R);
        parcel.writeParcelable(this.S, i16);
        parcel.writeByte(this.T ? (byte) 1 : (byte) 0);
        parcel.writeString(this.U);
        parcel.writeString(this.V);
        parcel.writeByte(this.W ? (byte) 1 : (byte) 0);
    }

    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/config/HalfScreenConfig$BackgroundShapeConfig;", "Landroid/os/Parcelable;", "data-model_release"}, k = 1, mv = {1, 9, 0})
    /* loaded from: classes3.dex */
    public static final /* data */ class BackgroundShapeConfig implements Parcelable {

        /* renamed from: d, reason: collision with root package name */
        public final float f72957d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f72958e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f72959f;

        /* renamed from: g, reason: collision with root package name */
        public final boolean f72960g;

        /* renamed from: h, reason: collision with root package name */
        public final boolean f72961h;

        /* renamed from: i, reason: collision with root package name */
        public static final BackgroundShapeConfig f72956i = new BackgroundShapeConfig(0.0f, false, false, false, false, 31, null);
        public static final Parcelable.Creator<BackgroundShapeConfig> CREATOR = new j();

        public BackgroundShapeConfig(float f16, boolean z16, boolean z17, boolean z18, boolean z19) {
            this.f72957d = f16;
            this.f72958e = z16;
            this.f72959f = z17;
            this.f72960g = z18;
            this.f72961h = z19;
        }

        public final float[] a(int i16) {
            float[] fArr;
            boolean z16 = this.f72960g;
            boolean z17 = this.f72961h;
            boolean z18 = this.f72959f;
            boolean z19 = this.f72958e;
            float f16 = this.f72957d;
            if (i16 == 2) {
                fArr = new float[8];
                fArr[0] = z18 ? f16 : 0.0f;
                fArr[1] = z18 ? f16 : 0.0f;
                fArr[2] = z17 ? f16 : 0.0f;
                fArr[3] = z17 ? f16 : 0.0f;
                fArr[4] = z16 ? f16 : 0.0f;
                fArr[5] = z16 ? f16 : 0.0f;
                fArr[6] = z19 ? f16 : 0.0f;
                if (!z19) {
                    f16 = 0.0f;
                }
                fArr[7] = f16;
            } else {
                fArr = new float[8];
                fArr[0] = z19 ? f16 : 0.0f;
                fArr[1] = z19 ? f16 : 0.0f;
                fArr[2] = z18 ? f16 : 0.0f;
                fArr[3] = z18 ? f16 : 0.0f;
                fArr[4] = z17 ? f16 : 0.0f;
                fArr[5] = z17 ? f16 : 0.0f;
                fArr[6] = z16 ? f16 : 0.0f;
                if (!z16) {
                    f16 = 0.0f;
                }
                fArr[7] = f16;
            }
            return fArr;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BackgroundShapeConfig)) {
                return false;
            }
            BackgroundShapeConfig backgroundShapeConfig = (BackgroundShapeConfig) obj;
            return Float.compare(this.f72957d, backgroundShapeConfig.f72957d) == 0 && this.f72958e == backgroundShapeConfig.f72958e && this.f72959f == backgroundShapeConfig.f72959f && this.f72960g == backgroundShapeConfig.f72960g && this.f72961h == backgroundShapeConfig.f72961h;
        }

        public int hashCode() {
            return (((((((Float.hashCode(this.f72957d) * 31) + Boolean.hashCode(this.f72958e)) * 31) + Boolean.hashCode(this.f72959f)) * 31) + Boolean.hashCode(this.f72960g)) * 31) + Boolean.hashCode(this.f72961h);
        }

        public String toString() {
            return "BackgroundShapeConfig(cornerRadius=" + this.f72957d + ", topLeft=" + this.f72958e + ", topRight=" + this.f72959f + ", bottomLeft=" + this.f72960g + ", bottomRight=" + this.f72961h + ')';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            kotlin.jvm.internal.o.g(parcel, "parcel");
            parcel.writeFloat(this.f72957d);
            parcel.writeByte(this.f72958e ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f72959f ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f72960g ? (byte) 1 : (byte) 0);
            parcel.writeByte(this.f72961h ? (byte) 1 : (byte) 0);
        }

        public /* synthetic */ BackgroundShapeConfig(float f16, boolean z16, boolean z17, boolean z18, boolean z19, int i16, kotlin.jvm.internal.i iVar) {
            this((i16 & 1) != 0 ? 0.0f : f16, (i16 & 2) != 0 ? false : z16, (i16 & 4) != 0 ? false : z17, (i16 & 8) != 0 ? false : z18, (i16 & 16) == 0 ? z19 : false);
        }
    }

    public /* synthetic */ HalfScreenConfig(boolean z16, int i16, z1 z1Var, boolean z17, BackgroundShapeConfig backgroundShapeConfig, boolean z18, CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig, a2 a2Var, boolean z19, boolean z26, WeAppHalfScreenStatusChangeListener weAppHalfScreenStatusChangeListener, f2 f2Var, boolean z27, boolean z28, q0 q0Var, boolean z29, int i17, ShareActionConfig shareActionConfig, int i18, int i19, int i26, boolean z36, boolean z37, boolean z38, e2 e2Var, boolean z39, CustomSubjectInfo customSubjectInfo, int i27, boolean z46, String str, boolean z47, int i28, boolean z48, boolean z49, boolean z56, boolean z57, c2 c2Var, String str2, WeAppHalfScreenHeaderTipsListener weAppHalfScreenHeaderTipsListener, boolean z58, String str3, String str4, boolean z59, int i29, int i36, kotlin.jvm.internal.i iVar) {
        this(z16, (i29 & 2) != 0 ? -1 : i16, (i29 & 4) != 0 ? z1.f258424d : z1Var, (i29 & 8) != 0 ? false : z17, (i29 & 16) != 0 ? BackgroundShapeConfig.f72956i : backgroundShapeConfig, (i29 & 32) != 0 ? false : z18, (i29 & 64) != 0 ? CloseWhenClickEmptyAreaConfig.f72962f : closeWhenClickEmptyAreaConfig, (i29 & 128) != 0 ? a2.f258100d : a2Var, (i29 & 256) != 0 ? false : z19, (i29 & 512) != 0 ? false : z26, (i29 & 1024) != 0 ? null : weAppHalfScreenStatusChangeListener, (i29 & 2048) != 0 ? f2.f258170e : f2Var, (i29 & 4096) != 0 ? false : z27, (i29 & 8192) != 0 ? false : z28, (i29 & 16384) != 0 ? q0.f258333d : q0Var, (i29 & 32768) != 0 ? false : z29, (i29 & 65536) != 0 ? Z : i17, (i29 & 131072) != 0 ? ShareActionConfig.f72968f : shareActionConfig, (i29 & 262144) != 0 ? -1 : i18, (i29 & 524288) != 0 ? -2 : i19, (i29 & 1048576) == 0 ? i26 : -2, (i29 & 2097152) != 0 ? true : z36, (i29 & 4194304) != 0 ? true : z37, (i29 & 8388608) != 0 ? true : z38, (i29 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? e2.f258155d : e2Var, (i29 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? false : z39, (i29 & 67108864) != 0 ? CustomSubjectInfo.f72965f : customSubjectInfo, (i29 & 134217728) != 0 ? -1 : i27, (i29 & 268435456) != 0 ? false : z46, (i29 & 536870912) != 0 ? "#FFFFFF" : str, (i29 & 1073741824) != 0 ? false : z47, (i29 & Integer.MIN_VALUE) != 0 ? -1 : i28, (i36 & 1) == 0 ? z48 : true, (i36 & 2) != 0 ? false : z49, (i36 & 4) != 0 ? false : z56, (i36 & 8) != 0 ? false : z57, (i36 & 16) != 0 ? c2.f258132e : c2Var, (i36 & 32) != 0 ? "" : str2, (i36 & 64) != 0 ? null : weAppHalfScreenHeaderTipsListener, (i36 & 128) != 0 ? false : z58, (i36 & 256) != 0 ? "" : str3, (i36 & 512) == 0 ? str4 : "", (i36 & 1024) != 0 ? false : z59);
    }
}
