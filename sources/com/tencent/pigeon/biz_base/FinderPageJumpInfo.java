package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001J\u000e\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0016J\t\u0010\u0017\u001a\u00020\u0005H\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0019"}, d2 = {"Lcom/tencent/pigeon/biz_base/FinderPageJumpInfo;", "", "finderUin", "", "finderUsername", "", "(Ljava/lang/Long;Ljava/lang/String;)V", "getFinderUin", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getFinderUsername", "()Ljava/lang/String;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/biz_base/FinderPageJumpInfo;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FinderPageJumpInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long finderUin;
    private final String finderUsername;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/FinderPageJumpInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/FinderPageJumpInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FinderPageJumpInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            return new FinderPageJumpInfo(obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(1));
        }
    }

    public FinderPageJumpInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ FinderPageJumpInfo copy$default(FinderPageJumpInfo finderPageJumpInfo, Long l16, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = finderPageJumpInfo.finderUin;
        }
        if ((i16 & 2) != 0) {
            str = finderPageJumpInfo.finderUsername;
        }
        return finderPageJumpInfo.copy(l16, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getFinderUin() {
        return this.finderUin;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFinderUsername() {
        return this.finderUsername;
    }

    public final FinderPageJumpInfo copy(Long finderUin, String finderUsername) {
        return new FinderPageJumpInfo(finderUin, finderUsername);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FinderPageJumpInfo)) {
            return false;
        }
        FinderPageJumpInfo finderPageJumpInfo = (FinderPageJumpInfo) other;
        return o.b(this.finderUin, finderPageJumpInfo.finderUin) && o.b(this.finderUsername, finderPageJumpInfo.finderUsername);
    }

    public final Long getFinderUin() {
        return this.finderUin;
    }

    public final String getFinderUsername() {
        return this.finderUsername;
    }

    public int hashCode() {
        Long l16 = this.finderUin;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        String str = this.finderUsername;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.finderUin, this.finderUsername);
    }

    public String toString() {
        return "FinderPageJumpInfo(finderUin=" + this.finderUin + ", finderUsername=" + this.finderUsername + ')';
    }

    public FinderPageJumpInfo(Long l16, String str) {
        this.finderUin = l16;
        this.finderUsername = str;
    }

    public /* synthetic */ FinderPageJumpInfo(Long l16, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : str);
    }
}
