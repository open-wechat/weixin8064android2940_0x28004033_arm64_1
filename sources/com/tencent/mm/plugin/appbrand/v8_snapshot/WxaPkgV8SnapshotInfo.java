package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.Parcel;
import android.os.Parcelable;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.vfs.r6;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONArray;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/v8_snapshot/WxaPkgV8SnapshotInfo;", "Landroid/os/Parcelable;", "com/tencent/mm/plugin/appbrand/v8_snapshot/o3", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final /* data */ class WxaPkgV8SnapshotInfo implements Parcelable {

    /* renamed from: d */
    public final int f85416d;

    /* renamed from: e */
    public final String f85417e;

    /* renamed from: f */
    public final String f85418f;

    /* renamed from: g */
    public final int f85419g;

    /* renamed from: h */
    public final l3 f85420h;

    /* renamed from: i */
    public final String f85421i;

    /* renamed from: m */
    public final long f85422m;

    /* renamed from: n */
    public final long f85423n;

    /* renamed from: o */
    public final String f85424o;

    /* renamed from: p */
    public final JSONObject f85425p;

    /* renamed from: q */
    public final boolean f85426q;

    /* renamed from: r */
    public final String f85427r;

    /* renamed from: s */
    public final int f85428s;

    /* renamed from: t */
    public final int f85429t;

    /* renamed from: u */
    public final int f85430u;

    /* renamed from: v */
    public static final o3 f85413v = new o3(null);
    public static final Parcelable.Creator<WxaPkgV8SnapshotInfo> CREATOR = new p3();

    /* renamed from: w */
    public static final oh5.g f85414w = oh5.h.a(m3.f85539d);

    /* renamed from: x */
    public static final oh5.g f85415x = oh5.h.a(n3.f85545d);

    public WxaPkgV8SnapshotInfo(int i16, String wxaPkgMd5, String wxaPkgPath, int i17, l3 snapshotCategory, String snapshotPath, long j16, long j17, String snapshotBaseConfig, JSONObject snapshotMetaInfo, boolean z16, String snapshotNodeConfig, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(wxaPkgMd5, "wxaPkgMd5");
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        kotlin.jvm.internal.o.g(snapshotCategory, "snapshotCategory");
        kotlin.jvm.internal.o.g(snapshotPath, "snapshotPath");
        kotlin.jvm.internal.o.g(snapshotBaseConfig, "snapshotBaseConfig");
        kotlin.jvm.internal.o.g(snapshotMetaInfo, "snapshotMetaInfo");
        kotlin.jvm.internal.o.g(snapshotNodeConfig, "snapshotNodeConfig");
        this.f85416d = i16;
        this.f85417e = wxaPkgMd5;
        this.f85418f = wxaPkgPath;
        this.f85419g = i17;
        this.f85420h = snapshotCategory;
        this.f85421i = snapshotPath;
        this.f85422m = j16;
        this.f85423n = j17;
        this.f85424o = snapshotBaseConfig;
        this.f85425p = snapshotMetaInfo;
        this.f85426q = z16;
        this.f85427r = snapshotNodeConfig;
        this.f85428s = i18;
        this.f85429t = i19;
        this.f85430u = i26;
    }

    public static WxaPkgV8SnapshotInfo b(WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo, int i16, String str, String str2, int i17, l3 l3Var, String str3, long j16, long j17, String str4, JSONObject jSONObject, boolean z16, String str5, int i18, int i19, int i26, int i27, Object obj) {
        int i28 = (i27 & 1) != 0 ? wxaPkgV8SnapshotInfo.f85416d : i16;
        String wxaPkgMd5 = (i27 & 2) != 0 ? wxaPkgV8SnapshotInfo.f85417e : str;
        String wxaPkgPath = (i27 & 4) != 0 ? wxaPkgV8SnapshotInfo.f85418f : str2;
        int i29 = (i27 & 8) != 0 ? wxaPkgV8SnapshotInfo.f85419g : i17;
        l3 snapshotCategory = (i27 & 16) != 0 ? wxaPkgV8SnapshotInfo.f85420h : l3Var;
        String snapshotPath = (i27 & 32) != 0 ? wxaPkgV8SnapshotInfo.f85421i : str3;
        long j18 = (i27 & 64) != 0 ? wxaPkgV8SnapshotInfo.f85422m : j16;
        long j19 = (i27 & 128) != 0 ? wxaPkgV8SnapshotInfo.f85423n : j17;
        String snapshotBaseConfig = (i27 & 256) != 0 ? wxaPkgV8SnapshotInfo.f85424o : str4;
        JSONObject snapshotMetaInfo = (i27 & 512) != 0 ? wxaPkgV8SnapshotInfo.f85425p : jSONObject;
        boolean z17 = (i27 & 1024) != 0 ? wxaPkgV8SnapshotInfo.f85426q : z16;
        String snapshotNodeConfig = (i27 & 2048) != 0 ? wxaPkgV8SnapshotInfo.f85427r : str5;
        boolean z18 = z17;
        int i36 = (i27 & 4096) != 0 ? wxaPkgV8SnapshotInfo.f85428s : i18;
        int i37 = (i27 & 8192) != 0 ? wxaPkgV8SnapshotInfo.f85429t : i19;
        int i38 = (i27 & 16384) != 0 ? wxaPkgV8SnapshotInfo.f85430u : i26;
        wxaPkgV8SnapshotInfo.getClass();
        kotlin.jvm.internal.o.g(wxaPkgMd5, "wxaPkgMd5");
        kotlin.jvm.internal.o.g(wxaPkgPath, "wxaPkgPath");
        kotlin.jvm.internal.o.g(snapshotCategory, "snapshotCategory");
        kotlin.jvm.internal.o.g(snapshotPath, "snapshotPath");
        kotlin.jvm.internal.o.g(snapshotBaseConfig, "snapshotBaseConfig");
        kotlin.jvm.internal.o.g(snapshotMetaInfo, "snapshotMetaInfo");
        kotlin.jvm.internal.o.g(snapshotNodeConfig, "snapshotNodeConfig");
        return new WxaPkgV8SnapshotInfo(i28, wxaPkgMd5, wxaPkgPath, i29, snapshotCategory, snapshotPath, j18, j19, snapshotBaseConfig, snapshotMetaInfo, z18, snapshotNodeConfig, i36, i37, i38);
    }

    public final boolean a(ICommLibReader commLibReader, boolean z16) {
        boolean z17;
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        if (!z16 && (z17 = this.f85426q)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfo", "canUse, enableNodeSnapshot: %b, isNodeSnapshot: %b", Boolean.valueOf(z16), Boolean.valueOf(z17));
            return false;
        }
        if (g()) {
            j3.f85495a.s(commLibReader, this.f85420h, this.f85429t, this.f85430u, true, false);
            return false;
        }
        if (f()) {
            j3.f85495a.s(commLibReader, this.f85420h, this.f85429t, this.f85430u, false, false);
            return false;
        }
        if (this.f85421i.length() == 0) {
            return false;
        }
        if (!e()) {
            return true;
        }
        j3.f85495a.s(commLibReader, this.f85420h, this.f85429t, this.f85430u, false, true);
        return false;
    }

    public final int c() {
        o3 o3Var = f85413v;
        String contextName = o3Var.b(this.f85420h);
        kotlin.jvm.internal.o.g(contextName, "contextName");
        int i16 = CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX;
        JSONObject jSONObject = this.f85425p;
        int iOptInt = jSONObject.optInt(contextName, i16);
        if (CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX != iOptInt) {
            return iOptInt;
        }
        String contextName2 = o3Var.b(l3.f85525i);
        kotlin.jvm.internal.o.g(contextName2, "contextName");
        return jSONObject.optInt(contextName2, CreateSnapshotResult.Success.INVALID_CONTEXT_INDEX);
    }

    public final boolean d(ICommLibReader commLibReader) {
        String strUc;
        Object objM311constructorimpl;
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        l3 l3Var = l3.f85525i;
        l3 l3Var2 = this.f85420h;
        if (l3Var == l3Var2 || (strUc = commLibReader.Uc("snapshotConfig")) == null) {
            return false;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            JSONArray jSONArrayOptJSONArray = new JSONObject(strUc).optJSONArray(f85413v.b(l3Var2));
            objM311constructorimpl = Result.m311constructorimpl(Boolean.valueOf((jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0) > 0));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        Boolean bool = (Boolean) objM311constructorimpl;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final boolean e() {
        r6 r6Var = new r6(this.f85421i);
        if (r6Var.m() && this.f85423n == r6Var.z() && this.f85422m == r6Var.y()) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfo", "isSnapshotBad, maybe snapshot is bad", null);
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WxaPkgV8SnapshotInfo)) {
            return false;
        }
        WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = (WxaPkgV8SnapshotInfo) obj;
        return this.f85416d == wxaPkgV8SnapshotInfo.f85416d && kotlin.jvm.internal.o.b(this.f85417e, wxaPkgV8SnapshotInfo.f85417e) && kotlin.jvm.internal.o.b(this.f85418f, wxaPkgV8SnapshotInfo.f85418f) && this.f85419g == wxaPkgV8SnapshotInfo.f85419g && this.f85420h == wxaPkgV8SnapshotInfo.f85420h && kotlin.jvm.internal.o.b(this.f85421i, wxaPkgV8SnapshotInfo.f85421i) && this.f85422m == wxaPkgV8SnapshotInfo.f85422m && this.f85423n == wxaPkgV8SnapshotInfo.f85423n && kotlin.jvm.internal.o.b(this.f85424o, wxaPkgV8SnapshotInfo.f85424o) && kotlin.jvm.internal.o.b(this.f85425p, wxaPkgV8SnapshotInfo.f85425p) && this.f85426q == wxaPkgV8SnapshotInfo.f85426q && kotlin.jvm.internal.o.b(this.f85427r, wxaPkgV8SnapshotInfo.f85427r) && this.f85428s == wxaPkgV8SnapshotInfo.f85428s && this.f85429t == wxaPkgV8SnapshotInfo.f85429t && this.f85430u == wxaPkgV8SnapshotInfo.f85430u;
    }

    public final boolean f() {
        k2 k2Var = k2.f85501a;
        if (!k2Var.b()) {
            k2Var.getClass();
            int i16 = k2.f85517q;
            int i17 = this.f85429t;
            if (i16 <= i17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfo", "isSnapshotConsumeException, reach use snapshot exception count threshold, consumingSnapshotCount: " + i17, null);
                return true;
            }
        }
        if (!k2Var.b()) {
            k2Var.getClass();
            int i18 = k2.f85518r;
            int i19 = this.f85430u;
            if (i18 <= i19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfo", "canUse, reach use recover count threshold, recoverCount: " + i19, null);
            }
        }
        return false;
    }

    public final boolean g() {
        oh5.g gVar = f85414w;
        String str = (String) ((oh5.n) gVar).getValue();
        String str2 = this.f85424o;
        if (!kotlin.jvm.internal.o.b(str2, str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfo", "isSnapshotEnvChange, snapshotBaseConfig: " + str2 + ", curSnapshotBaseConfig: " + ((String) ((oh5.n) gVar).getValue()), null);
            return true;
        }
        if (!this.f85426q) {
            return false;
        }
        oh5.g gVar2 = f85415x;
        String str3 = (String) ((oh5.n) gVar2).getValue();
        String str4 = this.f85427r;
        if (kotlin.jvm.internal.o.b(str4, str3)) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaPkgV8SnapshotInfo", "isSnapshotEnvChange, isNodeSnapshot, snapshotNodeConfig: " + str4 + ", curSnapshotNodeFlag: " + ((String) ((oh5.n) gVar2).getValue()), null);
        return true;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((Integer.hashCode(this.f85416d) * 31) + this.f85417e.hashCode()) * 31) + this.f85418f.hashCode()) * 31) + Integer.hashCode(this.f85419g)) * 31) + this.f85420h.hashCode()) * 31) + this.f85421i.hashCode()) * 31) + Long.hashCode(this.f85422m)) * 31) + Long.hashCode(this.f85423n)) * 31) + this.f85424o.hashCode()) * 31) + this.f85425p.hashCode()) * 31) + Boolean.hashCode(this.f85426q)) * 31) + this.f85427r.hashCode()) * 31) + Integer.hashCode(this.f85428s)) * 31) + Integer.hashCode(this.f85429t)) * 31) + Integer.hashCode(this.f85430u);
    }

    public String toString() {
        return "WxaPkgV8SnapshotInfo(arch=" + this.f85416d + ", wxaPkgMd5=" + this.f85417e + ", wxaPkgPath=" + this.f85418f + ", wxaPkgVersion=" + this.f85419g + ", snapshotCategory=" + this.f85420h + ", snapshotPath=" + this.f85421i + ", snapshotLastModified=" + this.f85422m + ", snapshotLength=" + this.f85423n + ", snapshotBaseConfig=" + this.f85424o + ", snapshotMetaInfo=" + this.f85425p + ", isNodeSnapshot=" + this.f85426q + ", snapshotNodeConfig=" + this.f85427r + ", producingSnapshotCount=" + this.f85428s + ", consumingSnapshotCount=" + this.f85429t + ", recoverCount=" + this.f85430u + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i16) {
        kotlin.jvm.internal.o.g(out, "out");
        out.writeInt(this.f85416d);
        out.writeString(this.f85417e);
        out.writeString(this.f85418f);
        out.writeInt(this.f85419g);
        l3 l3Var = this.f85420h;
        out.writeString(l3Var != null ? l3Var.f85527d : null);
        out.writeString(this.f85421i);
        out.writeLong(this.f85422m);
        out.writeLong(this.f85423n);
        out.writeString(this.f85424o);
        JSONObject jSONObject = this.f85425p;
        kotlin.jvm.internal.o.g(jSONObject, "<this>");
        out.writeString(jSONObject.toString());
        out.writeInt(this.f85426q ? 1 : 0);
        out.writeString(this.f85427r);
        out.writeInt(this.f85428s);
        out.writeInt(this.f85429t);
        out.writeInt(this.f85430u);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public WxaPkgV8SnapshotInfo(int i16, String str, String str2, int i17, l3 l3Var, String str3, long j16, long j17, String str4, JSONObject jSONObject, boolean z16, String str5, int i18, int i19, int i26, int i27, kotlin.jvm.internal.i iVar) {
        int i28;
        if ((i27 & 1) != 0) {
            int i29 = s3.f85572d;
            i28 = s3.f85572d;
        } else {
            i28 = i16;
        }
        this(i28, str, str2, i17, l3Var, (i27 & 32) != 0 ? "" : str3, (i27 & 64) != 0 ? 0L : j16, (i27 & 128) != 0 ? 0L : j17, (i27 & 256) != 0 ? "{}" : str4, (i27 & 512) != 0 ? new JSONObject() : jSONObject, (i27 & 1024) != 0 ? false : z16, (i27 & 2048) != 0 ? "{}" : str5, (i27 & 4096) != 0 ? 0 : i18, (i27 & 8192) != 0 ? 0 : i19, (i27 & 16384) != 0 ? 0 : i26);
    }
}
