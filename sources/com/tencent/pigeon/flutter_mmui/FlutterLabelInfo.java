package com.tencent.pigeon.flutter_mmui;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0010\u001a\u00020\u0005H\u00c6\u0003J\u0011\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007H\u00c6\u0003J/\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0007J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/pigeon/flutter_mmui/FlutterLabelInfo;", "", "labelId", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "", "userList", "", "(JLjava/lang/String;Ljava/util/List;)V", "getLabelId", "()J", "getName", "()Ljava/lang/String;", "getUserList", "()Ljava/util/List;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class FlutterLabelInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final long labelId;
    private final String name;
    private final List<String> userList;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/flutter_mmui/FlutterLabelInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/flutter_mmui/FlutterLabelInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final FlutterLabelInfo fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            Object obj3 = list.get(2);
            o.e(obj3, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String?>");
            return new FlutterLabelInfo(jLongValue, (String) obj2, (List) obj3);
        }
    }

    public FlutterLabelInfo(long j16, String name, List<String> userList) {
        o.g(name, "name");
        o.g(userList, "userList");
        this.labelId = j16;
        this.name = name;
        this.userList = userList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FlutterLabelInfo copy$default(FlutterLabelInfo flutterLabelInfo, long j16, String str, List list, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = flutterLabelInfo.labelId;
        }
        if ((i16 & 2) != 0) {
            str = flutterLabelInfo.name;
        }
        if ((i16 & 4) != 0) {
            list = flutterLabelInfo.userList;
        }
        return flutterLabelInfo.copy(j16, str, list);
    }

    /* renamed from: component1, reason: from getter */
    public final long getLabelId() {
        return this.labelId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public final List<String> component3() {
        return this.userList;
    }

    public final FlutterLabelInfo copy(long labelId, String name, List<String> userList) {
        o.g(name, "name");
        o.g(userList, "userList");
        return new FlutterLabelInfo(labelId, name, userList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlutterLabelInfo)) {
            return false;
        }
        FlutterLabelInfo flutterLabelInfo = (FlutterLabelInfo) other;
        return this.labelId == flutterLabelInfo.labelId && o.b(this.name, flutterLabelInfo.name) && o.b(this.userList, flutterLabelInfo.userList);
    }

    public final long getLabelId() {
        return this.labelId;
    }

    public final String getName() {
        return this.name;
    }

    public final List<String> getUserList() {
        return this.userList;
    }

    public int hashCode() {
        return (((Long.hashCode(this.labelId) * 31) + this.name.hashCode()) * 31) + this.userList.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.labelId), this.name, this.userList);
    }

    public String toString() {
        return "FlutterLabelInfo(labelId=" + this.labelId + ", name=" + this.name + ", userList=" + this.userList + ')';
    }
}
