package com.tencent.pigeon.flutter_voip;

import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J;\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\u000e\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001cJ\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006 "}, d2 = {"Lcom/tencent/pigeon/flutter_voip/FLTextureInfo;", "", "textureId", "", "width", "height", "quarterTurns", V2TXJSAdapterConstants.PUSHER_KEY_MIRROR, "", "(JJJJZ)V", "getHeight", "()J", "getMirror", "()Z", "getQuarterTurns", "getTextureId", "getWidth", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FLTextureInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long height;
    private final boolean mirror;
    private final long quarterTurns;
    private final long textureId;
    private final long width;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_voip/FLTextureInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_voip/FLTextureInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FLTextureInfo fromList(List<? extends Object> list) {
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
            Object obj5 = list.get(4);
            o.e(obj5, "null cannot be cast to non-null type kotlin.Boolean");
            return new FLTextureInfo(j16, j17, j18, jLongValue4, ((Boolean) obj5).booleanValue());
        }
    }

    public FLTextureInfo(long j16, long j17, long j18, long j19, boolean z16) {
        this.textureId = j16;
        this.width = j17;
        this.height = j18;
        this.quarterTurns = j19;
        this.mirror = z16;
    }

    /* renamed from: component1, reason: from getter */
    public final long getTextureId() {
        return this.textureId;
    }

    /* renamed from: component2, reason: from getter */
    public final long getWidth() {
        return this.width;
    }

    /* renamed from: component3, reason: from getter */
    public final long getHeight() {
        return this.height;
    }

    /* renamed from: component4, reason: from getter */
    public final long getQuarterTurns() {
        return this.quarterTurns;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getMirror() {
        return this.mirror;
    }

    public final FLTextureInfo copy(long textureId, long width, long height, long quarterTurns, boolean mirror) {
        return new FLTextureInfo(textureId, width, height, quarterTurns, mirror);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FLTextureInfo)) {
            return false;
        }
        FLTextureInfo fLTextureInfo = (FLTextureInfo) other;
        return this.textureId == fLTextureInfo.textureId && this.width == fLTextureInfo.width && this.height == fLTextureInfo.height && this.quarterTurns == fLTextureInfo.quarterTurns && this.mirror == fLTextureInfo.mirror;
    }

    public final long getHeight() {
        return this.height;
    }

    public final boolean getMirror() {
        return this.mirror;
    }

    public final long getQuarterTurns() {
        return this.quarterTurns;
    }

    public final long getTextureId() {
        return this.textureId;
    }

    public final long getWidth() {
        return this.width;
    }

    public int hashCode() {
        return (((((((Long.hashCode(this.textureId) * 31) + Long.hashCode(this.width)) * 31) + Long.hashCode(this.height)) * 31) + Long.hashCode(this.quarterTurns)) * 31) + Boolean.hashCode(this.mirror);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.textureId), Long.valueOf(this.width), Long.valueOf(this.height), Long.valueOf(this.quarterTurns), Boolean.valueOf(this.mirror));
    }

    public String toString() {
        return "FLTextureInfo(textureId=" + this.textureId + ", width=" + this.width + ", height=" + this.height + ", quarterTurns=" + this.quarterTurns + ", mirror=" + this.mirror + ')';
    }
}
