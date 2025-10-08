package com.tencent.pigeon.flutter_thumb_player;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \"2\u00020\u0001:\u0001\"B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003JE\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020!H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000f\u00a8\u0006#"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerContext;", "", "textureId", "", "prepared", "", "firstFrameRendered", V2TXJSAdapterConstants.PUSHER_KEY_RESOLUTION_WIDTH, "videHeight", "videoDuration", "(JZZJJJ)V", "getFirstFrameRendered", "()Z", "getPrepared", "getTextureId", "()J", "getVideHeight", "getVideoDuration", "getVideoWidth", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class TPPlayerContext {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean firstFrameRendered;
    private final boolean prepared;
    private final long textureId;
    private final long videHeight;
    private final long videoDuration;
    private final long videoWidth;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerContext$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_thumb_player/TPPlayerContext;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TPPlayerContext fromList(List<? extends Object> list) {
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
            o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue2 = ((Boolean) obj3).booleanValue();
            Object obj4 = list.get(3);
            if (obj4 instanceof Integer) {
                jLongValue2 = ((Number) obj4).intValue();
            } else {
                o.e(obj4, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj4).longValue();
            }
            long j17 = jLongValue2;
            Object obj5 = list.get(4);
            if (obj5 instanceof Integer) {
                jLongValue3 = ((Number) obj5).intValue();
            } else {
                o.e(obj5, "null cannot be cast to non-null type kotlin.Long");
                jLongValue3 = ((Long) obj5).longValue();
            }
            long j18 = jLongValue3;
            Object obj6 = list.get(5);
            if (obj6 instanceof Integer) {
                jLongValue4 = ((Number) obj6).intValue();
            } else {
                o.e(obj6, "null cannot be cast to non-null type kotlin.Long");
                jLongValue4 = ((Long) obj6).longValue();
            }
            return new TPPlayerContext(j16, zBooleanValue, zBooleanValue2, j17, j18, jLongValue4);
        }
    }

    public TPPlayerContext(long j16, boolean z16, boolean z17, long j17, long j18, long j19) {
        this.textureId = j16;
        this.prepared = z16;
        this.firstFrameRendered = z17;
        this.videoWidth = j17;
        this.videHeight = j18;
        this.videoDuration = j19;
    }

    /* renamed from: component1, reason: from getter */
    public final long getTextureId() {
        return this.textureId;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getPrepared() {
        return this.prepared;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getFirstFrameRendered() {
        return this.firstFrameRendered;
    }

    /* renamed from: component4, reason: from getter */
    public final long getVideoWidth() {
        return this.videoWidth;
    }

    /* renamed from: component5, reason: from getter */
    public final long getVideHeight() {
        return this.videHeight;
    }

    /* renamed from: component6, reason: from getter */
    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final TPPlayerContext copy(long textureId, boolean prepared, boolean firstFrameRendered, long videoWidth, long videHeight, long videoDuration) {
        return new TPPlayerContext(textureId, prepared, firstFrameRendered, videoWidth, videHeight, videoDuration);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TPPlayerContext)) {
            return false;
        }
        TPPlayerContext tPPlayerContext = (TPPlayerContext) other;
        return this.textureId == tPPlayerContext.textureId && this.prepared == tPPlayerContext.prepared && this.firstFrameRendered == tPPlayerContext.firstFrameRendered && this.videoWidth == tPPlayerContext.videoWidth && this.videHeight == tPPlayerContext.videHeight && this.videoDuration == tPPlayerContext.videoDuration;
    }

    public final boolean getFirstFrameRendered() {
        return this.firstFrameRendered;
    }

    public final boolean getPrepared() {
        return this.prepared;
    }

    public final long getTextureId() {
        return this.textureId;
    }

    public final long getVideHeight() {
        return this.videHeight;
    }

    public final long getVideoDuration() {
        return this.videoDuration;
    }

    public final long getVideoWidth() {
        return this.videoWidth;
    }

    public int hashCode() {
        return (((((((((Long.hashCode(this.textureId) * 31) + Boolean.hashCode(this.prepared)) * 31) + Boolean.hashCode(this.firstFrameRendered)) * 31) + Long.hashCode(this.videoWidth)) * 31) + Long.hashCode(this.videHeight)) * 31) + Long.hashCode(this.videoDuration);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.textureId), Boolean.valueOf(this.prepared), Boolean.valueOf(this.firstFrameRendered), Long.valueOf(this.videoWidth), Long.valueOf(this.videHeight), Long.valueOf(this.videoDuration));
    }

    public String toString() {
        return "TPPlayerContext(textureId=" + this.textureId + ", prepared=" + this.prepared + ", firstFrameRendered=" + this.firstFrameRendered + ", videoWidth=" + this.videoWidth + ", videHeight=" + this.videHeight + ", videoDuration=" + this.videoDuration + ')';
    }
}
