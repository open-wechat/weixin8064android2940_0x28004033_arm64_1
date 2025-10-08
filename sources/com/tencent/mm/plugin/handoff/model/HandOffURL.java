package com.tencent.mm.plugin.handoff.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nx2.j;
import nx2.p;
import nx2.q;
import oa.b;
import oh5.l;
import wk5.b0;
import wq4.eg4;
import wq4.gx6;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001f\b\u0007\u0018\u0000 42\u00020\u0001:\u00015BS\b\u0017\u0012\u0006\u0010\u001b\u001a\u00020\u0007\u0012\u0006\u0010!\u001a\u00020\u0007\u0012\u0006\u0010$\u001a\u00020\u0007\u0012\b\b\u0002\u0010*\u001a\u00020\u0002\u0012\b\b\u0002\u0010+\u001a\u00020\u0007\u0012\b\b\u0002\u0010,\u001a\u00020\u0007\u0012\b\b\u0002\u0010-\u001a\u00020\u0007\u0012\b\b\u0002\u0010.\u001a\u00020\u0007\u00a2\u0006\u0004\b/\u00100B\t\b\u0016\u00a2\u0006\u0004\b/\u00101B\u0011\b\u0016\u0012\u0006\u00102\u001a\u00020\n\u00a2\u0006\u0004\b/\u00103J\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0001H\u0016J\b\u0010\b\u001a\u00020\u0007H\u0015J\b\u0010\t\u001a\u00020\u0002H\u0016J\u0018\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u0002H\u0016J\b\u0010\u000f\u001a\u00020\u0001H\u0016J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0012H\u0014J\b\u0010\u0016\u001a\u00020\u0007H\u0016J\u0013\u0010\u0019\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u0002H\u0016R\"\u0010\u001b\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\"\u0010!\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010\u001e\"\u0004\b#\u0010 R\"\u0010$\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010\u001e\"\u0004\b&\u0010 R\"\u0010'\u001a\u00020\u00078\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010\u001c\u001a\u0004\b(\u0010\u001e\"\u0004\b)\u0010 \u00a8\u00066"}, d2 = {"Lcom/tencent/mm/plugin/handoff/model/HandOffURL;", "Lcom/tencent/mm/plugin/handoff/model/HandOff;", "", "getDataType", "newHandOff", "", "update", "", "body", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "Loh5/f0;", "writeToParcel", "copy", "Lcom/tencent/mm/plugin/ball/model/BallInfo;", "doCreateBallInfo", "Loh5/l;", "Lwq4/eg4;", "", "doCreateMultiTaskInfo", "toString", "", "other", "equals", "hashCode", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "url", "getUrl", "setUrl", "icon", "getIcon", "setIcon", "nickname", "getNickname", "setNickname", "handOffType", "from", "to", "key", "displaySourceName", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()V", b.SOURCE, "(Landroid/os/Parcel;)V", "Companion", "nx2/q", "handoff-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class HandOffURL extends HandOff {
    public static final String KShareUrl = "handoff#shareUrl";
    private String icon;
    private String nickname;
    private String title;
    private String url;
    public static final q Companion = new q(null);
    public static final Parcelable.Creator<HandOffURL> CREATOR = new p();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffURL(String title, String url, String icon) {
        this(title, url, icon, 0, null, null, null, null, 248, null);
        o.g(title, "title");
        o.g(url, "url");
        o.g(icon, "icon");
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public String body() {
        return b0.b("\n        <title>" + j.a(this.title) + "</title>\n        <url>" + j.a(this.url) + "</url>\n        <icon>" + j.a(this.icon) + "</icon>\n    ");
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public HandOff copy() {
        HandOffURL handOffURL = new HandOffURL(this.title, this.url, this.icon, getHandOffType(), getFrom(), getTo(), getKey(), getDisplaySourceName());
        handOffURL.setId(getId());
        return handOffURL;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public BallInfo doCreateBallInfo() {
        if (getHandOffType() == 1) {
            return null;
        }
        BallInfo ballInfo = new BallInfo(2, getKey(), null);
        ballInfo.f87651x = this.title;
        ballInfo.f87645r = this.icon;
        ballInfo.m("rawUrl", this.url);
        ballInfo.f87636f = 1;
        return ballInfo;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public l doCreateMultiTaskInfo() {
        if (getHandOffType() == 1) {
            return null;
        }
        eg4 eg4Var = new eg4();
        gx6 gx6Var = new gx6();
        eg4Var.set(1, this.title);
        eg4Var.set(5, this.icon);
        eg4Var.set(0, getDisplaySourceName());
        gx6Var.set(2, this.url);
        gx6Var.set(1, this.url);
        return new l(eg4Var, gx6Var.toByteArray());
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HandOffURL) || !super.equals(other)) {
            return false;
        }
        HandOffURL handOffURL = (HandOffURL) other;
        return o.b(this.title, handOffURL.title) && o.b(this.url, handOffURL.url) && o.b(this.icon, handOffURL.icon) && o.b(this.nickname, handOffURL.nickname);
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public int getDataType() {
        return 2;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public int hashCode() {
        return (((((((super.hashCode() * 31) + this.title.hashCode()) * 31) + this.url.hashCode()) * 31) + this.icon.hashCode()) * 31) + this.nickname.hashCode();
    }

    public final void setIcon(String str) {
        o.g(str, "<set-?>");
        this.icon = str;
    }

    public final void setNickname(String str) {
        o.g(str, "<set-?>");
        this.nickname = str;
    }

    public final void setTitle(String str) {
        o.g(str, "<set-?>");
        this.title = str;
    }

    public final void setUrl(String str) {
        o.g(str, "<set-?>");
        this.url = str;
    }

    public String toString() {
        return "HandOffURL(key='" + getKey() + "', id='" + getId() + "', createTime='" + getCreateTime() + ", title='" + this.title + "', url='" + this.url + "', icon='" + this.icon + "')";
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public boolean update(HandOff newHandOff) {
        o.g(newHandOff, "newHandOff");
        boolean zUpdate = super.update(newHandOff);
        if (!(newHandOff instanceof HandOffURL) || o.b(newHandOff, this)) {
            return zUpdate;
        }
        HandOffURL handOffURL = (HandOffURL) newHandOff;
        if (handOffURL.title.length() > 0) {
            this.title = handOffURL.title;
        }
        if (handOffURL.url.length() > 0) {
            this.url = handOffURL.url;
        }
        if (handOffURL.icon.length() > 0) {
            this.icon = handOffURL.icon;
        }
        if (handOffURL.nickname.length() > 0) {
            this.nickname = handOffURL.nickname;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        super.writeToParcel(dest, i16);
        dest.writeString(this.title);
        dest.writeString(this.url);
        dest.writeString(this.icon);
        dest.writeString(this.nickname);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffURL(String title, String url, String icon, int i16) {
        this(title, url, icon, i16, null, null, null, null, 240, null);
        o.g(title, "title");
        o.g(url, "url");
        o.g(icon, "icon");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffURL(String title, String url, String icon, int i16, String from) {
        this(title, url, icon, i16, from, null, null, null, 224, null);
        o.g(title, "title");
        o.g(url, "url");
        o.g(icon, "icon");
        o.g(from, "from");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffURL(String title, String url, String icon, int i16, String from, String to5) {
        this(title, url, icon, i16, from, to5, null, null, 192, null);
        o.g(title, "title");
        o.g(url, "url");
        o.g(icon, "icon");
        o.g(from, "from");
        o.g(to5, "to");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffURL(String title, String url, String icon, int i16, String from, String to5, String key) {
        this(title, url, icon, i16, from, to5, key, null, 128, null);
        o.g(title, "title");
        o.g(url, "url");
        o.g(icon, "icon");
        o.g(from, "from");
        o.g(to5, "to");
        o.g(key, "key");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffURL(String title, String url, String icon, int i16, String from, String to5, String key, String displaySourceName) {
        super(i16, from, to5, key, null, 0L, displaySourceName, 48, null);
        o.g(title, "title");
        o.g(url, "url");
        o.g(icon, "icon");
        o.g(from, "from");
        o.g(to5, "to");
        o.g(key, "key");
        o.g(displaySourceName, "displaySourceName");
        this.nickname = "";
        this.title = title;
        this.url = url;
        this.icon = icon;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HandOffURL(String str, String str2, String str3, int i16, String str4, String str5, String str6, String str7, int i17, i iVar) {
        int i18 = (i17 & 8) != 0 ? 1 : i16;
        this(str, str2, str3, i18, (i17 & 16) != 0 ? "" : str4, (i17 & 32) != 0 ? "" : str5, (i17 & 64) != 0 ? HandOff.Companion.a(2, i18) : str6, (i17 & 128) != 0 ? "" : str7);
    }

    public HandOffURL() {
        this("", "", "", 0, null, null, null, null, 248, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffURL(Parcel source) {
        super(source);
        o.g(source, "source");
        this.nickname = "";
        String string = source.readString();
        o.d(string);
        this.title = string;
        String string2 = source.readString();
        o.d(string2);
        this.url = string2;
        String string3 = source.readString();
        o.d(string3);
        this.icon = string3;
        String string4 = source.readString();
        o.d(string4);
        this.nickname = string4;
    }
}
