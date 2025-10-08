package com.tencent.pigeon.voipmp;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/voipmp/ILinkVoIPTextureInfo;", "", "texId", "", FFmpegMetadataRetriever.METADATA_KEY_VIDEO_ROTATION, "ratio", "", "(JJD)V", "getRatio", "()D", "getRotate", "()J", "getTexId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class ILinkVoIPTextureInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final double ratio;
    private final long rotate;
    private final long texId;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/voipmp/ILinkVoIPTextureInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/voipmp/ILinkVoIPTextureInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ILinkVoIPTextureInfo fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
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
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.Double");
            return new ILinkVoIPTextureInfo(j16, jLongValue2, ((Double) obj3).doubleValue());
        }
    }

    public ILinkVoIPTextureInfo(long j16, long j17, double d16) {
        this.texId = j16;
        this.rotate = j17;
        this.ratio = d16;
    }

    public static /* synthetic */ ILinkVoIPTextureInfo copy$default(ILinkVoIPTextureInfo iLinkVoIPTextureInfo, long j16, long j17, double d16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = iLinkVoIPTextureInfo.texId;
        }
        long j18 = j16;
        if ((i16 & 2) != 0) {
            j17 = iLinkVoIPTextureInfo.rotate;
        }
        long j19 = j17;
        if ((i16 & 4) != 0) {
            d16 = iLinkVoIPTextureInfo.ratio;
        }
        return iLinkVoIPTextureInfo.copy(j18, j19, d16);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTexId() {
        return this.texId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getRotate() {
        return this.rotate;
    }

    /* renamed from: component3, reason: from getter */
    public final double getRatio() {
        return this.ratio;
    }

    public final ILinkVoIPTextureInfo copy(long texId, long rotate, double ratio) {
        return new ILinkVoIPTextureInfo(texId, rotate, ratio);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ILinkVoIPTextureInfo)) {
            return false;
        }
        ILinkVoIPTextureInfo iLinkVoIPTextureInfo = (ILinkVoIPTextureInfo) other;
        return this.texId == iLinkVoIPTextureInfo.texId && this.rotate == iLinkVoIPTextureInfo.rotate && Double.compare(this.ratio, iLinkVoIPTextureInfo.ratio) == 0;
    }

    public final double getRatio() {
        return this.ratio;
    }

    public final long getRotate() {
        return this.rotate;
    }

    public final long getTexId() {
        return this.texId;
    }

    public int hashCode() {
        return (((Long.hashCode(this.texId) * 31) + Long.hashCode(this.rotate)) * 31) + Double.hashCode(this.ratio);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.texId), Long.valueOf(this.rotate), Double.valueOf(this.ratio));
    }

    public String toString() {
        return "ILinkVoIPTextureInfo(texId=" + this.texId + ", rotate=" + this.rotate + ", ratio=" + this.ratio + ')';
    }
}
