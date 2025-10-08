package com.tencent.mm.plugin.handoff.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.wcdb.FileUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nx2.l;
import nx2.m;
import oa.b;

@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017BY\b\u0017\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\u0006\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002\u0012\b\b\u0002\u0010\r\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u00a2\u0006\u0004\b\u0010\u0010\u0011B\t\b\u0016\u00a2\u0006\u0004\b\u0010\u0010\u0012B\u0011\b\u0016\u0012\u0006\u0010\u0014\u001a\u00020\u0013\u00a2\u0006\u0004\b\u0010\u0010\u0015J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/handoff/model/HandOffMG;", "Lcom/tencent/mm/plugin/handoff/model/HandOffMP;", "", "getDataType", "Lcom/tencent/mm/plugin/handoff/model/HandOff;", "copy", "", "icon", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "appID", "appEntryPage", "appUserName", "handOffType", "from", "to", "key", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()V", "Landroid/os/Parcel;", b.SOURCE, "(Landroid/os/Parcel;)V", "Companion", "nx2/m", "api-handoff_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class HandOffMG extends HandOffMP {
    public static final m Companion = new m(null);
    public static final Parcelable.Creator<HandOffMG> CREATOR = new l();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffMG(String icon, String title, String appID, String appEntryPage, String appUserName) {
        this(icon, title, appID, appEntryPage, appUserName, 0, null, null, null, 480, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(appID, "appID");
        o.g(appEntryPage, "appEntryPage");
        o.g(appUserName, "appUserName");
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOffMP, com.tencent.mm.plugin.handoff.model.HandOff
    public HandOff copy() {
        HandOffMG handOffMG = new HandOffMG(getIcon(), getTitle(), getAppID(), getAppEntryPage(), getAppUserName(), getHandOffType(), getFrom(), getTo(), getKey());
        handOffMG.setId(getId());
        return handOffMG;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOffMP, com.tencent.mm.plugin.handoff.model.HandOff
    public int getDataType() {
        return 4;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffMG(String icon, String title, String appID, String appEntryPage, String appUserName, int i16) {
        this(icon, title, appID, appEntryPage, appUserName, i16, null, null, null, FileUtils.S_IRWXU, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(appID, "appID");
        o.g(appEntryPage, "appEntryPage");
        o.g(appUserName, "appUserName");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffMG(String icon, String title, String appID, String appEntryPage, String appUserName, int i16, String from) {
        this(icon, title, appID, appEntryPage, appUserName, i16, from, null, null, 384, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(appID, "appID");
        o.g(appEntryPage, "appEntryPage");
        o.g(appUserName, "appUserName");
        o.g(from, "from");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffMG(String icon, String title, String appID, String appEntryPage, String appUserName, int i16, String from, String to5) {
        this(icon, title, appID, appEntryPage, appUserName, i16, from, to5, null, 256, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(appID, "appID");
        o.g(appEntryPage, "appEntryPage");
        o.g(appUserName, "appUserName");
        o.g(from, "from");
        o.g(to5, "to");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffMG(String icon, String title, String appID, String appEntryPage, String appUserName, int i16, String from, String to5, String key) {
        super(icon, title, appID, appEntryPage, appUserName, i16, from, to5, key);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(appID, "appID");
        o.g(appEntryPage, "appEntryPage");
        o.g(appUserName, "appUserName");
        o.g(from, "from");
        o.g(to5, "to");
        o.g(key, "key");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HandOffMG(String str, String str2, String str3, String str4, String str5, int i16, String str6, String str7, String str8, int i17, i iVar) {
        int i18 = (i17 & 32) != 0 ? 1 : i16;
        this(str, str2, str3, str4, str5, i18, (i17 & 64) != 0 ? "" : str6, (i17 & 128) != 0 ? "" : str7, (i17 & 256) != 0 ? HandOff.Companion.a(4, i18) : str8);
    }

    public HandOffMG() {
        this("", "", "", "", "", 0, null, null, null, 480, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffMG(Parcel source) {
        super(source);
        o.g(source, "source");
    }
}
