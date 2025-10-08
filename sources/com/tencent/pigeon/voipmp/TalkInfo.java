package com.tencent.pigeon.voipmp;

import com.tencent.pigeon.voipmp.TalkState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 $2\u00020\u0001:\u0001$B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u000bH\u00c6\u0003JE\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u000bH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\u000e\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\"J\t\u0010#\u001a\u00020\bH\u00d6\u0001R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\rR\u0011\u0010\t\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000f\u00a8\u0006%"}, d2 = {"Lcom/tencent/pigeon/voipmp/TalkInfo;", "", "talkState", "Lcom/tencent/pigeon/voipmp/TalkState;", "roomId", "", "roomType", "talker", "", "otherParams", "isCaller", "", "(Lcom/tencent/pigeon/voipmp/TalkState;JJLjava/lang/String;Ljava/lang/String;Z)V", "()Z", "getOtherParams", "()Ljava/lang/String;", "getRoomId", "()J", "getRoomType", "getTalkState", "()Lcom/tencent/pigeon/voipmp/TalkState;", "getTalker", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class TalkInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final boolean isCaller;
    private final String otherParams;
    private final long roomId;
    private final long roomType;
    private final TalkState talkState;
    private final String talker;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/voipmp/TalkInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/voipmp/TalkInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TalkInfo fromList(List<? extends Object> list) {
            long jLongValue;
            long jLongValue2;
            o.g(list, "list");
            TalkState.Companion companion = TalkState.INSTANCE;
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.Int");
            TalkState talkStateOfRaw = companion.ofRaw(((Integer) obj).intValue());
            o.d(talkStateOfRaw);
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj2).longValue();
            }
            long j16 = jLongValue;
            Object obj3 = list.get(2);
            if (obj3 instanceof Integer) {
                jLongValue2 = ((Number) obj3).intValue();
            } else {
                o.e(obj3, "null cannot be cast to non-null type kotlin.Long");
                jLongValue2 = ((Long) obj3).longValue();
            }
            long j17 = jLongValue2;
            Object obj4 = list.get(3);
            o.e(obj4, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj4;
            Object obj5 = list.get(4);
            o.e(obj5, "null cannot be cast to non-null type kotlin.String");
            Object obj6 = list.get(5);
            o.e(obj6, "null cannot be cast to non-null type kotlin.Boolean");
            return new TalkInfo(talkStateOfRaw, j16, j17, str, (String) obj5, ((Boolean) obj6).booleanValue());
        }
    }

    public TalkInfo(TalkState talkState, long j16, long j17, String talker, String otherParams, boolean z16) {
        o.g(talkState, "talkState");
        o.g(talker, "talker");
        o.g(otherParams, "otherParams");
        this.talkState = talkState;
        this.roomId = j16;
        this.roomType = j17;
        this.talker = talker;
        this.otherParams = otherParams;
        this.isCaller = z16;
    }

    /* renamed from: component1, reason: from getter */
    public final TalkState getTalkState() {
        return this.talkState;
    }

    /* renamed from: component2, reason: from getter */
    public final long getRoomId() {
        return this.roomId;
    }

    /* renamed from: component3, reason: from getter */
    public final long getRoomType() {
        return this.roomType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTalker() {
        return this.talker;
    }

    /* renamed from: component5, reason: from getter */
    public final String getOtherParams() {
        return this.otherParams;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsCaller() {
        return this.isCaller;
    }

    public final TalkInfo copy(TalkState talkState, long roomId, long roomType, String talker, String otherParams, boolean isCaller) {
        o.g(talkState, "talkState");
        o.g(talker, "talker");
        o.g(otherParams, "otherParams");
        return new TalkInfo(talkState, roomId, roomType, talker, otherParams, isCaller);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TalkInfo)) {
            return false;
        }
        TalkInfo talkInfo = (TalkInfo) other;
        return this.talkState == talkInfo.talkState && this.roomId == talkInfo.roomId && this.roomType == talkInfo.roomType && o.b(this.talker, talkInfo.talker) && o.b(this.otherParams, talkInfo.otherParams) && this.isCaller == talkInfo.isCaller;
    }

    public final String getOtherParams() {
        return this.otherParams;
    }

    public final long getRoomId() {
        return this.roomId;
    }

    public final long getRoomType() {
        return this.roomType;
    }

    public final TalkState getTalkState() {
        return this.talkState;
    }

    public final String getTalker() {
        return this.talker;
    }

    public int hashCode() {
        return (((((((((this.talkState.hashCode() * 31) + Long.hashCode(this.roomId)) * 31) + Long.hashCode(this.roomType)) * 31) + this.talker.hashCode()) * 31) + this.otherParams.hashCode()) * 31) + Boolean.hashCode(this.isCaller);
    }

    public final boolean isCaller() {
        return this.isCaller;
    }

    public final List<Object> toList() {
        return c0.i(Integer.valueOf(this.talkState.getRaw()), Long.valueOf(this.roomId), Long.valueOf(this.roomType), this.talker, this.otherParams, Boolean.valueOf(this.isCaller));
    }

    public String toString() {
        return "TalkInfo(talkState=" + this.talkState + ", roomId=" + this.roomId + ", roomType=" + this.roomType + ", talker=" + this.talker + ", otherParams=" + this.otherParams + ", isCaller=" + this.isCaller + ')';
    }
}
