package com.tencent.pigeon.ting;

import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u001dB%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J0\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001e"}, d2 = {"Lcom/tencent/pigeon/ting/CommentInputResult;", "", "inputResult", "", "realIdentityType", "", "commentInfo", "", "(Ljava/lang/String;Ljava/lang/Long;[B)V", "getCommentInfo", "()[B", "getInputResult", "()Ljava/lang/String;", "getRealIdentityType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Ljava/lang/String;Ljava/lang/Long;[B)Lcom/tencent/pigeon/ting/CommentInputResult;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final /* data */ class CommentInputResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final byte[] commentInfo;
    private final String inputResult;
    private final Long realIdentityType;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/CommentInputResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/CommentInputResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final CommentInputResult fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(2);
            o.e(obj2, "null cannot be cast to non-null type kotlin.ByteArray");
            return new CommentInputResult(str, lValueOf, (byte[]) obj2);
        }
    }

    public CommentInputResult(String str, Long l16, byte[] commentInfo) {
        o.g(commentInfo, "commentInfo");
        this.inputResult = str;
        this.realIdentityType = l16;
        this.commentInfo = commentInfo;
    }

    public static /* synthetic */ CommentInputResult copy$default(CommentInputResult commentInputResult, String str, Long l16, byte[] bArr, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = commentInputResult.inputResult;
        }
        if ((i16 & 2) != 0) {
            l16 = commentInputResult.realIdentityType;
        }
        if ((i16 & 4) != 0) {
            bArr = commentInputResult.commentInfo;
        }
        return commentInputResult.copy(str, l16, bArr);
    }

    /* renamed from: component1, reason: from getter */
    public final String getInputResult() {
        return this.inputResult;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getRealIdentityType() {
        return this.realIdentityType;
    }

    /* renamed from: component3, reason: from getter */
    public final byte[] getCommentInfo() {
        return this.commentInfo;
    }

    public final CommentInputResult copy(String inputResult, Long realIdentityType, byte[] commentInfo) {
        o.g(commentInfo, "commentInfo");
        return new CommentInputResult(inputResult, realIdentityType, commentInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommentInputResult)) {
            return false;
        }
        CommentInputResult commentInputResult = (CommentInputResult) other;
        return o.b(this.inputResult, commentInputResult.inputResult) && o.b(this.realIdentityType, commentInputResult.realIdentityType) && o.b(this.commentInfo, commentInputResult.commentInfo);
    }

    public final byte[] getCommentInfo() {
        return this.commentInfo;
    }

    public final String getInputResult() {
        return this.inputResult;
    }

    public final Long getRealIdentityType() {
        return this.realIdentityType;
    }

    public int hashCode() {
        String str = this.inputResult;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.realIdentityType;
        return ((iHashCode + (l16 != null ? l16.hashCode() : 0)) * 31) + Arrays.hashCode(this.commentInfo);
    }

    public final List<Object> toList() {
        return c0.i(this.inputResult, this.realIdentityType, this.commentInfo);
    }

    public String toString() {
        return "CommentInputResult(inputResult=" + this.inputResult + ", realIdentityType=" + this.realIdentityType + ", commentInfo=" + Arrays.toString(this.commentInfo) + ')';
    }

    public /* synthetic */ CommentInputResult(String str, Long l16, byte[] bArr, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, bArr);
    }
}
