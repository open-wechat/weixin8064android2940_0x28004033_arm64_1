package com.tencent.mm.plugin.handoff.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mapsdk.internal.er;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import nx2.c;
import nx2.d;
import nx2.e;
import oa.b;
import oh5.l;
import wk5.b0;
import wq4.ao0;
import wq4.zk0;

@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0012\n\u0002\u0010\t\n\u0002\b5\b\u0007\u0018\u0000 c2\u00020\u0001:\u0001dB\u00b3\u0001\b\u0017\u0012\u0006\u0010!\u001a\u00020\b\u0012\u0006\u0010'\u001a\u00020\b\u0012\u0006\u0010*\u001a\u00020\b\u0012\u0006\u0010-\u001a\u00020\b\u0012\u0006\u00101\u001a\u000200\u0012\u0006\u00107\u001a\u00020\u0002\u0012\u0006\u0010=\u001a\u00020\b\u0012\u0006\u0010@\u001a\u00020\b\u0012\u0006\u0010C\u001a\u00020\b\u0012\u0006\u0010F\u001a\u00020\b\u0012\u0006\u0010I\u001a\u00020\b\u0012\u0006\u0010L\u001a\u00020\u0002\u0012\u0006\u0010O\u001a\u00020\b\u0012\u0006\u0010R\u001a\u00020\u0002\u0012\u0006\u0010U\u001a\u00020\b\u0012\b\b\u0002\u0010X\u001a\u000200\u0012\b\b\u0002\u0010[\u001a\u00020\u0002\u0012\b\b\u0002\u0010\\\u001a\u00020\b\u0012\b\b\u0002\u0010]\u001a\u00020\b\u0012\b\b\u0002\u0010^\u001a\u00020\b\u00a2\u0006\u0004\b_\u0010`B\t\b\u0016\u00a2\u0006\u0004\b_\u0010aB\u0011\b\u0016\u0012\u0006\u00107\u001a\u00020\u000b\u00a2\u0006\u0004\b_\u0010bJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\t\u001a\u00020\bH\u0015J\b\u0010\n\u001a\u00020\u0002H\u0016J\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0016J\u000e\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010J\u0012\u0010\u0015\u001a\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0016\u001a\u00020\u0004H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u001b\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0018H\u0014J\b\u0010\u001c\u001a\u00020\bH\u0016J\u0013\u0010\u001f\u001a\u00020\u00062\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0096\u0002J\b\u0010 \u001a\u00020\u0002H\u0016R\"\u0010!\u001a\u00020\b8\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\"\u0010'\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$\"\u0004\b)\u0010&R\"\u0010*\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b*\u0010\"\u001a\u0004\b+\u0010$\"\u0004\b,\u0010&R\"\u0010-\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b-\u0010\"\u001a\u0004\b.\u0010$\"\u0004\b/\u0010&R\"\u00101\u001a\u0002008\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R\"\u00107\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010=\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b=\u0010\"\u001a\u0004\b>\u0010$\"\u0004\b?\u0010&R\"\u0010@\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b@\u0010\"\u001a\u0004\bA\u0010$\"\u0004\bB\u0010&R\"\u0010C\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010\"\u001a\u0004\bD\u0010$\"\u0004\bE\u0010&R\"\u0010F\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bF\u0010\"\u001a\u0004\bG\u0010$\"\u0004\bH\u0010&R\"\u0010I\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bI\u0010\"\u001a\u0004\bJ\u0010$\"\u0004\bK\u0010&R\"\u0010L\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e\u00a2\u0006\u0012\n\u0004\bL\u00108\u001a\u0004\bM\u0010:\"\u0004\bN\u0010<R\"\u0010O\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bO\u0010\"\u001a\u0004\bP\u0010$\"\u0004\bQ\u0010&R\"\u0010R\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bR\u00108\u001a\u0004\bS\u0010:\"\u0004\bT\u0010<R\"\u0010U\u001a\u00020\b8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bU\u0010\"\u001a\u0004\bV\u0010$\"\u0004\bW\u0010&R\"\u0010X\u001a\u0002008\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bX\u00102\u001a\u0004\bY\u00104\"\u0004\bZ\u00106\u00a8\u0006e"}, d2 = {"Lcom/tencent/mm/plugin/handoff/model/HandOffFile;", "Lcom/tencent/mm/plugin/handoff/model/AbsHandOffFile;", "", "getDataType", "Lcom/tencent/mm/plugin/handoff/model/HandOff;", "newHandOff", "", "update", "", "body", "describeContents", "Landroid/os/Parcel;", "dest", "flags", "Loh5/f0;", "writeToParcel", "Lcom/tencent/mm/plugin/ball/model/BallInfo;", "ballInfo", "saveToBallInfo", "Lcom/tencent/mm/plugin/multitask/model/MultiTaskInfo;", "multiTaskInfo", "saveToMultiTaskInfo", "copy", "doCreateBallInfo", "Loh5/l;", "Lwq4/eg4;", "", "doCreateMultiTaskInfo", "toString", "", "other", "equals", "hashCode", "fullPath", "Ljava/lang/String;", "getFullPath", "()Ljava/lang/String;", "setFullPath", "(Ljava/lang/String;)V", "fileType", "getFileType", "setFileType", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "getTitle", "setTitle", "md5", "getMd5", "setMd5", "", "size", "J", "getSize", "()J", "setSize", "(J)V", b.SOURCE, "I", "getSource", "()I", "setSource", "(I)V", "svrId", "getSvrId", "setSvrId", "extId", "getExtId", "setExtId", "cdnURL", "getCdnURL", "setCdnURL", "aesKey", "getAesKey", "setAesKey", "authKey", "getAuthKey", "setAuthKey", "fileStatus", "getFileStatus", "setFileStatus", "appId", "getAppId", "setAppId", er.f30824e, "getSdkVersion", "setSdkVersion", "mediaId", "getMediaId", "setMediaId", "uploadedSize", "getUploadedSize", "setUploadedSize", "handOffType", "from", "to", "key", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;JILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "()V", "(Landroid/os/Parcel;)V", "Companion", "nx2/d", "api-handoff_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class HandOffFile extends AbsHandOffFile {
    private static final String KAesKey = "handoff#aesKey";
    private static final String KAppId = "handoff#appId";
    private static final String KAuthKey = "handoff#authKey";
    private static final String KCdnURL = "handoff#cdnURL";
    private static final String KExtId = "handoff#extId";
    private static final String KFileStatus = "handoff#fileStatus";
    private static final String KFileType = "handoff#fileType";
    private static final String KFrom = "handoff#from";
    private static final String KFullPath = "handoff#fullPath";
    private static final String KKey = "handoff#key";
    private static final String KMd5 = "handoff#md5";
    private static final String KMediaId = "handoff#KmediaId";
    private static final String KSdkVersion = "handoff#sdkVersion";
    private static final String KSize = "handoff#size";
    private static final String KSource = "handoff#source";
    private static final String KSvrId = "handoff#svrId";
    private static final String KTitle = "handoff#title";
    private static final String KTo = "handoff#to";
    private static final String KUploadedSize = "handoff#KUploadedSize";
    private String aesKey;
    private String appId;
    private String authKey;
    private String cdnURL;
    private String extId;
    private int fileStatus;
    private String fileType;
    private String fullPath;
    private String md5;
    private String mediaId;
    private int sdkVersion;
    private long size;
    private int source;
    private String svrId;
    private String title;
    private long uploadedSize;
    public static final d Companion = new d(null);
    public static final Parcelable.Creator<HandOffFile> CREATOR = new c();

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFile(String fullPath, String fileType, String title, String md52, long j16, int i16, String svrId, String extId, String cdnURL, String aesKey, String authKey, int i17, String appId, int i18, String mediaId) {
        this(fullPath, fileType, title, md52, j16, i16, svrId, extId, cdnURL, aesKey, authKey, i17, appId, i18, mediaId, 0L, 0, null, null, null, 1015808, null);
        o.g(fullPath, "fullPath");
        o.g(fileType, "fileType");
        o.g(title, "title");
        o.g(md52, "md5");
        o.g(svrId, "svrId");
        o.g(extId, "extId");
        o.g(cdnURL, "cdnURL");
        o.g(aesKey, "aesKey");
        o.g(authKey, "authKey");
        o.g(appId, "appId");
        o.g(mediaId, "mediaId");
    }

    public static final HandOffFile fromBallInfo(BallInfo ballInfo) {
        return Companion.a(ballInfo);
    }

    public static final HandOffFile fromFavItem(zk0 dataItem, String str) {
        d dVar = Companion;
        dVar.getClass();
        o.g(dataItem, "dataItem");
        return dVar.b(dataItem, null, null, str);
    }

    public static final HandOffFile fromMultiTask(MultiTaskInfo multiTaskInfo) {
        return Companion.c(multiTaskInfo);
    }

    public static final boolean isSupportOpenFile(String str) {
        Companion.getClass();
        return AbsHandOffFile.Companion.a(str);
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public String body() {
        return b0.b("\n        <filetype>" + e.a(this.fileType) + "</filetype>\n        <title>" + e.a(this.title) + "</title>\n        <md5>" + e.a(this.md5) + "</md5>\n        <uploadedsize>" + e.a(Long.valueOf(this.uploadedSize)) + "</uploadedsize>\n        <size>" + e.a(Long.valueOf(getSize())) + "</size>\n        <source>" + e.a(Integer.valueOf(getSource())) + "</source>\n        <id>" + e.a(this.svrId) + "</id>\n        <extid>" + e.a(this.extId) + "</extid>\n        <cdnurl>" + e.a(this.cdnURL) + "</cdnurl>\n        <aeskey>" + e.a(this.aesKey) + "</aeskey>\n        <authkey>" + e.a(this.authKey) + "</authkey>\n        <filestatus>" + e.a(Integer.valueOf(getFileStatus())) + "</filestatus>\n        <appid>" + e.a(this.appId) + "</appid>\n        <sdkversion>" + e.a(Integer.valueOf(this.sdkVersion)) + "</sdkversion>\n        <mediaid>" + e.a(this.mediaId) + "</mediaid>\n    ");
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public HandOff copy() {
        HandOffFile handOffFile = new HandOffFile(getFullPath(), this.fileType, this.title, this.md5, getSize(), getSource(), this.svrId, this.extId, this.cdnURL, this.aesKey, this.authKey, getFileStatus(), this.appId, this.sdkVersion, this.mediaId, this.uploadedSize, getHandOffType(), getFrom(), getTo(), getKey());
        handOffFile.setId(getId());
        return handOffFile;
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
        if (!(other instanceof HandOffFile) || !super.equals(other)) {
            return false;
        }
        HandOffFile handOffFile = (HandOffFile) other;
        return o.b(getFullPath(), handOffFile.getFullPath()) && o.b(this.fileType, handOffFile.fileType) && o.b(this.title, handOffFile.title) && o.b(this.md5, handOffFile.md5) && getSize() == handOffFile.getSize() && getSource() == handOffFile.getSource() && o.b(this.svrId, handOffFile.svrId) && o.b(this.extId, handOffFile.extId) && o.b(this.cdnURL, handOffFile.cdnURL) && o.b(this.aesKey, handOffFile.aesKey) && o.b(this.authKey, handOffFile.authKey) && getFileStatus() == handOffFile.getFileStatus() && o.b(this.appId, handOffFile.appId) && this.sdkVersion == handOffFile.sdkVersion && o.b(this.mediaId, handOffFile.mediaId) && this.uploadedSize == handOffFile.uploadedSize;
    }

    public final String getAesKey() {
        return this.aesKey;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAuthKey() {
        return this.authKey;
    }

    public final String getCdnURL() {
        return this.cdnURL;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public int getDataType() {
        return 1;
    }

    public final String getExtId() {
        return this.extId;
    }

    @Override // com.tencent.mm.plugin.handoff.model.AbsHandOffFile
    public int getFileStatus() {
        return this.fileStatus;
    }

    public final String getFileType() {
        return this.fileType;
    }

    @Override // com.tencent.mm.plugin.handoff.model.AbsHandOffFile
    public String getFullPath() {
        return this.fullPath;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final int getSdkVersion() {
        return this.sdkVersion;
    }

    @Override // com.tencent.mm.plugin.handoff.model.AbsHandOffFile
    public long getSize() {
        return this.size;
    }

    public int getSource() {
        return this.source;
    }

    public final String getSvrId() {
        return this.svrId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUploadedSize() {
        return this.uploadedSize;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public int hashCode() {
        return (((((((((((((((((((((((((((((((super.hashCode() * 31) + getFullPath().hashCode()) * 31) + this.fileType.hashCode()) * 31) + this.title.hashCode()) * 31) + this.md5.hashCode()) * 31) + Long.hashCode(getSize())) * 31) + getSource()) * 31) + this.svrId.hashCode()) * 31) + this.extId.hashCode()) * 31) + this.cdnURL.hashCode()) * 31) + this.aesKey.hashCode()) * 31) + this.authKey.hashCode()) * 31) + getFileStatus()) * 31) + this.appId.hashCode()) * 31) + this.sdkVersion) * 31) + this.mediaId.hashCode()) * 31) + Long.hashCode(this.uploadedSize);
    }

    public final void saveToBallInfo(BallInfo ballInfo) {
        o.g(ballInfo, "ballInfo");
        try {
            ballInfo.m(KFullPath, getFullPath());
            ballInfo.m(KFileType, this.fileType);
            ballInfo.m(KTitle, this.title);
            ballInfo.m(KMd5, this.md5);
            long size = getSize();
            synchronized (ballInfo) {
                if (!x8.K0(KSize)) {
                    ballInfo.d();
                    ballInfo.G.putLong(KSize, size);
                }
            }
            ballInfo.l(KSource, getSource());
            ballInfo.m(KSvrId, this.svrId);
            ballInfo.m(KExtId, this.extId);
            ballInfo.m(KCdnURL, this.cdnURL);
            ballInfo.m(KAesKey, this.aesKey);
            ballInfo.m(KAuthKey, this.authKey);
            ballInfo.l(KFileStatus, getFileStatus());
            ballInfo.m(KAppId, this.appId);
            ballInfo.l(KSdkVersion, this.sdkVersion);
            ballInfo.m(KMediaId, this.mediaId);
            long j16 = this.uploadedSize;
            synchronized (ballInfo) {
                if (!x8.K0(KUploadedSize)) {
                    ballInfo.d();
                    ballInfo.G.putLong(KUploadedSize, j16);
                }
            }
            ballInfo.m(KFrom, getFrom());
            ballInfo.m(KTo, getTo());
            ballInfo.m(KKey, getKey());
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mm.plugin.handoff.model.AbsHandOffFile
    public void saveToMultiTaskInfo(MultiTaskInfo multiTaskInfo) {
        if (multiTaskInfo == null) {
            return;
        }
        ao0 ao0Var = new ao0();
        ao0Var.parseFrom(multiTaskInfo.field_data);
        ao0Var.set(29, Long.valueOf(getSize()));
        ao0Var.set(15, this.md5);
        ao0Var.set(16, Integer.valueOf(getSource()));
        ao0Var.set(17, this.svrId);
        ao0Var.set(18, this.extId);
        ao0Var.set(19, this.cdnURL);
        ao0Var.set(20, this.aesKey);
        ao0Var.set(21, this.authKey);
        ao0Var.set(22, Integer.valueOf(getFileStatus()));
        ao0Var.set(23, this.appId);
        ao0Var.set(24, Integer.valueOf(this.sdkVersion));
        ao0Var.set(25, this.mediaId);
        ao0Var.set(26, Long.valueOf(this.uploadedSize));
        ao0Var.set(27, getFrom());
        ao0Var.set(28, getTo());
        multiTaskInfo.field_data = ao0Var.toByteArray();
    }

    public final void setAesKey(String str) {
        o.g(str, "<set-?>");
        this.aesKey = str;
    }

    public final void setAppId(String str) {
        o.g(str, "<set-?>");
        this.appId = str;
    }

    public final void setAuthKey(String str) {
        o.g(str, "<set-?>");
        this.authKey = str;
    }

    public final void setCdnURL(String str) {
        o.g(str, "<set-?>");
        this.cdnURL = str;
    }

    public final void setExtId(String str) {
        o.g(str, "<set-?>");
        this.extId = str;
    }

    @Override // com.tencent.mm.plugin.handoff.model.AbsHandOffFile
    public void setFileStatus(int i16) {
        this.fileStatus = i16;
    }

    public final void setFileType(String str) {
        o.g(str, "<set-?>");
        this.fileType = str;
    }

    @Override // com.tencent.mm.plugin.handoff.model.AbsHandOffFile
    public void setFullPath(String str) {
        o.g(str, "<set-?>");
        this.fullPath = str;
    }

    public final void setMd5(String str) {
        o.g(str, "<set-?>");
        this.md5 = str;
    }

    public final void setMediaId(String str) {
        o.g(str, "<set-?>");
        this.mediaId = str;
    }

    public final void setSdkVersion(int i16) {
        this.sdkVersion = i16;
    }

    public void setSize(long j16) {
        this.size = j16;
    }

    @Override // com.tencent.mm.plugin.handoff.model.AbsHandOffFile
    public void setSource(int i16) {
        this.source = i16;
    }

    public final void setSvrId(String str) {
        o.g(str, "<set-?>");
        this.svrId = str;
    }

    public final void setTitle(String str) {
        o.g(str, "<set-?>");
        this.title = str;
    }

    public final void setUploadedSize(long j16) {
        this.uploadedSize = j16;
    }

    public String toString() {
        return "HandOffFile(key='" + getKey() + "', id='" + getId() + "', createTime='" + getCreateTime() + ", fullPath='" + getFullPath() + "', fileType='" + this.fileType + "', title='" + this.title + "', md5='" + this.md5 + "', size=" + getSize() + ", source=" + getSource() + ", svrId='" + this.svrId + "', extId='" + this.extId + "', cdnURL='" + this.cdnURL + "', aesKey='" + this.aesKey + "', authKey='" + this.authKey + "', fileStatus=" + getFileStatus() + ", appId='" + this.appId + "', sdkVersion=" + this.sdkVersion + ", mediaId='" + this.mediaId + "', uploadedSize=" + this.uploadedSize + ')';
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff
    public boolean update(HandOff newHandOff) {
        o.g(newHandOff, "newHandOff");
        boolean zUpdate = super.update(newHandOff);
        if (!(newHandOff instanceof HandOffFile) || o.b(newHandOff, this)) {
            return zUpdate;
        }
        HandOffFile handOffFile = (HandOffFile) newHandOff;
        if (handOffFile.getFullPath().length() > 0) {
            setFullPath(handOffFile.getFullPath());
        }
        if (handOffFile.fileType.length() > 0) {
            this.fileType = handOffFile.fileType;
        }
        if (handOffFile.title.length() > 0) {
            this.title = handOffFile.title;
        }
        if (handOffFile.md5.length() > 0) {
            this.md5 = handOffFile.md5;
        }
        if (handOffFile.getSize() != 0) {
            setSize(handOffFile.getSize());
        }
        if (handOffFile.getSource() != 0) {
            setSource(handOffFile.getSource());
        }
        if (handOffFile.svrId.length() > 0) {
            this.svrId = handOffFile.svrId;
        }
        if (handOffFile.extId.length() > 0) {
            this.extId = handOffFile.extId;
        }
        if (handOffFile.cdnURL.length() > 0) {
            this.cdnURL = handOffFile.cdnURL;
        }
        if (handOffFile.aesKey.length() > 0) {
            this.aesKey = handOffFile.aesKey;
        }
        if (handOffFile.authKey.length() > 0) {
            this.authKey = handOffFile.authKey;
        }
        if (handOffFile.getFileStatus() != 0) {
            setFileStatus(handOffFile.getFileStatus());
        }
        if (handOffFile.appId.length() > 0) {
            this.appId = handOffFile.appId;
        }
        int i16 = handOffFile.sdkVersion;
        if (i16 != 0) {
            this.sdkVersion = i16;
        }
        if (handOffFile.mediaId.length() > 0) {
            this.mediaId = handOffFile.mediaId;
        }
        long j16 = handOffFile.uploadedSize;
        if (j16 != 0) {
            this.uploadedSize = j16;
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.handoff.model.HandOff, android.os.Parcelable
    public void writeToParcel(Parcel dest, int i16) {
        o.g(dest, "dest");
        super.writeToParcel(dest, i16);
        dest.writeString(getFullPath());
        dest.writeString(this.fileType);
        dest.writeString(this.title);
        dest.writeString(this.md5);
        dest.writeLong(getSize());
        dest.writeInt(getSource());
        dest.writeString(this.svrId);
        dest.writeString(this.extId);
        dest.writeString(this.cdnURL);
        dest.writeString(this.aesKey);
        dest.writeString(this.authKey);
        dest.writeInt(getFileStatus());
        dest.writeString(this.appId);
        dest.writeInt(this.sdkVersion);
        dest.writeString(this.mediaId);
        dest.writeLong(this.uploadedSize);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFile(String fullPath, String fileType, String title, String md52, long j16, int i16, String svrId, String extId, String cdnURL, String aesKey, String authKey, int i17, String appId, int i18, String mediaId, long j17) {
        this(fullPath, fileType, title, md52, j16, i16, svrId, extId, cdnURL, aesKey, authKey, i17, appId, i18, mediaId, j17, 0, null, null, null, 983040, null);
        o.g(fullPath, "fullPath");
        o.g(fileType, "fileType");
        o.g(title, "title");
        o.g(md52, "md5");
        o.g(svrId, "svrId");
        o.g(extId, "extId");
        o.g(cdnURL, "cdnURL");
        o.g(aesKey, "aesKey");
        o.g(authKey, "authKey");
        o.g(appId, "appId");
        o.g(mediaId, "mediaId");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFile(String fullPath, String fileType, String title, String md52, long j16, int i16, String svrId, String extId, String cdnURL, String aesKey, String authKey, int i17, String appId, int i18, String mediaId, long j17, int i19) {
        this(fullPath, fileType, title, md52, j16, i16, svrId, extId, cdnURL, aesKey, authKey, i17, appId, i18, mediaId, j17, i19, null, null, null, 917504, null);
        o.g(fullPath, "fullPath");
        o.g(fileType, "fileType");
        o.g(title, "title");
        o.g(md52, "md5");
        o.g(svrId, "svrId");
        o.g(extId, "extId");
        o.g(cdnURL, "cdnURL");
        o.g(aesKey, "aesKey");
        o.g(authKey, "authKey");
        o.g(appId, "appId");
        o.g(mediaId, "mediaId");
    }

    public static final HandOffFile fromFavItem(zk0 zk0Var, String str, i8 i8Var, String str2) {
        return Companion.b(zk0Var, str, i8Var, str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFile(String fullPath, String fileType, String title, String md52, long j16, int i16, String svrId, String extId, String cdnURL, String aesKey, String authKey, int i17, String appId, int i18, String mediaId, long j17, int i19, String from) {
        this(fullPath, fileType, title, md52, j16, i16, svrId, extId, cdnURL, aesKey, authKey, i17, appId, i18, mediaId, j17, i19, from, null, null, 786432, null);
        o.g(fullPath, "fullPath");
        o.g(fileType, "fileType");
        o.g(title, "title");
        o.g(md52, "md5");
        o.g(svrId, "svrId");
        o.g(extId, "extId");
        o.g(cdnURL, "cdnURL");
        o.g(aesKey, "aesKey");
        o.g(authKey, "authKey");
        o.g(appId, "appId");
        o.g(mediaId, "mediaId");
        o.g(from, "from");
    }

    public static final HandOffFile fromFavItem(zk0 dataItem, String str, String str2) {
        d dVar = Companion;
        dVar.getClass();
        o.g(dataItem, "dataItem");
        return dVar.b(dataItem, str, null, str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HandOffFile(String fullPath, String fileType, String title, String md52, long j16, int i16, String svrId, String extId, String cdnURL, String aesKey, String authKey, int i17, String appId, int i18, String mediaId, long j17, int i19, String from, String to5) {
        this(fullPath, fileType, title, md52, j16, i16, svrId, extId, cdnURL, aesKey, authKey, i17, appId, i18, mediaId, j17, i19, from, to5, null, 524288, null);
        o.g(fullPath, "fullPath");
        o.g(fileType, "fileType");
        o.g(title, "title");
        o.g(md52, "md5");
        o.g(svrId, "svrId");
        o.g(extId, "extId");
        o.g(cdnURL, "cdnURL");
        o.g(aesKey, "aesKey");
        o.g(authKey, "authKey");
        o.g(appId, "appId");
        o.g(mediaId, "mediaId");
        o.g(from, "from");
        o.g(to5, "to");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffFile(String fullPath, String fileType, String title, String md52, long j16, int i16, String svrId, String extId, String cdnURL, String aesKey, String authKey, int i17, String appId, int i18, String mediaId, long j17, int i19, String from, String to5, String key) {
        super(i19, from, to5, key, null, 0L, 48, null);
        o.g(fullPath, "fullPath");
        o.g(fileType, "fileType");
        o.g(title, "title");
        o.g(md52, "md5");
        o.g(svrId, "svrId");
        o.g(extId, "extId");
        o.g(cdnURL, "cdnURL");
        o.g(aesKey, "aesKey");
        o.g(authKey, "authKey");
        o.g(appId, "appId");
        o.g(mediaId, "mediaId");
        o.g(from, "from");
        o.g(to5, "to");
        o.g(key, "key");
        setFullPath(fullPath);
        this.fileType = fileType;
        this.title = title;
        this.md5 = md52;
        setSize(j16);
        setSource(i16);
        this.svrId = svrId;
        this.extId = extId;
        this.cdnURL = cdnURL;
        this.aesKey = aesKey;
        this.authKey = authKey;
        setFileStatus(i17);
        this.appId = appId;
        this.sdkVersion = i18;
        this.mediaId = mediaId;
        this.uploadedSize = j17;
        StringBuilder sb6 = new StringBuilder();
        String upperCase = fileType.toUpperCase(Locale.ROOT);
        o.f(upperCase, "toUpperCase(...)");
        sb6.append(upperCase);
        sb6.append(a3.f181960a.getString(R.string.nb_));
        setDisplaySourceName(sb6.toString());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ HandOffFile(String str, String str2, String str3, String str4, long j16, int i16, String str5, String str6, String str7, String str8, String str9, int i17, String str10, int i18, String str11, long j17, int i19, String str12, String str13, String str14, int i26, i iVar) {
        long j18 = (i26 & 32768) != 0 ? 0L : j17;
        int i27 = (i26 & 65536) != 0 ? 1 : i19;
        this(str, str2, str3, str4, j16, i16, str5, str6, str7, str8, str9, i17, str10, i18, str11, j18, i27, (i26 & 131072) != 0 ? "" : str12, (i26 & 262144) != 0 ? "" : str13, (i26 & 524288) != 0 ? HandOff.Companion.a(1, i27) : str14);
    }

    public HandOffFile() {
        this("", "", "", "", 0L, 0, "", "", "", "", "", 0, "", 0, "", 0L, 0, null, null, null, 1015808, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandOffFile(Parcel source) {
        super(source);
        o.g(source, "source");
        String string = source.readString();
        o.d(string);
        setFullPath(string);
        String string2 = source.readString();
        o.d(string2);
        this.fileType = string2;
        String string3 = source.readString();
        o.d(string3);
        this.title = string3;
        String string4 = source.readString();
        o.d(string4);
        this.md5 = string4;
        setSize(source.readLong());
        setSource(source.readInt());
        String string5 = source.readString();
        o.d(string5);
        this.svrId = string5;
        String string6 = source.readString();
        o.d(string6);
        this.extId = string6;
        String string7 = source.readString();
        o.d(string7);
        this.cdnURL = string7;
        String string8 = source.readString();
        o.d(string8);
        this.aesKey = string8;
        String string9 = source.readString();
        o.d(string9);
        this.authKey = string9;
        setFileStatus(source.readInt());
        String string10 = source.readString();
        o.d(string10);
        this.appId = string10;
        this.sdkVersion = source.readInt();
        String string11 = source.readString();
        o.d(string11);
        this.mediaId = string11;
        this.uploadedSize = source.readLong();
    }
}
