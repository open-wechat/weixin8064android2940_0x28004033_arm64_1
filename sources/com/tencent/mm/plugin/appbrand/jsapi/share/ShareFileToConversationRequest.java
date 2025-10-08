package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest;
import com.tencent.mm.plugin.appbrand.jsapi.chattool.ChatToolParams;
import com.tencent.tmassistantsdk.downloadservice.DownloadInfo;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import kotlin.Metadata;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000  2\u00020\u0001:\u0001!B+\u0012\u0006\u0010\u0010\u001a\u00020\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u001c\u001a\u00020\u0017\u00a2\u0006\u0004\b\u001d\u0010\u001eB\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u001d\u0010\u001fJ\u000e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0014J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000b\u001a\u00020\u0007H\u0016R\u0017\u0010\u0010\u001a\u00020\f8\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\r\u0010\u000fR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\f8\u0006\u00a2\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u000fR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\f8\u0006\u00a2\u0006\f\n\u0004\b\u0014\u0010\u000e\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\u001c\u001a\u00020\u00178\u0006\u00a2\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\u00a8\u0006\""}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/share/ShareFileToConversationRequest;", "Lcom/tencent/mm/plugin/appbrand/ipc/AppBrandProxyUIProcessTask$ProcessRequest;", "Ljava/lang/Class;", "Lcom/tencent/mm/plugin/appbrand/jsapi/share/a2;", "getTaskClass", "Landroid/os/Parcel;", "parcel", "", "flags", "Loh5/f0;", "writeToParcel", "describeContents", "", "d", "Ljava/lang/String;", "()Ljava/lang/String;", AssistantStore.DownloadInfos.DownloadInfoColumns.FILEPATH, "e", "b", "fileExt", "f", "c", DownloadInfo.FILENAME, "Lcom/tencent/mm/plugin/appbrand/jsapi/chattool/ChatToolParams;", "g", "Lcom/tencent/mm/plugin/appbrand/jsapi/chattool/ChatToolParams;", "a", "()Lcom/tencent/mm/plugin/appbrand/jsapi/chattool/ChatToolParams;", "chatToolParams", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/mm/plugin/appbrand/jsapi/chattool/ChatToolParams;)V", "(Landroid/os/Parcel;)V", "CREATOR", "com/tencent/mm/plugin/appbrand/jsapi/share/y1", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class ShareFileToConversationRequest extends AppBrandProxyUIProcessTask$ProcessRequest {
    public static final y1 CREATOR = new y1(null);

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final String filePath;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final String fileExt;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final String fileName;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final ChatToolParams chatToolParams;

    public ShareFileToConversationRequest(String filePath, String str, String str2, ChatToolParams chatToolParams) {
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(chatToolParams, "chatToolParams");
        this.filePath = filePath;
        this.fileExt = str;
        this.fileName = str2;
        this.chatToolParams = chatToolParams;
    }

    /* renamed from: a, reason: from getter */
    public final ChatToolParams getChatToolParams() {
        return this.chatToolParams;
    }

    /* renamed from: b, reason: from getter */
    public final String getFileExt() {
        return this.fileExt;
    }

    /* renamed from: c, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    /* renamed from: d, reason: from getter */
    public final String getFilePath() {
        return this.filePath;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest
    public Class<a2> getTaskClass() {
        return a2.class;
    }

    @Override // com.tencent.mm.plugin.appbrand.ipc.AppBrandProxyUIProcessTask$ProcessRequest, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i16) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        parcel.writeString(this.filePath);
        parcel.writeString(this.fileExt);
        parcel.writeString(this.fileName);
        parcel.writeParcelable(this.chatToolParams, i16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ShareFileToConversationRequest(Parcel parcel) {
        kotlin.jvm.internal.o.g(parcel, "parcel");
        String string = parcel.readString();
        string = string == null ? "" : string;
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        Parcelable parcelable = parcel.readParcelable(ChatToolParams.class.getClassLoader());
        kotlin.jvm.internal.o.d(parcelable);
        this(string, string2, string3, (ChatToolParams) parcelable);
    }
}
