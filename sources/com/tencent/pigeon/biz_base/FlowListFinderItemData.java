package com.tencent.pigeon.biz_base;

import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J-\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\u000e\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0015J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/pigeon/biz_base/FlowListFinderItemData;", "", "finderExportId", "", d4.COL_USERNAME, "nickname", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFinderExportId", "()Ljava/lang/String;", "getNickname", "getUsername", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class FlowListFinderItemData {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String finderExportId;
    private final String nickname;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/FlowListFinderItemData$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/FlowListFinderItemData;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlowListFinderItemData fromList(List<? extends Object> list) {
            o.g(list, "list");
            return new FlowListFinderItemData((String) list.get(0), (String) list.get(1), (String) list.get(2));
        }
    }

    public FlowListFinderItemData() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FlowListFinderItemData copy$default(FlowListFinderItemData flowListFinderItemData, String str, String str2, String str3, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = flowListFinderItemData.finderExportId;
        }
        if ((i16 & 2) != 0) {
            str2 = flowListFinderItemData.username;
        }
        if ((i16 & 4) != 0) {
            str3 = flowListFinderItemData.nickname;
        }
        return flowListFinderItemData.copy(str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final String getFinderExportId() {
        return this.finderExportId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component3, reason: from getter */
    public final String getNickname() {
        return this.nickname;
    }

    public final FlowListFinderItemData copy(String finderExportId, String username, String nickname) {
        return new FlowListFinderItemData(finderExportId, username, nickname);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlowListFinderItemData)) {
            return false;
        }
        FlowListFinderItemData flowListFinderItemData = (FlowListFinderItemData) other;
        return o.b(this.finderExportId, flowListFinderItemData.finderExportId) && o.b(this.username, flowListFinderItemData.username) && o.b(this.nickname, flowListFinderItemData.nickname);
    }

    public final String getFinderExportId() {
        return this.finderExportId;
    }

    public final String getNickname() {
        return this.nickname;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.finderExportId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.username;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nickname;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.finderExportId, this.username, this.nickname);
    }

    public String toString() {
        return "FlowListFinderItemData(finderExportId=" + this.finderExportId + ", username=" + this.username + ", nickname=" + this.nickname + ')';
    }

    public FlowListFinderItemData(String str, String str2, String str3) {
        this.finderExportId = str;
        this.username = str2;
        this.nickname = str3;
    }

    public /* synthetic */ FlowListFinderItemData(String str, String str2, String str3, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3);
    }
}
