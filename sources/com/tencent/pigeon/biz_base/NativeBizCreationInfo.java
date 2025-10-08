package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/biz_base/NativeBizCreationInfo;", "", "redPoint", "", "buffer", "", "(Ljava/lang/Long;Ljava/lang/String;)V", "getBuffer", "()Ljava/lang/String;", "getRedPoint", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/biz_base/NativeBizCreationInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class NativeBizCreationInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String buffer;
    private final Long redPoint;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/NativeBizCreationInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/NativeBizCreationInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final NativeBizCreationInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new NativeBizCreationInfo(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(1));
        }
    }

    public NativeBizCreationInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ NativeBizCreationInfo copy$default(NativeBizCreationInfo nativeBizCreationInfo, Long l16, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = nativeBizCreationInfo.redPoint;
        }
        if ((i16 & 2) != 0) {
            str = nativeBizCreationInfo.buffer;
        }
        return nativeBizCreationInfo.copy(l16, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getRedPoint() {
        return this.redPoint;
    }

    /* renamed from: component2, reason: from getter */
    public final String getBuffer() {
        return this.buffer;
    }

    public final NativeBizCreationInfo copy(Long redPoint, String buffer) {
        return new NativeBizCreationInfo(redPoint, buffer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NativeBizCreationInfo)) {
            return false;
        }
        NativeBizCreationInfo nativeBizCreationInfo = (NativeBizCreationInfo) other;
        return o.b(this.redPoint, nativeBizCreationInfo.redPoint) && o.b(this.buffer, nativeBizCreationInfo.buffer);
    }

    public final String getBuffer() {
        return this.buffer;
    }

    public final Long getRedPoint() {
        return this.redPoint;
    }

    public int hashCode() {
        Long l16 = this.redPoint;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        String str = this.buffer;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.redPoint, this.buffer);
    }

    public String toString() {
        return "NativeBizCreationInfo(redPoint=" + this.redPoint + ", buffer=" + this.buffer + ')';
    }

    public NativeBizCreationInfo(Long l16, String str) {
        this.redPoint = l16;
        this.buffer = str;
    }

    public /* synthetic */ NativeBizCreationInfo(Long l16, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : str);
    }
}
