package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\u0002\u0010\nJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u0013\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u00c6\u0003JF\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tH\u00c6\u0001\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\u000e\u0010\u001f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\t\u0010 \u001a\u00020\tH\u00d6\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\""}, d2 = {"Lcom/tencent/pigeon/biz_base/BizNotifyInfo;", "", "eventType", "", "msgInfo", "Lcom/tencent/pigeon/biz_base/MassSendCardMsg;", "items", "", "talker", "", "(Ljava/lang/Long;Lcom/tencent/pigeon/biz_base/MassSendCardMsg;Ljava/util/List;Ljava/lang/String;)V", "getEventType", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getItems", "()Ljava/util/List;", "getMsgInfo", "()Lcom/tencent/pigeon/biz_base/MassSendCardMsg;", "getTalker", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Long;Lcom/tencent/pigeon/biz_base/MassSendCardMsg;Ljava/util/List;Ljava/lang/String;)Lcom/tencent/pigeon/biz_base/BizNotifyInfo;", "equals", "", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizNotifyInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long eventType;
    private final List<MassSendCardMsg> items;
    private final MassSendCardMsg msgInfo;
    private final String talker;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizNotifyInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizNotifyInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizNotifyInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            List<? extends Object> list2 = (List) list.get(1);
            return new BizNotifyInfo(lValueOf, list2 != null ? MassSendCardMsg.INSTANCE.fromList(list2) : null, (List) list.get(2), (String) list.get(3));
        }
    }

    public BizNotifyInfo() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BizNotifyInfo copy$default(BizNotifyInfo bizNotifyInfo, Long l16, MassSendCardMsg massSendCardMsg, List list, String str, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            l16 = bizNotifyInfo.eventType;
        }
        if ((i16 & 2) != 0) {
            massSendCardMsg = bizNotifyInfo.msgInfo;
        }
        if ((i16 & 4) != 0) {
            list = bizNotifyInfo.items;
        }
        if ((i16 & 8) != 0) {
            str = bizNotifyInfo.talker;
        }
        return bizNotifyInfo.copy(l16, massSendCardMsg, list, str);
    }

    /* renamed from: component1, reason: from getter */
    public final Long getEventType() {
        return this.eventType;
    }

    /* renamed from: component2, reason: from getter */
    public final MassSendCardMsg getMsgInfo() {
        return this.msgInfo;
    }

    public final List<MassSendCardMsg> component3() {
        return this.items;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTalker() {
        return this.talker;
    }

    public final BizNotifyInfo copy(Long eventType, MassSendCardMsg msgInfo, List<MassSendCardMsg> items, String talker) {
        return new BizNotifyInfo(eventType, msgInfo, items, talker);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizNotifyInfo)) {
            return false;
        }
        BizNotifyInfo bizNotifyInfo = (BizNotifyInfo) other;
        return o.b(this.eventType, bizNotifyInfo.eventType) && o.b(this.msgInfo, bizNotifyInfo.msgInfo) && o.b(this.items, bizNotifyInfo.items) && o.b(this.talker, bizNotifyInfo.talker);
    }

    public final Long getEventType() {
        return this.eventType;
    }

    public final List<MassSendCardMsg> getItems() {
        return this.items;
    }

    public final MassSendCardMsg getMsgInfo() {
        return this.msgInfo;
    }

    public final String getTalker() {
        return this.talker;
    }

    public int hashCode() {
        Long l16 = this.eventType;
        int iHashCode = (l16 == null ? 0 : l16.hashCode()) * 31;
        MassSendCardMsg massSendCardMsg = this.msgInfo;
        int iHashCode2 = (iHashCode + (massSendCardMsg == null ? 0 : massSendCardMsg.hashCode())) * 31;
        List<MassSendCardMsg> list = this.items;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.talker;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[4];
        objArr[0] = this.eventType;
        MassSendCardMsg massSendCardMsg = this.msgInfo;
        objArr[1] = massSendCardMsg != null ? massSendCardMsg.toList() : null;
        objArr[2] = this.items;
        objArr[3] = this.talker;
        return c0.i(objArr);
    }

    public String toString() {
        return "BizNotifyInfo(eventType=" + this.eventType + ", msgInfo=" + this.msgInfo + ", items=" + this.items + ", talker=" + this.talker + ')';
    }

    public BizNotifyInfo(Long l16, MassSendCardMsg massSendCardMsg, List<MassSendCardMsg> list, String str) {
        this.eventType = l16;
        this.msgInfo = massSendCardMsg;
        this.items = list;
        this.talker = str;
    }

    public /* synthetic */ BizNotifyInfo(Long l16, MassSendCardMsg massSendCardMsg, List list, String str, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : l16, (i16 & 2) != 0 ? null : massSendCardMsg, (i16 & 4) != 0 ? null : list, (i16 & 8) != 0 ? null : str);
    }
}
