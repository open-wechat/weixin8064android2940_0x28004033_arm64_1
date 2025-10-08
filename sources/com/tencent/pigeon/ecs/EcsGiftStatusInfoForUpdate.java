package com.tencent.pigeon.ecs;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 !2\u00020\u0001:\u0001!BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\rJ\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JJ\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\u000e\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001fJ\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\u0010\u0010\rR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000b\u00a8\u0006\""}, d2 = {"Lcom/tencent/pigeon/ecs/EcsGiftStatusInfoForUpdate;", "", "statusWording", "", "statusStyle", "", "statusVersion", "status", "detailStatusWording", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V", "getDetailStatusWording", "()Ljava/lang/String;", "getStatus", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getStatusStyle", "getStatusVersion", "getStatusWording", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/ecs/EcsGiftStatusInfoForUpdate;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final /* data */ class EcsGiftStatusInfoForUpdate {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String detailStatusWording;
    private final Long status;
    private final Long statusStyle;
    private final Long statusVersion;
    private final String statusWording;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ecs/EcsGiftStatusInfoForUpdate$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ecs/EcsGiftStatusInfoForUpdate;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final EcsGiftStatusInfoForUpdate fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(2);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            Object obj3 = list.get(3);
            return new EcsGiftStatusInfoForUpdate(str, lValueOf, lValueOf2, obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3, (String) list.get(4));
        }
    }

    public EcsGiftStatusInfoForUpdate() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ EcsGiftStatusInfoForUpdate copy$default(EcsGiftStatusInfoForUpdate ecsGiftStatusInfoForUpdate, String str, Long l16, Long l17, Long l18, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = ecsGiftStatusInfoForUpdate.statusWording;
        }
        if ((i16 & 2) != 0) {
            l16 = ecsGiftStatusInfoForUpdate.statusStyle;
        }
        Long l19 = l16;
        if ((i16 & 4) != 0) {
            l17 = ecsGiftStatusInfoForUpdate.statusVersion;
        }
        Long l26 = l17;
        if ((i16 & 8) != 0) {
            l18 = ecsGiftStatusInfoForUpdate.status;
        }
        Long l27 = l18;
        if ((i16 & 16) != 0) {
            str2 = ecsGiftStatusInfoForUpdate.detailStatusWording;
        }
        return ecsGiftStatusInfoForUpdate.copy(str, l19, l26, l27, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getStatusWording() {
        return this.statusWording;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getStatusStyle() {
        return this.statusStyle;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getStatusVersion() {
        return this.statusVersion;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getStatus() {
        return this.status;
    }

    /* renamed from: component5, reason: from getter */
    public final String getDetailStatusWording() {
        return this.detailStatusWording;
    }

    public final EcsGiftStatusInfoForUpdate copy(String statusWording, Long statusStyle, Long statusVersion, Long status, String detailStatusWording) {
        return new EcsGiftStatusInfoForUpdate(statusWording, statusStyle, statusVersion, status, detailStatusWording);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcsGiftStatusInfoForUpdate)) {
            return false;
        }
        EcsGiftStatusInfoForUpdate ecsGiftStatusInfoForUpdate = (EcsGiftStatusInfoForUpdate) other;
        return o.b(this.statusWording, ecsGiftStatusInfoForUpdate.statusWording) && o.b(this.statusStyle, ecsGiftStatusInfoForUpdate.statusStyle) && o.b(this.statusVersion, ecsGiftStatusInfoForUpdate.statusVersion) && o.b(this.status, ecsGiftStatusInfoForUpdate.status) && o.b(this.detailStatusWording, ecsGiftStatusInfoForUpdate.detailStatusWording);
    }

    public final String getDetailStatusWording() {
        return this.detailStatusWording;
    }

    public final Long getStatus() {
        return this.status;
    }

    public final Long getStatusStyle() {
        return this.statusStyle;
    }

    public final Long getStatusVersion() {
        return this.statusVersion;
    }

    public final String getStatusWording() {
        return this.statusWording;
    }

    public int hashCode() {
        String str = this.statusWording;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.statusStyle;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.statusVersion;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Long l18 = this.status;
        int iHashCode4 = (iHashCode3 + (l18 == null ? 0 : l18.hashCode())) * 31;
        String str2 = this.detailStatusWording;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.statusWording, this.statusStyle, this.statusVersion, this.status, this.detailStatusWording);
    }

    public String toString() {
        return "EcsGiftStatusInfoForUpdate(statusWording=" + this.statusWording + ", statusStyle=" + this.statusStyle + ", statusVersion=" + this.statusVersion + ", status=" + this.status + ", detailStatusWording=" + this.detailStatusWording + ')';
    }

    public EcsGiftStatusInfoForUpdate(String str, Long l16, Long l17, Long l18, String str2) {
        this.statusWording = str;
        this.statusStyle = l16;
        this.statusVersion = l17;
        this.status = l18;
        this.detailStatusWording = str2;
    }

    public /* synthetic */ EcsGiftStatusInfoForUpdate(String str, Long l16, Long l17, Long l18, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : l18, (i16 & 16) != 0 ? null : str2);
    }
}
