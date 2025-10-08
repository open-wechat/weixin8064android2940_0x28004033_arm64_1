package com.tencent.pigeon.mj_template;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/mj_template/MusicPostRequest;", "", "buffer", "", "chooseIdx", "", "([BJ)V", "getBuffer", "()[B", "getChooseIdx", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MusicPostRequest {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] buffer;
    private final long chooseIdx;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mj_template/MusicPostRequest$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mj_template/MusicPostRequest;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MusicPostRequest fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.ByteArray");
            byte[] bArr = (byte[]) obj;
            Object obj2 = list.get(1);
            if (obj2 instanceof Integer) {
                jLongValue = ((Number) obj2).intValue();
            } else {
                o.e(obj2, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj2).longValue();
            }
            return new MusicPostRequest(bArr, jLongValue);
        }
    }

    public MusicPostRequest(byte[] buffer, long j16) {
        o.g(buffer, "buffer");
        this.buffer = buffer;
        this.chooseIdx = j16;
    }

    public static /* synthetic */ MusicPostRequest copy$default(MusicPostRequest musicPostRequest, byte[] bArr, long j16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            bArr = musicPostRequest.buffer;
        }
        if ((i16 & 2) != 0) {
            j16 = musicPostRequest.chooseIdx;
        }
        return musicPostRequest.copy(bArr, j16);
    }

    /* renamed from: component1, reason: from getter */
    public final byte[] getBuffer() {
        return this.buffer;
    }

    /* renamed from: component2, reason: from getter */
    public final long getChooseIdx() {
        return this.chooseIdx;
    }

    public final MusicPostRequest copy(byte[] buffer, long chooseIdx) {
        o.g(buffer, "buffer");
        return new MusicPostRequest(buffer, chooseIdx);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MusicPostRequest)) {
            return false;
        }
        MusicPostRequest musicPostRequest = (MusicPostRequest) other;
        return o.b(this.buffer, musicPostRequest.buffer) && this.chooseIdx == musicPostRequest.chooseIdx;
    }

    public final byte[] getBuffer() {
        return this.buffer;
    }

    public final long getChooseIdx() {
        return this.chooseIdx;
    }

    public int hashCode() {
        return (Arrays.hashCode(this.buffer) * 31) + Long.hashCode(this.chooseIdx);
    }

    public final List<Object> toList() {
        return c0.i(this.buffer, Long.valueOf(this.chooseIdx));
    }

    public String toString() {
        return "MusicPostRequest(buffer=" + Arrays.toString(this.buffer) + ", chooseIdx=" + this.chooseIdx + ')';
    }
}
