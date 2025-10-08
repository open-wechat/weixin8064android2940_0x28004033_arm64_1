package com.tencent.mm.plugin.handoff.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nx2.e;
import nx2.f;
import nx2.g;
import oa.b;
import oh5.l;
import wk5.b0;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0007\u0018\u0000 22\u00020\u0001:\u00013BQ\b\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\u0006\u0010!\u001a\u00020\u0007\u0012\u0006\u0010$\u001a\u00020\u0007\u0012\u0006\u0010'\u001a\u00020\u0007\u0012\b\b\u0002\u0010*\u001a\u00020\u0002\u0012\b\b\u0002\u0010+\u001a\u00020\u0007\u0012\b\b\u0002\u0010,\u001a\u00020\u0007\u0012\b\b\u0002\u0010-\u001a\u00020\u0007\u00a2\u0006\u0004\b.\u0010/B\u0011\b\u0016\u0012\u0006\u00100\u001a\u00020\n\u00a2\u0006\u0004\b.\u00101J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0015J\b\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0001H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012H\u0014J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u0002H\u0016R\"\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\"\u0010$\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\"\u0010'\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 \u00a8\u00064"}, d2 = {"Lcom/tencent/mm/plugin/handoff/model/HandOffFinderFeed;", "Lcom/tencent/mm/plugin/handoff/model/HandOff;", "", "getDataType", "newHandOff", "", "update", "", "body", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "Loh5/f0;", "writeToParcel", "copy", "Lcom/tencent/mm/plugin/ball/model/BallInfo;", "doCreateBallInfo", "Loh5/l;", "Lwq4/eg4;", "", "doCreateMultiTaskInfo", "toString", "", "other", "equals", "hashCode", "icon", "Ljava/lang/String;", "getIcon", "()Ljava/lang/String;", "setIcon", "(Ljava/lang/String;)V", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "getTitle", "setTitle", "objectId", "getObjectId", "setObjectId", "nonceId", "getNonceId", "setNonceId", "handOffType", "from", "to", "key", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", b.SOURCE, "(Landroid/os/Parcel;)V", "Companion", "nx2/g", "api-handoff_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class HandOffFinderFeed extends HandOff {
    private String icon;
    private String nonceId;

    /* renamed from: objectId, reason: from kotlin metadata and from toString */
    private String objId;
    private String title;
    public static final g Companion = new g(null);
    public static final Parcelable.Creator<HandOffFinderFeed> CREATOR = new f();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFinderFeed(String icon, String title, String objectId, String nonceId) {
        this(icon, title, objectId, nonceId, 0, null, null, null, 240, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(objectId, "objectId");
        o.g(nonceId, "nonceId");
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public String body() {
        return b0.b("\n        <icon>" + e.a(this.icon) + "</icon>\n        <title>" + e.a(this.title) + "</title>\n        <objectId>" + e.a(this.objId) + "</objectId>\n        <objectNonceId>" + e.a(this.nonceId) + "</objectNonceId>\n    ");
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public HandOff copy() {
        HandOffFinderFeed handOffFinderFeed = new HandOffFinderFeed(this.title, this.icon, this.objId, this.nonceId, getHandOffType(), getFrom(), getTo(), getKey());
        handOffFinderFeed.setId(getId());
        return handOffFinderFeed;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public BallInfo doCreateBallInfo() {
        return null;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public l doCreateMultiTaskInfo() {
        return null;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandOffFinderFeed) || !super.equals(other)) {
            return false;
        }
        HandOffFinderFeed handOffFinderFeed = (HandOffFinderFeed) other;
        return o.b(this.icon, handOffFinderFeed.icon) && o.b(this.title, handOffFinderFeed.title) && o.b(this.objId, handOffFinderFeed.objId) && o.b(this.nonceId, handOffFinderFeed.nonceId);
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public int getDataType() {
        return 7;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getNonceId() {
        return this.nonceId;
    }

    /* renamed from: getObjectId, reason: from getter */
    public final String getObjId() {
        return this.objId;
    }

    public final String getTitle() {
        return this.title;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public int hashCode() {
        return (((((((super.hashCode() * 31) + this.icon.hashCode()) * 31) + this.title.hashCode()) * 31) + this.objId.hashCode()) * 31) + this.nonceId.hashCode();
    }

    public final void setIcon(String str) {
        o.g(str, "<set-?>");
        this.icon = str;
    }

    public final void setNonceId(String str) {
        o.g(str, "<set-?>");
        this.nonceId = str;
    }

    public final void setObjectId(String str) {
        o.g(str, "<set-?>");
        this.objId = str;
    }

    public final void setTitle(String str) {
        o.g(str, "<set-?>");
        this.title = str;
    }

    public String toString() {
        return "HandOffFinderFeed(key='" + getKey() + "', id='" + getId() + "', createTime='" + getCreateTime() + ", title='" + this.title + "', objId='" + this.objId + "', icon='" + this.icon + ", nonceId=" + this.nonceId + "')";
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public boolean update(HandOff newHandOff) {
        o.g(newHandOff, "newHandOff");
        boolean zUpdate = super.update(newHandOff);
        if (!(newHandOff instanceof HandOffFinderFeed) || o.b(newHandOff, this)) {
            return zUpdate;
        }
        HandOffFinderFeed handOffFinderFeed = (HandOffFinderFeed) newHandOff;
        this.title = handOffFinderFeed.title;
        this.icon = handOffFinderFeed.icon;
        this.objId = handOffFinderFeed.objId;
        this.nonceId = handOffFinderFeed.nonceId;
        return true;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        super.writeToParcel(dest, i16);
        dest.writeString(this.icon);
        dest.writeString(this.title);
        dest.writeString(this.objId);
        dest.writeString(this.nonceId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFinderFeed(String icon, String title, String objectId, String nonceId, int i16) {
        this(icon, title, objectId, nonceId, i16, null, null, null, 224, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(objectId, "objectId");
        o.g(nonceId, "nonceId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFinderFeed(String icon, String title, String objectId, String nonceId, int i16, String from) {
        this(icon, title, objectId, nonceId, i16, from, null, null, 192, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(objectId, "objectId");
        o.g(nonceId, "nonceId");
        o.g(from, "from");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFinderFeed(String icon, String title, String objectId, String nonceId, int i16, String from, String to5) {
        this(icon, title, objectId, nonceId, i16, from, to5, null, 128, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(objectId, "objectId");
        o.g(nonceId, "nonceId");
        o.g(from, "from");
        o.g(to5, "to");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HandOffFinderFeed(String str, String str2, String str3, String str4, int i16, String str5, String str6, String str7, int i17, i iVar) {
        int i18 = (i17 & 16) != 0 ? 1 : i16;
        this(str, str2, str3, str4, i18, (i17 & 32) != 0 ? "" : str5, (i17 & 64) != 0 ? "" : str6, (i17 & 128) != 0 ? HandOff.Companion.a(7, i18) : str7);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffFinderFeed(String icon, String title, String objectId, String nonceId, int i16, String from, String to5, String key) {
        super(i16, from, to5, key, null, 0L, null, 112, null);
        o.g(icon, "icon");
        o.g(title, "title");
        o.g(objectId, "objectId");
        o.g(nonceId, "nonceId");
        o.g(from, "from");
        o.g(to5, "to");
        o.g(key, "key");
        this.title = title;
        this.icon = icon;
        this.objId = objectId;
        this.nonceId = nonceId;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffFinderFeed(Parcel source) {
        super(source);
        o.g(source, "source");
        String string = source.readString();
        o.d(string);
        this.icon = string;
        String string2 = source.readString();
        o.d(string2);
        this.title = string2;
        String string3 = source.readString();
        o.d(string3);
        this.objId = string3;
        String string4 = source.readString();
        o.d(string4);
        this.nonceId = string4;
    }
}
