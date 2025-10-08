package com.tencent.pigeon.ecs;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\u000e\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0012J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0015"}, d2 = {"Lcom/tencent/pigeon/ecs/EcsAppPayInfo;", "", "payPackage", "", "orderId", "(Ljava/lang/String;Ljava/lang/String;)V", "getOrderId", "()Ljava/lang/String;", "getPayPackage", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class EcsAppPayInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String orderId;
    private final String payPackage;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ecs/EcsAppPayInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ecs/EcsAppPayInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final EcsAppPayInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new EcsAppPayInfo((String) list.get(0), (String) list.get(1));
        }
    }

    public EcsAppPayInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ EcsAppPayInfo copy$default(EcsAppPayInfo ecsAppPayInfo, String str, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = ecsAppPayInfo.payPackage;
        }
        if ((i16 & 2) != 0) {
            str2 = ecsAppPayInfo.orderId;
        }
        return ecsAppPayInfo.copy(str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPayPackage() {
        return this.payPackage;
    }

    /* renamed from: component2, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    public final EcsAppPayInfo copy(String payPackage, String orderId) {
        return new EcsAppPayInfo(payPackage, orderId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EcsAppPayInfo)) {
            return false;
        }
        EcsAppPayInfo ecsAppPayInfo = (EcsAppPayInfo) other;
        return o.b(this.payPackage, ecsAppPayInfo.payPackage) && o.b(this.orderId, ecsAppPayInfo.orderId);
    }

    public final String getOrderId() {
        return this.orderId;
    }

    public final String getPayPackage() {
        return this.payPackage;
    }

    public int hashCode() {
        String str = this.payPackage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.payPackage, this.orderId);
    }

    public String toString() {
        return "EcsAppPayInfo(payPackage=" + this.payPackage + ", orderId=" + this.orderId + ')';
    }

    public EcsAppPayInfo(String str, String str2) {
        this.payPackage = str;
        this.orderId = str2;
    }

    public /* synthetic */ EcsAppPayInfo(String str, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2);
    }
}
