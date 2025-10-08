package com.tencent.pigeon.biz_base;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0011\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001eB)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\fJ\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJ2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00052\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\u000e\u0010\u001a\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001bJ\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f\u00a8\u0006\u001f"}, d2 = {"Lcom/tencent/pigeon/biz_base/OftenReadAccountInfo;", "", "contactInfo", "Lcom/tencent/pigeon/biz_base/ContactInfo;", "hasUnreadDot", "", "lastMsgTime", "", "(Lcom/tencent/pigeon/biz_base/ContactInfo;Ljava/lang/Boolean;Ljava/lang/Long;)V", "getContactInfo", "()Lcom/tencent/pigeon/biz_base/ContactInfo;", "getHasUnreadDot", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getLastMsgTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "copy", "(Lcom/tencent/pigeon/biz_base/ContactInfo;Ljava/lang/Boolean;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/OftenReadAccountInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class OftenReadAccountInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ContactInfo contactInfo;
    private final Boolean hasUnreadDot;
    private final Long lastMsgTime;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/OftenReadAccountInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/OftenReadAccountInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final OftenReadAccountInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            List<? extends Object> list2 = (List) list.get(0);
            ContactInfo contactInfoFromList = list2 != null ? ContactInfo.INSTANCE.fromList(list2) : null;
            Boolean bool = (Boolean) list.get(1);
            Object obj = list.get(2);
            return new OftenReadAccountInfo(contactInfoFromList, bool, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj);
        }
    }

    public OftenReadAccountInfo() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ OftenReadAccountInfo copy$default(OftenReadAccountInfo oftenReadAccountInfo, ContactInfo contactInfo, Boolean bool, Long l16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            contactInfo = oftenReadAccountInfo.contactInfo;
        }
        if ((i16 & 2) != 0) {
            bool = oftenReadAccountInfo.hasUnreadDot;
        }
        if ((i16 & 4) != 0) {
            l16 = oftenReadAccountInfo.lastMsgTime;
        }
        return oftenReadAccountInfo.copy(contactInfo, bool, l16);
    }

    /* renamed from: component1, reason: from getter */
    public final ContactInfo getContactInfo() {
        return this.contactInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getHasUnreadDot() {
        return this.hasUnreadDot;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getLastMsgTime() {
        return this.lastMsgTime;
    }

    public final OftenReadAccountInfo copy(ContactInfo contactInfo, Boolean hasUnreadDot, Long lastMsgTime) {
        return new OftenReadAccountInfo(contactInfo, hasUnreadDot, lastMsgTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OftenReadAccountInfo)) {
            return false;
        }
        OftenReadAccountInfo oftenReadAccountInfo = (OftenReadAccountInfo) other;
        return o.b(this.contactInfo, oftenReadAccountInfo.contactInfo) && o.b(this.hasUnreadDot, oftenReadAccountInfo.hasUnreadDot) && o.b(this.lastMsgTime, oftenReadAccountInfo.lastMsgTime);
    }

    public final ContactInfo getContactInfo() {
        return this.contactInfo;
    }

    public final Boolean getHasUnreadDot() {
        return this.hasUnreadDot;
    }

    public final Long getLastMsgTime() {
        return this.lastMsgTime;
    }

    public int hashCode() {
        ContactInfo contactInfo = this.contactInfo;
        int iHashCode = (contactInfo == null ? 0 : contactInfo.hashCode()) * 31;
        Boolean bool = this.hasUnreadDot;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l16 = this.lastMsgTime;
        return iHashCode2 + (l16 != null ? l16.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[3];
        ContactInfo contactInfo = this.contactInfo;
        objArr[0] = contactInfo != null ? contactInfo.toList() : null;
        objArr[1] = this.hasUnreadDot;
        objArr[2] = this.lastMsgTime;
        return c0.i(objArr);
    }

    public String toString() {
        return "OftenReadAccountInfo(contactInfo=" + this.contactInfo + ", hasUnreadDot=" + this.hasUnreadDot + ", lastMsgTime=" + this.lastMsgTime + ')';
    }

    public OftenReadAccountInfo(ContactInfo contactInfo, Boolean bool, Long l16) {
        this.contactInfo = contactInfo;
        this.hasUnreadDot = bool;
        this.lastMsgTime = l16;
    }

    public /* synthetic */ OftenReadAccountInfo(ContactInfo contactInfo, Boolean bool, Long l16, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : contactInfo, (i16 & 2) != 0 ? null : bool, (i16 & 4) != 0 ? null : l16);
    }
}
