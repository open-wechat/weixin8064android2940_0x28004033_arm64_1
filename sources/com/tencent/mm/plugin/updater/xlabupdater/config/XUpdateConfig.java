package com.tencent.mm.plugin.updater.xlabupdater.config;

import android.os.Parcel;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import qa4.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u0000 \u00022\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/updater/xlabupdater/config/XUpdateConfig;", "Lcom/tencent/mm/plugin/updater/xlabupdater/config/BaseDownloadConfig;", "CREATOR", "qa4/b", "plugin-updater_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public class XUpdateConfig extends BaseDownloadConfig {
    public static final b CREATOR = new b(null);

    /* renamed from: f, reason: collision with root package name */
    public final String f165450f;

    /* renamed from: g, reason: collision with root package name */
    public final String f165451g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XUpdateConfig(Parcel parcel) {
        super(parcel);
        o.g(parcel, "parcel");
        this.f165450f = "";
        this.f165451g = "";
        String string = parcel.readString();
        this.f165450f = string == null ? "" : string;
        String string2 = parcel.readString();
        this.f165451g = string2 != null ? string2 : "";
    }

    @Override // com.tencent.mm.plugin.updater.xlabupdater.config.BaseDownloadConfig, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        o.g(parcel, "parcel");
        super.writeToParcel(parcel, i16);
        parcel.writeString(this.f165450f);
        parcel.writeString(this.f165451g);
    }
}
