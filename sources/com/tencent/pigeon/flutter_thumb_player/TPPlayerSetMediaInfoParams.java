package com.tencent.pigeon.flutter_thumb_player;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b#\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 :2\u00020\u0001:\u0001:Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\u0005\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0005\u0012\u0006\u0010\u000e\u001a\u00020\u0005\u0012\u0006\u0010\u000f\u001a\u00020\u0005\u0012\u0006\u0010\u0010\u001a\u00020\u0005\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\t\u0010$\u001a\u00020\u0003H\u00c6\u0003J\t\u0010%\u001a\u00020\u0005H\u00c6\u0003J\t\u0010&\u001a\u00020\u0005H\u00c6\u0003J\t\u0010'\u001a\u00020\u0005H\u00c6\u0003J\t\u0010(\u001a\u00020\u0005H\u00c6\u0003J\t\u0010)\u001a\u00020\u0012H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\t\u0010+\u001a\u00020\u0005H\u00c6\u0003J\t\u0010,\u001a\u00020\u0005H\u00c6\u0003J\t\u0010-\u001a\u00020\u0005H\u00c6\u0003J\t\u0010.\u001a\u00020\u0005H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\u0095\u0001\u00102\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00052\b\b\u0002\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00052\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00052\b\b\u0002\u0010\u0010\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u00c6\u0001J\u0013\u00103\u001a\u00020\u00122\b\u00104\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u00105\u001a\u000206H\u00d6\u0001J\u000e\u00107\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000108J\t\u00109\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\r\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0015R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0015R\u0011\u0010\u0010\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001bR\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001bR\u0011\u0010\n\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001b\u00a8\u0006;"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetMediaInfoParams;", "", "playerId", "", "mediaId", "", ConstantsKinda.INTENT_LITEAPP_PATH, "url", "urlToken", "decodeKey", V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH, V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_HEIGHT, "videoDuration", "fileFormat", "thumbPath", "thumbUrl", "thumbUrlToken", "isLocal", "", "(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JJJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)V", "getDecodeKey", "()Ljava/lang/String;", "getFileFormat", "()Z", "getMediaId", "getPath", "getPlayerId", "()J", "getThumbPath", "getThumbUrl", "getThumbUrlToken", "getUrl", "getUrlToken", "getVideoDuration", "getVideoHeight", "getVideoWidth", "component1", "component10", "component11", "component12", "component13", "component14", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TPPlayerSetMediaInfoParams {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String decodeKey;
    private final String fileFormat;
    private final boolean isLocal;
    private final String mediaId;
    private final String path;
    private final long playerId;
    private final String thumbPath;
    private final String thumbUrl;
    private final String thumbUrlToken;
    private final String url;
    private final String urlToken;
    private final long videoDuration;
    private final long videoHeight;
    private final long videoWidth;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetMediaInfoParams$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerSetMediaInfoParams;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerSetMediaInfoParams fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            long jLongValue3;
            long jLongValue4;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            long j16 = jLongValue;
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj2;
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.String");
            String str2 = (String) obj3;
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.String");
            String str3 = (String) obj4;
            Object obj5 = list.get(4);
            o.e(obj5, "null cannot be cast to non-null type kotlin.String");
            String str4 = (String) obj5;
            Object obj6 = list.get(5);
            o.e(obj6, "null cannot be cast to non-null type kotlin.String");
            String str5 = (String) obj6;
            Object obj7 = list.get(6);
            if (obj7 instanceof Integer) {
                jLongValue2 = ((Number) obj7).intValue();
            } else {
                o.e(obj7, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj7).longValue();
            }
            Object obj8 = list.get(7);
            if (obj8 instanceof Integer) {
                jLongValue3 = ((Number) obj8).intValue();
            } else {
                o.e(obj8, "null cannot be cast to non-null type kotlin.Long");
                jLongValue3 = ((Long) obj8).longValue();
            }
            Object obj9 = list.get(8);
            if (obj9 instanceof Integer) {
                jLongValue4 = ((Number) obj9).intValue();
            } else {
                o.e(obj9, "null cannot be cast to non-null type kotlin.Long");
                jLongValue4 = ((Long) obj9).longValue();
            }
            Object obj10 = list.get(9);
            o.e(obj10, "null cannot be cast to non-null type kotlin.String");
            String str6 = (String) obj10;
            Object obj11 = list.get(10);
            o.e(obj11, "null cannot be cast to non-null type kotlin.String");
            String str7 = (String) obj11;
            Object obj12 = list.get(11);
            o.e(obj12, "null cannot be cast to non-null type kotlin.String");
            String str8 = (String) obj12;
            Object obj13 = list.get(12);
            o.e(obj13, "null cannot be cast to non-null type kotlin.String");
            Object obj14 = list.get(13);
            o.e(obj14, "null cannot be cast to non-null type kotlin.Boolean");
            return new TPPlayerSetMediaInfoParams(j16, str, str2, str3, str4, str5, jLongValue2, jLongValue3, jLongValue4, str6, str7, str8, (String) obj13, ((Boolean) obj14).booleanValue());
        }
    }

    public TPPlayerSetMediaInfoParams(long j16, String mediaId, String path, String url, String urlToken, String decodeKey, long j17, long j18, long j19, String fileFormat, String thumbPath, String thumbUrl, String thumbUrlToken, boolean z16) {
        o.g(mediaId, "mediaId");
        o.g(path, "path");
        o.g(url, "url");
        o.g(urlToken, "urlToken");
        o.g(decodeKey, "decodeKey");
        o.g(fileFormat, "fileFormat");
        o.g(thumbPath, "thumbPath");
        o.g(thumbUrl, "thumbUrl");
        o.g(thumbUrlToken, "thumbUrlToken");
        this.playerId = j16;
        this.mediaId = mediaId;
        this.path = path;
        this.url = url;
        this.urlToken = urlToken;
        this.decodeKey = decodeKey;
        this.videoWidth = j17;
        this.videoHeight = j18;
        this.videoDuration = j19;
        this.fileFormat = fileFormat;
        this.thumbPath = thumbPath;
        this.thumbUrl = thumbUrl;
        this.thumbUrlToken = thumbUrlToken;
        this.isLocal = z16;
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayerId() {
        return this.playerId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getFileFormat() {
        return this.fileFormat;
    }

    /* renamed from: component11, reason: from getter */
    public final String getThumbPath() {
        return this.thumbPath;
    }

    /* renamed from: component12, reason: from getter */
    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    /* renamed from: component13, reason: from getter */
    public final String getThumbUrlToken() {
        return this.thumbUrlToken;
    }

    /* renamed from: component14, reason: from getter */
    public final boolean getIsLocal() {
        return this.isLocal;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMediaId() {
        return this.mediaId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: component4, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    /* renamed from: component5, reason: from getter */
    public final String getUrlToken() {
        return this.urlToken;
    }

    /* renamed from: component6, reason: from getter */
    public final String getDecodeKey() {
        return this.decodeKey;
    }

    /* renamed from: component7, reason: from getter */
    public final long getVideoWidth() {
        return this.videoWidth;
    }

    /* renamed from: component8, reason: from getter */
    public final long getVideoHeight() {
        return this.videoHeight;
    }

    /* renamed from: component9, reason: from getter */
    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final TPPlayerSetMediaInfoParams copy(long playerId, String mediaId, String path, String url, String urlToken, String decodeKey, long videoWidth, long videoHeight, long videoDuration, String fileFormat, String thumbPath, String thumbUrl, String thumbUrlToken, boolean isLocal) {
        o.g(mediaId, "mediaId");
        o.g(path, "path");
        o.g(url, "url");
        o.g(urlToken, "urlToken");
        o.g(decodeKey, "decodeKey");
        o.g(fileFormat, "fileFormat");
        o.g(thumbPath, "thumbPath");
        o.g(thumbUrl, "thumbUrl");
        o.g(thumbUrlToken, "thumbUrlToken");
        return new TPPlayerSetMediaInfoParams(playerId, mediaId, path, url, urlToken, decodeKey, videoWidth, videoHeight, videoDuration, fileFormat, thumbPath, thumbUrl, thumbUrlToken, isLocal);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerSetMediaInfoParams)) {
            return false;
        }
        TPPlayerSetMediaInfoParams tPPlayerSetMediaInfoParams = (TPPlayerSetMediaInfoParams) other;
        return this.playerId == tPPlayerSetMediaInfoParams.playerId && o.b(this.mediaId, tPPlayerSetMediaInfoParams.mediaId) && o.b(this.path, tPPlayerSetMediaInfoParams.path) && o.b(this.url, tPPlayerSetMediaInfoParams.url) && o.b(this.urlToken, tPPlayerSetMediaInfoParams.urlToken) && o.b(this.decodeKey, tPPlayerSetMediaInfoParams.decodeKey) && this.videoWidth == tPPlayerSetMediaInfoParams.videoWidth && this.videoHeight == tPPlayerSetMediaInfoParams.videoHeight && this.videoDuration == tPPlayerSetMediaInfoParams.videoDuration && o.b(this.fileFormat, tPPlayerSetMediaInfoParams.fileFormat) && o.b(this.thumbPath, tPPlayerSetMediaInfoParams.thumbPath) && o.b(this.thumbUrl, tPPlayerSetMediaInfoParams.thumbUrl) && o.b(this.thumbUrlToken, tPPlayerSetMediaInfoParams.thumbUrlToken) && this.isLocal == tPPlayerSetMediaInfoParams.isLocal;
    }

    public final String getDecodeKey() {
        return this.decodeKey;
    }

    public final String getFileFormat() {
        return this.fileFormat;
    }

    public final String getMediaId() {
        return this.mediaId;
    }

    public final String getPath() {
        return this.path;
    }

    public final long getPlayerId() {
        return this.playerId;
    }

    public final String getThumbPath() {
        return this.thumbPath;
    }

    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    public final String getThumbUrlToken() {
        return this.thumbUrlToken;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getUrlToken() {
        return this.urlToken;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final long getVideoHeight() {
        return this.videoHeight;
    }

    public final long getVideoWidth() {
        return this.videoWidth;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((Long.hashCode(this.playerId) * 31) + this.mediaId.hashCode()) * 31) + this.path.hashCode()) * 31) + this.url.hashCode()) * 31) + this.urlToken.hashCode()) * 31) + this.decodeKey.hashCode()) * 31) + Long.hashCode(this.videoWidth)) * 31) + Long.hashCode(this.videoHeight)) * 31) + Long.hashCode(this.videoDuration)) * 31) + this.fileFormat.hashCode()) * 31) + this.thumbPath.hashCode()) * 31) + this.thumbUrl.hashCode()) * 31) + this.thumbUrlToken.hashCode()) * 31) + Boolean.hashCode(this.isLocal);
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playerId), this.mediaId, this.path, this.url, this.urlToken, this.decodeKey, Long.valueOf(this.videoWidth), Long.valueOf(this.videoHeight), Long.valueOf(this.videoDuration), this.fileFormat, this.thumbPath, this.thumbUrl, this.thumbUrlToken, Boolean.valueOf(this.isLocal));
    }

    public String toString() {
        return "TPPlayerSetMediaInfoParams(playerId=" + this.playerId + ", mediaId=" + this.mediaId + ", path=" + this.path + ", url=" + this.url + ", urlToken=" + this.urlToken + ", decodeKey=" + this.decodeKey + ", videoWidth=" + this.videoWidth + ", videoHeight=" + this.videoHeight + ", videoDuration=" + this.videoDuration + ", fileFormat=" + this.fileFormat + ", thumbPath=" + this.thumbPath + ", thumbUrl=" + this.thumbUrl + ", thumbUrlToken=" + this.thumbUrlToken + ", isLocal=" + this.isLocal + ')';
    }
}
