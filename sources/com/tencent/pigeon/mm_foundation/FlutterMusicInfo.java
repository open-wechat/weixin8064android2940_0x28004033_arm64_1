package com.tencent.pigeon.mm_foundation;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\t\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 D2\u00020\u0001:\u0001DB\u00c5\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\u0002\u0010\u0015J\u000b\u0010*\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u0014H\u00c6\u0003\u00a2\u0006\u0002\u0010'J\u000b\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00ce\u0001\u0010:\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00c6\u0001\u00a2\u0006\u0002\u0010;J\u0013\u0010<\u001a\u00020=2\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010?\u001a\u00020@H\u00d6\u0001J\u000e\u0010A\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010BJ\t\u0010C\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u0017R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0017\u00a8\u0006E"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterMusicInfo;", "", "musicId", "", "songName", "singer", "dataUrl", "appid", "webUrl", "coverUrl", "duration", "Lcom/tencent/pigeon/mm_foundation/FLMusicIntType;", "mid", "lyric", "sourceType", "voiceId", "bizUsername", "tid", "nonceId", "voiceType", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/pigeon/mm_foundation/FLMusicIntType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getAppid", "()Ljava/lang/String;", "getBizUsername", "getCoverUrl", "getDataUrl", "getDuration", "()Lcom/tencent/pigeon/mm_foundation/FLMusicIntType;", "getLyric", "getMid", "getMusicId", "getNonceId", "getSinger", "getSongName", "getSourceType", "getTid", "getVoiceId", "getVoiceType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getWebUrl", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/tencent/pigeon/mm_foundation/FLMusicIntType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/tencent/pigeon/mm_foundation/FlutterMusicInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class FlutterMusicInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appid;
    private final String bizUsername;
    private final String coverUrl;
    private final String dataUrl;
    private final FLMusicIntType duration;
    private final String lyric;
    private final String mid;
    private final String musicId;
    private final String nonceId;
    private final String singer;
    private final String songName;
    private final String sourceType;
    private final String tid;
    private final String voiceId;
    private final Long voiceType;
    private final String webUrl;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/FlutterMusicInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mm_foundation/FlutterMusicInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlutterMusicInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            String str4 = (String) list.get(3);
            String str5 = (String) list.get(4);
            String str6 = (String) list.get(5);
            String str7 = (String) list.get(6);
            List<? extends Object> list2 = (List) list.get(7);
            FLMusicIntType fLMusicIntTypeFromList = list2 != null ? FLMusicIntType.INSTANCE.fromList(list2) : null;
            String str8 = (String) list.get(8);
            String str9 = (String) list.get(9);
            String str10 = (String) list.get(10);
            String str11 = (String) list.get(11);
            String str12 = (String) list.get(12);
            String str13 = (String) list.get(13);
            String str14 = (String) list.get(14);
            Object obj = list.get(15);
            return new FlutterMusicInfo(str, str2, str3, str4, str5, str6, str7, fLMusicIntTypeFromList, str8, str9, str10, str11, str12, str13, str14, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public FlutterMusicInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getMusicId() {
        return this.musicId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getLyric() {
        return this.lyric;
    }

    /* renamed from: component11, reason: from getter */
    public final String getSourceType() {
        return this.sourceType;
    }

    /* renamed from: component12, reason: from getter */
    public final String getVoiceId() {
        return this.voiceId;
    }

    /* renamed from: component13, reason: from getter */
    public final String getBizUsername() {
        return this.bizUsername;
    }

    /* renamed from: component14, reason: from getter */
    public final String getTid() {
        return this.tid;
    }

    /* renamed from: component15, reason: from getter */
    public final String getNonceId() {
        return this.nonceId;
    }

    /* renamed from: component16, reason: from getter */
    public final Long getVoiceType() {
        return this.voiceType;
    }

    /* renamed from: component2, reason: from getter */
    public final String getSongName() {
        return this.songName;
    }

    /* renamed from: component3, reason: from getter */
    public final String getSinger() {
        return this.singer;
    }

    /* renamed from: component4, reason: from getter */
    public final String getDataUrl() {
        return this.dataUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final String getAppid() {
        return this.appid;
    }

    /* renamed from: component6, reason: from getter */
    public final String getWebUrl() {
        return this.webUrl;
    }

    /* renamed from: component7, reason: from getter */
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    /* renamed from: component8, reason: from getter */
    public final FLMusicIntType getDuration() {
        return this.duration;
    }

    /* renamed from: component9, reason: from getter */
    public final String getMid() {
        return this.mid;
    }

    public final FlutterMusicInfo copy(String musicId, String songName, String singer, String dataUrl, String appid, String webUrl, String coverUrl, FLMusicIntType duration, String mid, String lyric, String sourceType, String voiceId, String bizUsername, String tid, String nonceId, Long voiceType) {
        return new FlutterMusicInfo(musicId, songName, singer, dataUrl, appid, webUrl, coverUrl, duration, mid, lyric, sourceType, voiceId, bizUsername, tid, nonceId, voiceType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterMusicInfo)) {
            return false;
        }
        FlutterMusicInfo flutterMusicInfo = (FlutterMusicInfo) other;
        return o.b(this.musicId, flutterMusicInfo.musicId) && o.b(this.songName, flutterMusicInfo.songName) && o.b(this.singer, flutterMusicInfo.singer) && o.b(this.dataUrl, flutterMusicInfo.dataUrl) && o.b(this.appid, flutterMusicInfo.appid) && o.b(this.webUrl, flutterMusicInfo.webUrl) && o.b(this.coverUrl, flutterMusicInfo.coverUrl) && o.b(this.duration, flutterMusicInfo.duration) && o.b(this.mid, flutterMusicInfo.mid) && o.b(this.lyric, flutterMusicInfo.lyric) && o.b(this.sourceType, flutterMusicInfo.sourceType) && o.b(this.voiceId, flutterMusicInfo.voiceId) && o.b(this.bizUsername, flutterMusicInfo.bizUsername) && o.b(this.tid, flutterMusicInfo.tid) && o.b(this.nonceId, flutterMusicInfo.nonceId) && o.b(this.voiceType, flutterMusicInfo.voiceType);
    }

    public final String getAppid() {
        return this.appid;
    }

    public final String getBizUsername() {
        return this.bizUsername;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDataUrl() {
        return this.dataUrl;
    }

    public final FLMusicIntType getDuration() {
        return this.duration;
    }

    public final String getLyric() {
        return this.lyric;
    }

    public final String getMid() {
        return this.mid;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getNonceId() {
        return this.nonceId;
    }

    public final String getSinger() {
        return this.singer;
    }

    public final String getSongName() {
        return this.songName;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public final String getTid() {
        return this.tid;
    }

    public final String getVoiceId() {
        return this.voiceId;
    }

    public final Long getVoiceType() {
        return this.voiceType;
    }

    public final String getWebUrl() {
        return this.webUrl;
    }

    public int hashCode() {
        String str = this.musicId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.songName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.singer;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dataUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.appid;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.webUrl;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.coverUrl;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        FLMusicIntType fLMusicIntType = this.duration;
        int iHashCode8 = (iHashCode7 + (fLMusicIntType == null ? 0 : fLMusicIntType.hashCode())) * 31;
        String str8 = this.mid;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.lyric;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.sourceType;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.voiceId;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.bizUsername;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.tid;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.nonceId;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Long l16 = this.voiceType;
        return iHashCode15 + (l16 != null ? l16.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[16];
        objArr[0] = this.musicId;
        objArr[1] = this.songName;
        objArr[2] = this.singer;
        objArr[3] = this.dataUrl;
        objArr[4] = this.appid;
        objArr[5] = this.webUrl;
        objArr[6] = this.coverUrl;
        FLMusicIntType fLMusicIntType = this.duration;
        objArr[7] = fLMusicIntType != null ? fLMusicIntType.toList() : null;
        objArr[8] = this.mid;
        objArr[9] = this.lyric;
        objArr[10] = this.sourceType;
        objArr[11] = this.voiceId;
        objArr[12] = this.bizUsername;
        objArr[13] = this.tid;
        objArr[14] = this.nonceId;
        objArr[15] = this.voiceType;
        return c0.i(objArr);
    }

    public String toString() {
        return "FlutterMusicInfo(musicId=" + this.musicId + ", songName=" + this.songName + ", singer=" + this.singer + ", dataUrl=" + this.dataUrl + ", appid=" + this.appid + ", webUrl=" + this.webUrl + ", coverUrl=" + this.coverUrl + ", duration=" + this.duration + ", mid=" + this.mid + ", lyric=" + this.lyric + ", sourceType=" + this.sourceType + ", voiceId=" + this.voiceId + ", bizUsername=" + this.bizUsername + ", tid=" + this.tid + ", nonceId=" + this.nonceId + ", voiceType=" + this.voiceType + ')';
    }

    public FlutterMusicInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, FLMusicIntType fLMusicIntType, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Long l16) {
        this.musicId = str;
        this.songName = str2;
        this.singer = str3;
        this.dataUrl = str4;
        this.appid = str5;
        this.webUrl = str6;
        this.coverUrl = str7;
        this.duration = fLMusicIntType;
        this.mid = str8;
        this.lyric = str9;
        this.sourceType = str10;
        this.voiceId = str11;
        this.bizUsername = str12;
        this.tid = str13;
        this.nonceId = str14;
        this.voiceType = l16;
    }

    public /* synthetic */ FlutterMusicInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, FLMusicIntType fLMusicIntType, String str8, String str9, String str10, String str11, String str12, String str13, String str14, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : str4, (i16 & 16) != 0 ? null : str5, (i16 & 32) != 0 ? null : str6, (i16 & 64) != 0 ? null : str7, (i16 & 128) != 0 ? null : fLMusicIntType, (i16 & 256) != 0 ? null : str8, (i16 & 512) != 0 ? null : str9, (i16 & 1024) != 0 ? null : str10, (i16 & 2048) != 0 ? null : str11, (i16 & 4096) != 0 ? null : str12, (i16 & 8192) != 0 ? null : str13, (i16 & 16384) != 0 ? null : str14, (i16 & 32768) != 0 ? null : l16);
    }
}
