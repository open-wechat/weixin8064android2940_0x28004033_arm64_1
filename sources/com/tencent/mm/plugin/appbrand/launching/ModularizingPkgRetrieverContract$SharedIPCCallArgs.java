package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;
import com.tencent.mm.plugin.appbrand.report.quality.QualitySession;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"com/tencent/mm/plugin/appbrand/launching/ModularizingPkgRetrieverContract$SharedIPCCallArgs", "Landroid/os/Parcelable;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public abstract class ModularizingPkgRetrieverContract$SharedIPCCallArgs implements Parcelable {

    /* renamed from: d */
    public final String f79580d;

    /* renamed from: e */
    public final int f79581e;

    /* renamed from: f */
    public final int f79582f;

    /* renamed from: g */
    public final WxaAttributes$WxaVersionInfo f79583g;

    /* renamed from: h */
    public final boolean f79584h;

    /* renamed from: i */
    public final boolean f79585i;

    /* renamed from: m */
    public final boolean f79586m;

    /* renamed from: n */
    public final ICommLibReader f79587n;

    /* renamed from: o */
    public final Map f79588o;

    /* renamed from: p */
    public final QualitySession f79589p;

    /* renamed from: q */
    public final boolean f79590q;

    /* renamed from: r */
    public final boolean f79591r;

    public ModularizingPkgRetrieverContract$SharedIPCCallArgs(String appId, int i16, int i17, WxaAttributes$WxaVersionInfo wxaVersionInfo, boolean z16, boolean z17, boolean z18, ICommLibReader acceptedLibReader, Map map, QualitySession reportQualitySession, boolean z19, boolean z26) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(wxaVersionInfo, "wxaVersionInfo");
        kotlin.jvm.internal.o.g(acceptedLibReader, "acceptedLibReader");
        kotlin.jvm.internal.o.g(reportQualitySession, "reportQualitySession");
        this.f79580d = appId;
        this.f79581e = i16;
        this.f79582f = i17;
        this.f79583g = wxaVersionInfo;
        this.f79584h = z16;
        this.f79585i = z17;
        this.f79586m = z18;
        this.f79587n = acceptedLibReader;
        this.f79588o = map;
        this.f79589p = reportQualitySession;
        this.f79590q = z19;
        this.f79591r = z26;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        kotlin.jvm.internal.o.g(dest, "dest");
        dest.writeString(this.f79580d);
        dest.writeInt(this.f79581e);
        dest.writeInt(this.f79582f);
        dest.writeParcelable(this.f79583g, 0);
        dest.writeByte(this.f79584h ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f79585i ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f79586m ? (byte) 1 : (byte) 0);
        com.tencent.mm.plugin.appbrand.appstorage.r1.b(this.f79587n, dest, i16);
        dest.writeMap(this.f79588o);
        dest.writeParcelable(this.f79589p, 0);
        dest.writeByte(this.f79590q ? (byte) 1 : (byte) 0);
        dest.writeByte(this.f79591r ? (byte) 1 : (byte) 0);
    }

    public ModularizingPkgRetrieverContract$SharedIPCCallArgs(Parcel source) {
        kotlin.jvm.internal.o.g(source, "source");
        String string = source.readString();
        kotlin.jvm.internal.o.d(string);
        int i16 = source.readInt();
        int i17 = source.readInt();
        Parcelable parcelable = source.readParcelable(WxaAttributes$WxaVersionInfo.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable);
        WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo = (WxaAttributes$WxaVersionInfo) parcelable;
        boolean z16 = source.readByte() > 0;
        boolean z17 = source.readByte() > 0;
        boolean z18 = source.readByte() > 0;
        ICommLibReader iCommLibReaderA = com.tencent.mm.plugin.appbrand.appstorage.r1.a(source);
        kotlin.jvm.internal.o.f(iCommLibReaderA, "readFromParcel(...)");
        HashMap map = new HashMap();
        source.readMap(map, null);
        Parcelable parcelable2 = source.readParcelable(QualitySession.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable2);
        this(string, i16, i17, wxaAttributes$WxaVersionInfo, z16, z17, z18, iCommLibReaderA, map, (QualitySession) parcelable2, source.readByte() > 0, source.readByte() > 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x004e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ModularizingPkgRetrieverContract$SharedIPCCallArgs(com.tencent.mm.plugin.appbrand.AppBrandRuntime r15) {
        /*
            r14 = this;
            java.lang.String r0 = "rt"
            kotlin.jvm.internal.o.g(r15, r0)
            java.lang.String r2 = r15.f70470m
            java.lang.String r0 = "getAppId(...)"
            kotlin.jvm.internal.o.f(r2, r0)
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r0 = r15.a0()
            java.lang.String r1 = "null cannot be cast to non-null type com.tencent.luggage.sdk.config.AppBrandInitConfigLU"
            kotlin.jvm.internal.o.e(r0, r1)
            com.tencent.luggage.sdk.config.AppBrandInitConfigLU r0 = (com.tencent.luggage.sdk.config.AppBrandInitConfigLU) r0
            int r3 = r0.L
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r0 = r15.f70472o
            int r4 = r0.f72851g
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig r0 = r15.a0()
            kotlin.jvm.internal.o.e(r0, r1)
            com.tencent.luggage.sdk.config.AppBrandInitConfigLU r0 = (com.tencent.luggage.sdk.config.AppBrandInitConfigLU) r0
            com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo r5 = r0.N
            java.lang.String r0 = "wxaVersionInfo"
            kotlin.jvm.internal.o.f(r5, r0)
            boolean r6 = com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible.isGame(r15)
            h21.o0 r0 = r15.i0()
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo r0 = r0.f258277r
            com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap r0 = r0.f71041i
            r1 = 1
            r7 = 0
            if (r0 == 0) goto L4e
            android.util.ArrayMap r0 = r0.f71043d
            int r0 = r0.size()
            if (r0 > 0) goto L48
            r0 = r1
            goto L49
        L48:
            r0 = r7
        L49:
            r0 = r0 ^ r1
            if (r0 != r1) goto L4e
            r0 = r1
            goto L4f
        L4e:
            r0 = r7
        L4f:
            r8 = r15
            com.tencent.mm.plugin.appbrand.k6 r8 = (com.tencent.mm.plugin.appbrand.k6) r8
            boolean r9 = r8.N1()
            com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader r10 = r8.l2(r7)
            kotlin.jvm.internal.o.d(r10)
            java.util.HashMap r11 = new java.util.HashMap
            r11.<init>()
            com.tencent.mm.plugin.appbrand.appcache.a4 r15 = com.tencent.mm.plugin.appbrand.appcache.u9.o(r15, r7)
            boolean r12 = r15 instanceof com.tencent.mm.plugin.appbrand.appcache.u9
            r13 = 0
            if (r12 == 0) goto L6e
            com.tencent.mm.plugin.appbrand.appcache.u9 r15 = (com.tencent.mm.plugin.appbrand.appcache.u9) r15
            goto L6f
        L6e:
            r15 = r13
        L6f:
            if (r15 == 0) goto L74
            com.tencent.mm.plugin.appbrand.appcache.y3 r15 = r15.f71590a
            goto L75
        L74:
            r15 = r13
        L75:
            boolean r12 = r15 instanceof com.tencent.mm.plugin.appbrand.appcache.jb
            if (r12 == 0) goto L7c
            com.tencent.mm.plugin.appbrand.appcache.jb r15 = (com.tencent.mm.plugin.appbrand.appcache.jb) r15
            goto L7d
        L7c:
            r15 = r13
        L7d:
            if (r15 == 0) goto La7
            com.tencent.mm.plugin.appbrand.appcache.WxaPkgWrappingInfo r15 = r15.f71225c
            com.tencent.mm.plugin.appbrand.appcache.WxaRuntimeModulePluginListMap r15 = r15.f71041i
            if (r15 == 0) goto L89
            java.util.List r13 = r15.c()
        L89:
            if (r13 == 0) goto La7
            java.util.Iterator r15 = r13.iterator()
        L8f:
            boolean r12 = r15.hasNext()
            if (r12 == 0) goto La7
            java.lang.Object r12 = r15.next()
            com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo r12 = (com.tencent.mm.plugin.appbrand.appcache.WxaPluginPkgInfo) r12
            java.lang.String r13 = r12.provider
            int r12 = r12.version
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r11.put(r13, r12)
            goto L8f
        La7:
            com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC r15 = r8.a0()
            com.tencent.mm.plugin.appbrand.report.quality.QualitySession r15 = r15.f72862a2
            kotlin.jvm.internal.o.d(r15)
            boolean r12 = r8.x1()
            v55.x0 r8 = r8.U1
            java.lang.Object r8 = r8.b()
            com.tencent.mm.plugin.appbrand.id r8 = (com.tencent.mm.plugin.appbrand.id) r8
            boolean r13 = r8.f73931b
            if (r13 == 0) goto Lc6
            boolean r8 = r8.f73932c
            if (r8 != 0) goto Lc6
            r13 = r1
            goto Lc7
        Lc6:
            r13 = r7
        Lc7:
            r1 = r14
            r7 = r0
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r15
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.ModularizingPkgRetrieverContract$SharedIPCCallArgs.<init>(com.tencent.mm.plugin.appbrand.AppBrandRuntime):void");
    }
}
