package com.tencent.pigeon.flutter_thumb_player;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 C2\u00020\u0001:\u0001CB\u0095\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\u0011\u001a\u00020\u0003\u0012\u0006\u0010\u0012\u001a\u00020\u0003\u0012\u0006\u0010\u0013\u001a\u00020\u0003\u0012\u0006\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0015J\t\u0010)\u001a\u00020\u0003H\u00c6\u0003J\t\u0010*\u001a\u00020\u0003H\u00c6\u0003J\t\u0010+\u001a\u00020\u0003H\u00c6\u0003J\t\u0010,\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\t\u0010/\u001a\u00020\u0003H\u00c6\u0003J\t\u00100\u001a\u00020\u0003H\u00c6\u0003J\t\u00101\u001a\u00020\u0003H\u00c6\u0003J\t\u00102\u001a\u00020\u0003H\u00c6\u0003J\t\u00103\u001a\u00020\u0003H\u00c6\u0003J\t\u00104\u001a\u00020\u0003H\u00c6\u0003J\t\u00105\u001a\u00020\u0003H\u00c6\u0003J\t\u00106\u001a\u00020\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u00108\u001a\u00020\u0003H\u00c6\u0003J\t\u00109\u001a\u00020\u0003H\u00c6\u0003J\u00b7\u0001\u0010:\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010;\u001a\u00020<2\b\u0010=\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010>\u001a\u00020?H\u00d6\u0001J\u000e\u0010@\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010AJ\t\u0010B\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\u0012\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0011\u0010\u0011\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0017R\u0011\u0010\u0014\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0017R\u0011\u0010\u0013\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0017R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0017R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0017R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0011\u0010\f\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0017R\u0011\u0010\r\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u0017R\u0011\u0010\u000e\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0017R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u0017R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\"\u00a8\u0006D"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/FlutterTPPlayFeedbackInfo;", "", "playCount", "", "loopCount", "totalPlaybackTimeMS", "playbackTimeMS", "totalBufferTimeMS", "playerErrorCode", "playerErrorDesc", "", "durationMS", "presentationHeight", "presentationWidth", "size", FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, "vcodec", "bufferredCount", "actualPlayingTimeMS", "getMaxPlayPosition", "firstLoadingTimeMS", "(JJJJJJLjava/lang/String;JJJJJLjava/lang/String;JJJJ)V", "getActualPlayingTimeMS", "()J", "getBitrate", "getBufferredCount", "getDurationMS", "getFirstLoadingTimeMS", "getGetMaxPlayPosition", "getLoopCount", "getPlayCount", "getPlaybackTimeMS", "getPlayerErrorCode", "getPlayerErrorDesc", "()Ljava/lang/String;", "getPresentationHeight", "getPresentationWidth", "getSize", "getTotalBufferTimeMS", "getTotalPlaybackTimeMS", "getVcodec", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FlutterTPPlayFeedbackInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long actualPlayingTimeMS;
    private final long bitrate;
    private final long bufferredCount;
    private final long durationMS;
    private final long firstLoadingTimeMS;
    private final long getMaxPlayPosition;
    private final long loopCount;
    private final long playCount;
    private final long playbackTimeMS;
    private final long playerErrorCode;
    private final String playerErrorDesc;
    private final long presentationHeight;
    private final long presentationWidth;
    private final long size;
    private final long totalBufferTimeMS;
    private final long totalPlaybackTimeMS;
    private final String vcodec;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/FlutterTPPlayFeedbackInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/FlutterTPPlayFeedbackInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlutterTPPlayFeedbackInfo fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            long jLongValue3;
            long jLongValue4;
            long jLongValue5;
            long jLongValue6;
            long jLongValue7;
            long jLongValue8;
            long jLongValue9;
            long jLongValue10;
            long jLongValue11;
            long jLongValue12;
            long jLongValue13;
            long jLongValue14;
            long jLongValue15;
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
            if (obj2 instanceof Integer) {
                jLongValue2 = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj2).longValue();
            }
            long j17 = jLongValue2;
            Object obj3 = list.get(2);
            if (obj3 instanceof Integer) {
                jLongValue3 = ((Number) obj3).intValue();
            } else {
                o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                jLongValue3 = ((Long) obj3).longValue();
            }
            long j18 = jLongValue3;
            Object obj4 = list.get(3);
            if (obj4 instanceof Integer) {
                jLongValue4 = ((Number) obj4).intValue();
            } else {
                o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue4 = ((Long) obj4).longValue();
            }
            long j19 = jLongValue4;
            Object obj5 = list.get(4);
            if (obj5 instanceof Integer) {
                jLongValue5 = ((Number) obj5).intValue();
            } else {
                o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                jLongValue5 = ((Long) obj5).longValue();
            }
            long j26 = jLongValue5;
            Object obj6 = list.get(5);
            if (obj6 instanceof Integer) {
                jLongValue6 = ((Number) obj6).intValue();
            } else {
                o.e(obj6, "null cannot be cast to non-null type kotlin.Long");
                jLongValue6 = ((Long) obj6).longValue();
            }
            long j27 = jLongValue6;
            String str = (String) list.get(6);
            Object obj7 = list.get(7);
            if (obj7 instanceof Integer) {
                jLongValue7 = ((Number) obj7).intValue();
            } else {
                o.e(obj7, "null cannot be cast to non-null type kotlin.Long");
                jLongValue7 = ((Long) obj7).longValue();
            }
            long j28 = jLongValue7;
            Object obj8 = list.get(8);
            if (obj8 instanceof Integer) {
                jLongValue8 = ((Number) obj8).intValue();
            } else {
                o.e(obj8, "null cannot be cast to non-null type kotlin.Long");
                jLongValue8 = ((Long) obj8).longValue();
            }
            long j29 = jLongValue8;
            Object obj9 = list.get(9);
            if (obj9 instanceof Integer) {
                jLongValue9 = ((Number) obj9).intValue();
            } else {
                o.e(obj9, "null cannot be cast to non-null type kotlin.Long");
                jLongValue9 = ((Long) obj9).longValue();
            }
            long j36 = jLongValue9;
            Object obj10 = list.get(10);
            if (obj10 instanceof Integer) {
                jLongValue10 = ((Number) obj10).intValue();
            } else {
                o.e(obj10, "null cannot be cast to non-null type kotlin.Long");
                jLongValue10 = ((Long) obj10).longValue();
            }
            long j37 = jLongValue10;
            Object obj11 = list.get(11);
            if (obj11 instanceof Integer) {
                jLongValue11 = ((Number) obj11).intValue();
            } else {
                o.e(obj11, "null cannot be cast to non-null type kotlin.Long");
                jLongValue11 = ((Long) obj11).longValue();
            }
            long j38 = jLongValue11;
            String str2 = (String) list.get(12);
            Object obj12 = list.get(13);
            if (obj12 instanceof Integer) {
                jLongValue12 = ((Number) obj12).intValue();
            } else {
                o.e(obj12, "null cannot be cast to non-null type kotlin.Long");
                jLongValue12 = ((Long) obj12).longValue();
            }
            long j39 = jLongValue12;
            Object obj13 = list.get(14);
            if (obj13 instanceof Integer) {
                jLongValue13 = ((Number) obj13).intValue();
            } else {
                o.e(obj13, "null cannot be cast to non-null type kotlin.Long");
                jLongValue13 = ((Long) obj13).longValue();
            }
            long j46 = jLongValue13;
            Object obj14 = list.get(15);
            if (obj14 instanceof Integer) {
                jLongValue14 = ((Number) obj14).intValue();
            } else {
                o.e(obj14, "null cannot be cast to non-null type kotlin.Long");
                jLongValue14 = ((Long) obj14).longValue();
            }
            long j47 = jLongValue14;
            Object obj15 = list.get(16);
            if (obj15 instanceof Integer) {
                jLongValue15 = ((Number) obj15).intValue();
            } else {
                o.e(obj15, "null cannot be cast to non-null type kotlin.Long");
                jLongValue15 = ((Long) obj15).longValue();
            }
            return new FlutterTPPlayFeedbackInfo(j16, j17, j18, j19, j26, j27, str, j28, j29, j36, j37, j38, str2, j39, j46, j47, jLongValue15);
        }
    }

    public FlutterTPPlayFeedbackInfo(long j16, long j17, long j18, long j19, long j26, long j27, String str, long j28, long j29, long j36, long j37, long j38, String str2, long j39, long j46, long j47, long j48) {
        this.playCount = j16;
        this.loopCount = j17;
        this.totalPlaybackTimeMS = j18;
        this.playbackTimeMS = j19;
        this.totalBufferTimeMS = j26;
        this.playerErrorCode = j27;
        this.playerErrorDesc = str;
        this.durationMS = j28;
        this.presentationHeight = j29;
        this.presentationWidth = j36;
        this.size = j37;
        this.bitrate = j38;
        this.vcodec = str2;
        this.bufferredCount = j39;
        this.actualPlayingTimeMS = j46;
        this.getMaxPlayPosition = j47;
        this.firstLoadingTimeMS = j48;
    }

    /* renamed from: component1, reason: from getter */
    public final long getPlayCount() {
        return this.playCount;
    }

    /* renamed from: component10, reason: from getter */
    public final long getPresentationWidth() {
        return this.presentationWidth;
    }

    /* renamed from: component11, reason: from getter */
    public final long getSize() {
        return this.size;
    }

    /* renamed from: component12, reason: from getter */
    public final long getBitrate() {
        return this.bitrate;
    }

    /* renamed from: component13, reason: from getter */
    public final String getVcodec() {
        return this.vcodec;
    }

    /* renamed from: component14, reason: from getter */
    public final long getBufferredCount() {
        return this.bufferredCount;
    }

    /* renamed from: component15, reason: from getter */
    public final long getActualPlayingTimeMS() {
        return this.actualPlayingTimeMS;
    }

    /* renamed from: component16, reason: from getter */
    public final long getGetMaxPlayPosition() {
        return this.getMaxPlayPosition;
    }

    /* renamed from: component17, reason: from getter */
    public final long getFirstLoadingTimeMS() {
        return this.firstLoadingTimeMS;
    }

    /* renamed from: component2, reason: from getter */
    public final long getLoopCount() {
        return this.loopCount;
    }

    /* renamed from: component3, reason: from getter */
    public final long getTotalPlaybackTimeMS() {
        return this.totalPlaybackTimeMS;
    }

    /* renamed from: component4, reason: from getter */
    public final long getPlaybackTimeMS() {
        return this.playbackTimeMS;
    }

    /* renamed from: component5, reason: from getter */
    public final long getTotalBufferTimeMS() {
        return this.totalBufferTimeMS;
    }

    /* renamed from: component6, reason: from getter */
    public final long getPlayerErrorCode() {
        return this.playerErrorCode;
    }

    /* renamed from: component7, reason: from getter */
    public final String getPlayerErrorDesc() {
        return this.playerErrorDesc;
    }

    /* renamed from: component8, reason: from getter */
    public final long getDurationMS() {
        return this.durationMS;
    }

    /* renamed from: component9, reason: from getter */
    public final long getPresentationHeight() {
        return this.presentationHeight;
    }

    public final FlutterTPPlayFeedbackInfo copy(long playCount, long loopCount, long totalPlaybackTimeMS, long playbackTimeMS, long totalBufferTimeMS, long playerErrorCode, String playerErrorDesc, long durationMS, long presentationHeight, long presentationWidth, long size, long bitrate, String vcodec, long bufferredCount, long actualPlayingTimeMS, long getMaxPlayPosition, long firstLoadingTimeMS) {
        return new FlutterTPPlayFeedbackInfo(playCount, loopCount, totalPlaybackTimeMS, playbackTimeMS, totalBufferTimeMS, playerErrorCode, playerErrorDesc, durationMS, presentationHeight, presentationWidth, size, bitrate, vcodec, bufferredCount, actualPlayingTimeMS, getMaxPlayPosition, firstLoadingTimeMS);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterTPPlayFeedbackInfo)) {
            return false;
        }
        FlutterTPPlayFeedbackInfo flutterTPPlayFeedbackInfo = (FlutterTPPlayFeedbackInfo) other;
        return this.playCount == flutterTPPlayFeedbackInfo.playCount && this.loopCount == flutterTPPlayFeedbackInfo.loopCount && this.totalPlaybackTimeMS == flutterTPPlayFeedbackInfo.totalPlaybackTimeMS && this.playbackTimeMS == flutterTPPlayFeedbackInfo.playbackTimeMS && this.totalBufferTimeMS == flutterTPPlayFeedbackInfo.totalBufferTimeMS && this.playerErrorCode == flutterTPPlayFeedbackInfo.playerErrorCode && o.b(this.playerErrorDesc, flutterTPPlayFeedbackInfo.playerErrorDesc) && this.durationMS == flutterTPPlayFeedbackInfo.durationMS && this.presentationHeight == flutterTPPlayFeedbackInfo.presentationHeight && this.presentationWidth == flutterTPPlayFeedbackInfo.presentationWidth && this.size == flutterTPPlayFeedbackInfo.size && this.bitrate == flutterTPPlayFeedbackInfo.bitrate && o.b(this.vcodec, flutterTPPlayFeedbackInfo.vcodec) && this.bufferredCount == flutterTPPlayFeedbackInfo.bufferredCount && this.actualPlayingTimeMS == flutterTPPlayFeedbackInfo.actualPlayingTimeMS && this.getMaxPlayPosition == flutterTPPlayFeedbackInfo.getMaxPlayPosition && this.firstLoadingTimeMS == flutterTPPlayFeedbackInfo.firstLoadingTimeMS;
    }

    public final long getActualPlayingTimeMS() {
        return this.actualPlayingTimeMS;
    }

    public final long getBitrate() {
        return this.bitrate;
    }

    public final long getBufferredCount() {
        return this.bufferredCount;
    }

    public final long getDurationMS() {
        return this.durationMS;
    }

    public final long getFirstLoadingTimeMS() {
        return this.firstLoadingTimeMS;
    }

    public final long getGetMaxPlayPosition() {
        return this.getMaxPlayPosition;
    }

    public final long getLoopCount() {
        return this.loopCount;
    }

    public final long getPlayCount() {
        return this.playCount;
    }

    public final long getPlaybackTimeMS() {
        return this.playbackTimeMS;
    }

    public final long getPlayerErrorCode() {
        return this.playerErrorCode;
    }

    public final String getPlayerErrorDesc() {
        return this.playerErrorDesc;
    }

    public final long getPresentationHeight() {
        return this.presentationHeight;
    }

    public final long getPresentationWidth() {
        return this.presentationWidth;
    }

    public final long getSize() {
        return this.size;
    }

    public final long getTotalBufferTimeMS() {
        return this.totalBufferTimeMS;
    }

    public final long getTotalPlaybackTimeMS() {
        return this.totalPlaybackTimeMS;
    }

    public final String getVcodec() {
        return this.vcodec;
    }

    public int hashCode() {
        int iHashCode = ((((((((((Long.hashCode(this.playCount) * 31) + Long.hashCode(this.loopCount)) * 31) + Long.hashCode(this.totalPlaybackTimeMS)) * 31) + Long.hashCode(this.playbackTimeMS)) * 31) + Long.hashCode(this.totalBufferTimeMS)) * 31) + Long.hashCode(this.playerErrorCode)) * 31;
        String str = this.playerErrorDesc;
        int iHashCode2 = (((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.durationMS)) * 31) + Long.hashCode(this.presentationHeight)) * 31) + Long.hashCode(this.presentationWidth)) * 31) + Long.hashCode(this.size)) * 31) + Long.hashCode(this.bitrate)) * 31;
        String str2 = this.vcodec;
        return ((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + Long.hashCode(this.bufferredCount)) * 31) + Long.hashCode(this.actualPlayingTimeMS)) * 31) + Long.hashCode(this.getMaxPlayPosition)) * 31) + Long.hashCode(this.firstLoadingTimeMS);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.playCount), Long.valueOf(this.loopCount), Long.valueOf(this.totalPlaybackTimeMS), Long.valueOf(this.playbackTimeMS), Long.valueOf(this.totalBufferTimeMS), Long.valueOf(this.playerErrorCode), this.playerErrorDesc, Long.valueOf(this.durationMS), Long.valueOf(this.presentationHeight), Long.valueOf(this.presentationWidth), Long.valueOf(this.size), Long.valueOf(this.bitrate), this.vcodec, Long.valueOf(this.bufferredCount), Long.valueOf(this.actualPlayingTimeMS), Long.valueOf(this.getMaxPlayPosition), Long.valueOf(this.firstLoadingTimeMS));
    }

    public String toString() {
        return "FlutterTPPlayFeedbackInfo(playCount=" + this.playCount + ", loopCount=" + this.loopCount + ", totalPlaybackTimeMS=" + this.totalPlaybackTimeMS + ", playbackTimeMS=" + this.playbackTimeMS + ", totalBufferTimeMS=" + this.totalBufferTimeMS + ", playerErrorCode=" + this.playerErrorCode + ", playerErrorDesc=" + this.playerErrorDesc + ", durationMS=" + this.durationMS + ", presentationHeight=" + this.presentationHeight + ", presentationWidth=" + this.presentationWidth + ", size=" + this.size + ", bitrate=" + this.bitrate + ", vcodec=" + this.vcodec + ", bufferredCount=" + this.bufferredCount + ", actualPlayingTimeMS=" + this.actualPlayingTimeMS + ", getMaxPlayPosition=" + this.getMaxPlayPosition + ", firstLoadingTimeMS=" + this.firstLoadingTimeMS + ')';
    }

    public /* synthetic */ FlutterTPPlayFeedbackInfo(long j16, long j17, long j18, long j19, long j26, long j27, String str, long j28, long j29, long j36, long j37, long j38, String str2, long j39, long j46, long j47, long j48, int i16, i iVar) {
        this(j16, j17, j18, j19, j26, j27, (i16 & 64) != 0 ? null : str, j28, j29, j36, j37, j38, (i16 & 4096) != 0 ? null : str2, j39, j46, j47, j48);
    }
}
