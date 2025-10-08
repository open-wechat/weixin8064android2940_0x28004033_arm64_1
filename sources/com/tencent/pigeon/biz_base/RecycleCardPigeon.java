package com.tencent.pigeon.biz_base;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e\u00a8\u0006\""}, d2 = {"Lcom/tencent/pigeon/biz_base/RecycleCardPigeon;", "", ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, "", "clientmsgid", "", "flag", "report_data", "clientmsgidStr", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V", "getClientmsgid", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getClientmsgidStr", "()Ljava/lang/String;", "getExtra_data", "getFlag", "getReport_data", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/biz_base/RecycleCardPigeon;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class RecycleCardPigeon {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long clientmsgid;
    private final String clientmsgidStr;
    private final String extra_data;
    private final Long flag;
    private final String report_data;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/RecycleCardPigeon$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/RecycleCardPigeon;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final RecycleCardPigeon fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(2);
            return new RecycleCardPigeon(str, lValueOf, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (String) list.get(3), (String) list.get(4));
        }
    }

    public RecycleCardPigeon() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ RecycleCardPigeon copy$default(RecycleCardPigeon recycleCardPigeon, String str, Long l16, Long l17, String str2, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = recycleCardPigeon.extra_data;
        }
        if ((i16 & 2) != 0) {
            l16 = recycleCardPigeon.clientmsgid;
        }
        Long l18 = l16;
        if ((i16 & 4) != 0) {
            l17 = recycleCardPigeon.flag;
        }
        Long l19 = l17;
        if ((i16 & 8) != 0) {
            str2 = recycleCardPigeon.report_data;
        }
        String str4 = str2;
        if ((i16 & 16) != 0) {
            str3 = recycleCardPigeon.clientmsgidStr;
        }
        return recycleCardPigeon.copy(str, l18, l19, str4, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getExtra_data() {
        return this.extra_data;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getClientmsgid() {
        return this.clientmsgid;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getFlag() {
        return this.flag;
    }

    /* renamed from: component4, reason: from getter */
    public final String getReport_data() {
        return this.report_data;
    }

    /* renamed from: component5, reason: from getter */
    public final String getClientmsgidStr() {
        return this.clientmsgidStr;
    }

    public final RecycleCardPigeon copy(String extra_data, Long clientmsgid, Long flag, String report_data, String clientmsgidStr) {
        return new RecycleCardPigeon(extra_data, clientmsgid, flag, report_data, clientmsgidStr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RecycleCardPigeon)) {
            return false;
        }
        RecycleCardPigeon recycleCardPigeon = (RecycleCardPigeon) other;
        return o.b(this.extra_data, recycleCardPigeon.extra_data) && o.b(this.clientmsgid, recycleCardPigeon.clientmsgid) && o.b(this.flag, recycleCardPigeon.flag) && o.b(this.report_data, recycleCardPigeon.report_data) && o.b(this.clientmsgidStr, recycleCardPigeon.clientmsgidStr);
    }

    public final Long getClientmsgid() {
        return this.clientmsgid;
    }

    public final String getClientmsgidStr() {
        return this.clientmsgidStr;
    }

    public final String getExtra_data() {
        return this.extra_data;
    }

    public final Long getFlag() {
        return this.flag;
    }

    public final String getReport_data() {
        return this.report_data;
    }

    public int hashCode() {
        String str = this.extra_data;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.clientmsgid;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.flag;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str2 = this.report_data;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.clientmsgidStr;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.extra_data, this.clientmsgid, this.flag, this.report_data, this.clientmsgidStr);
    }

    public String toString() {
        return "RecycleCardPigeon(extra_data=" + this.extra_data + ", clientmsgid=" + this.clientmsgid + ", flag=" + this.flag + ", report_data=" + this.report_data + ", clientmsgidStr=" + this.clientmsgidStr + ')';
    }

    public RecycleCardPigeon(String str, Long l16, Long l17, String str2, String str3) {
        this.extra_data = str;
        this.clientmsgid = l16;
        this.flag = l17;
        this.report_data = str2;
        this.clientmsgidStr = str3;
    }

    public /* synthetic */ RecycleCardPigeon(String str, Long l16, Long l17, String str2, String str3, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : str2, (i16 & 16) != 0 ? null : str3);
    }
}
