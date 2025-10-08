package com.tencent.mm.plugin.gamelive;

import android.os.Parcel;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import qw2.q;
import qw2.u;

@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u0000 12\u00020\u0001:\u00012BS\u0012\u0006\u0010\u0011\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0007\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0007\u0012\b\b\u0002\u0010\"\u001a\u00020\f\u0012\b\b\u0002\u0010%\u001a\u00020\f\u0012\b\b\u0002\u0010'\u001a\u00020\u0007\u0012\b\b\u0002\u0010-\u001a\u00020(\u00a2\u0006\u0004\b.\u0010/B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b.\u00100J\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u0017\u0010\u0011\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0018\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015\"\u0004\b\u001a\u0010\u0017R\"\u0010\u001d\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\r\u0010\u0015\"\u0004\b\u001c\u0010\u0017R\"\u0010\"\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001e\u0010\u000e\u001a\u0004\b\u001f\u0010\u0010\"\u0004\b \u0010!R\"\u0010%\u001a\u00020\f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b#\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b$\u0010!R\"\u0010'\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\u0013\u001a\u0004\b&\u0010\u0015\"\u0004\b#\u0010\u0017R\"\u0010-\u001a\u00020(8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010)\u001a\u0004\b*\u0010+\"\u0004\b\u001e\u0010,\u00a8\u00063"}, d2 = {"com/tencent/mm/plugin/gamelive/GameLiveAppbrandProcessService$EnterFinderLiveRequest", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lqw2/u;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "describeContents", "", "d", "Ljava/lang/String;", "Y", "()Ljava/lang/String;", "appid", "e", "I", "f", "()I", "o", "(I)V", "versionType", "a", "g", "action", "l", "param", "h", "getPath", "m", "(Ljava/lang/String;)V", ConstantsKinda.INTENT_LITEAPP_PATH, "i", "n", "reportInfo", "c", "entranceType", "", "J", "b", "()J", "(J)V", "entranceId", "<init>", "(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;IJ)V", "(Landroid/os/Parcel;)V", "CREATOR", "qw2/q", "plugin-gamelive_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class GameLiveAppbrandProcessService$EnterFinderLiveRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final q CREATOR = new q(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String appid;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private int versionType;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private int action;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private int param;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    private String path;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    private String reportInfo;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    private int entranceType;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    private long entranceId;

    public /* synthetic */ GameLiveAppbrandProcessService$EnterFinderLiveRequest(String str, int i16, int i17, int i18, String str2, String str3, int i19, long j16, int i26, i iVar) {
        this(str, (i26 & 2) != 0 ? 0 : i16, i17, (i26 & 8) != 0 ? 1 : i18, (i26 & 16) != 0 ? "" : str2, (i26 & 32) != 0 ? "" : str3, (i26 & 64) != 0 ? 0 : i19, (i26 & 128) != 0 ? 0L : j16);
    }

    /* renamed from: Y, reason: from getter */
    public final String getAppid() {
        return this.appid;
    }

    /* renamed from: a, reason: from getter */
    public final int getAction() {
        return this.action;
    }

    /* renamed from: b, reason: from getter */
    public final long getEntranceId() {
        return this.entranceId;
    }

    /* renamed from: c, reason: from getter */
    public final int getEntranceType() {
        return this.entranceType;
    }

    /* renamed from: d, reason: from getter */
    public final int getParam() {
        return this.param;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e, reason: from getter */
    public final String getReportInfo() {
        return this.reportInfo;
    }

    /* renamed from: f, reason: from getter */
    public final int getVersionType() {
        return this.versionType;
    }

    public final void g(int i16) {
        this.action = i16;
    }

    public final String getPath() {
        return this.path;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<u> getTaskClass() {
        return u.class;
    }

    public final void h(long j16) {
        this.entranceId = j16;
    }

    public final void i(int i16) {
        this.entranceType = i16;
    }

    public final void l(int i16) {
        this.param = i16;
    }

    public final void m(String str) {
        o.g(str, "<set-?>");
        this.path = str;
    }

    public final void n(String str) {
        o.g(str, "<set-?>");
        this.reportInfo = str;
    }

    public final void o(int i16) {
        this.versionType = i16;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        parcel.writeString(this.appid);
        parcel.writeInt(this.versionType);
        parcel.writeInt(this.action);
        parcel.writeInt(this.param);
        parcel.writeString(this.path);
        parcel.writeString(this.reportInfo);
        parcel.writeInt(this.entranceType);
        parcel.writeLong(this.entranceId);
    }

    public GameLiveAppbrandProcessService$EnterFinderLiveRequest(String appid, int i16, int i17, int i18, String path, String reportInfo, int i19, long j16) {
        o.g(appid, "appid");
        o.g(path, "path");
        o.g(reportInfo, "reportInfo");
        this.appid = appid;
        this.versionType = i16;
        this.action = i17;
        this.param = i18;
        this.path = path;
        this.reportInfo = reportInfo;
        this.entranceType = i19;
        this.entranceId = j16;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameLiveAppbrandProcessService$EnterFinderLiveRequest(Parcel parcel) {
        o.g(parcel, "parcel");
        String string = parcel.readString();
        String str = string == null ? "" : string;
        int i16 = parcel.readInt();
        int i17 = parcel.readInt();
        int i18 = parcel.readInt();
        String string2 = parcel.readString();
        String str2 = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this(str, i16, i17, i18, str2, string3 == null ? "" : string3, parcel.readInt(), parcel.readLong());
    }
}
